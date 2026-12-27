package io.github.celouthhy.starlight

import java.io.File
import java.io.IOException
import java.nio.charset.StandardCharsets
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.UUID

/**
 * Metadata for a StarLight-owned configuration/data profile.
 * This is NOT a separate Minecraft installation and does NOT isolate Minecraft worlds or accounts.
 */
data class StarLightProfile(
    val id: String,
    val name: String,
    val createdAtMs: Long,
    val updatedAtMs: Long
)

sealed class ProfileResult<out T> {
    data class Success<T>(val value: T) : ProfileResult<T>()
    data class Failure(val message: String) : ProfileResult<Nothing>()
}

/**
 * Manages StarLight-owned profile metadata and directories strictly within [rootDir].
 * Uses simple line-based atomic persistence (no external JSON library required) so it is
 * fully unit-testable on the JVM without Robolectric.
 */
class ProfileManager(
    private val rootDir: File,
    private val clockMs: () -> Long = { System.currentTimeMillis() },
    private val deleteDir: (File) -> Boolean = { it.deleteRecursively() },
    private val renameDir: (File, File) -> Boolean = { src, dst -> src.renameTo(dst) }
) {
    private val metadataFile = File(rootDir, "profiles.tsv")
    private val profiles = mutableListOf<StarLightProfile>()
    private var selectedProfileId: String? = null

    init {
        ensureRoot()
        load()
        recoverPendingDeletes()
    }

    fun list(): List<StarLightProfile> = profiles.toList()

    fun getSelected(): StarLightProfile? {
        val current = profiles.firstOrNull { it.id == selectedProfileId }
        return current ?: profiles.firstOrNull()
    }

    fun getProfileDir(id: String): File? {
        if (!isValidId(id)) return null
        val dir = File(rootDir, id).canonicalFile
        val rootCanonical = rootDir.canonicalFile
        return if (dir.parentFile == rootCanonical) dir else null
    }

    fun create(rawName: String): ProfileResult<StarLightProfile> {
        val name = rawName.trim()
        val validationError = validateName(name, excludeId = null)
        if (validationError != null) return ProfileResult.Failure(validationError)

        val now = clockMs()
        val id = generateUniqueId()
        val profile = StarLightProfile(id = id, name = name, createdAtMs = now, updatedAtMs = now)
        val dir = getProfileDir(id)
            ?: return ProfileResult.Failure("Invalid profile directory.")
        val prevSelected = selectedProfileId

        return try {
            if (!dir.exists() && !dir.mkdirs()) {
                return ProfileResult.Failure("Could not create profile directory.")
            }
            profiles.add(profile)
            if (selectedProfileId == null) {
                selectedProfileId = profile.id
            }
            save()
            ProfileResult.Success(profile)
        } catch (e: IOException) {
            profiles.removeAll { it.id == id }
            selectedProfileId = prevSelected
            if (dir.exists()) deleteDir(dir)
            ProfileResult.Failure("Storage error: ${e.message ?: "unable to save profile"}")
        }
    }

    fun select(id: String): ProfileResult<StarLightProfile> {
        val target = profiles.firstOrNull { it.id == id }
            ?: return ProfileResult.Failure("Profile not found.")
        val prevSelected = selectedProfileId
        return try {
            selectedProfileId = target.id
            save()
            ProfileResult.Success(target)
        } catch (e: IOException) {
            selectedProfileId = prevSelected
            ProfileResult.Failure("Storage error: ${e.message ?: "unable to save selection"}")
        }
    }

    fun rename(id: String, rawNewName: String): ProfileResult<StarLightProfile> {
        val index = profiles.indexOfFirst { it.id == id }
        if (index < 0) return ProfileResult.Failure("Profile not found.")
        val newName = rawNewName.trim()
        val validationError = validateName(newName, excludeId = id)
        if (validationError != null) return ProfileResult.Failure(validationError)

        val previous = profiles[index]
        val updated = previous.copy(name = newName, updatedAtMs = clockMs())
        return try {
            profiles[index] = updated
            save()
            ProfileResult.Success(updated)
        } catch (e: IOException) {
            profiles[index] = previous
            ProfileResult.Failure("Storage error: ${e.message ?: "unable to save profile"}")
        }
    }

    fun delete(id: String): ProfileResult<Unit> {
        if (!isValidId(id)) return ProfileResult.Failure("Invalid profile ID.")
        val index = profiles.indexOfFirst { it.id == id }
        if (index < 0) return ProfileResult.Failure("Profile not found.")

        val removed = profiles[index]
        val prevSelected = selectedProfileId
        val dir = getProfileDir(id)
            ?: return ProfileResult.Failure("Invalid profile directory.")
        var stagedDir: File? = null

        if (dir.exists()) {
            val candidate = File(rootDir, "$PENDING_DELETE_PREFIX${id}_${clockMs()}").canonicalFile
            val rootCanonical = rootDir.canonicalFile
            if (candidate.parentFile != rootCanonical) {
                return ProfileResult.Failure("Invalid staging directory.")
            }
            if (!renameDir(dir, candidate)) {
                return ProfileResult.Failure("Could not stage profile directory for deletion.")
            }
            stagedDir = candidate
        }

        return try {
            profiles.removeAt(index)
            if (selectedProfileId == id) {
                selectedProfileId = profiles.firstOrNull()?.id
            }
            save()
            // Metadata is durably committed; clean up staged directory best-effort.
            if (stagedDir != null && stagedDir.exists()) {
                deleteDir(stagedDir)
            }
            ProfileResult.Success(Unit)
        } catch (e: Exception) {
            // Roll back metadata and restore staged directory before reporting failure.
            if (profiles.none { it.id == removed.id }) {
                profiles.add(index.coerceAtMost(profiles.size), removed)
            }
            selectedProfileId = prevSelected
            if (stagedDir != null && stagedDir.exists()) {
                renameDir(stagedDir, dir)
            }
            ProfileResult.Failure("Storage error: ${e.message ?: "unable to delete profile"}")
        }
    }

    private fun recoverPendingDeletes() {
        val rootCanonical = try {
            rootDir.canonicalFile
        } catch (_: IOException) {
            return
        }
        val entries = rootCanonical.listFiles() ?: return
        for (entry in entries) {
            if (entry.name.startsWith(PENDING_DELETE_PREFIX) && entry.isDirectory) {
                val canonical = try {
                    entry.canonicalFile
                } catch (_: IOException) {
                    continue
                }
                if (canonical.parentFile == rootCanonical) {
                    deleteDir(canonical)
                }
            }
        }
    }

    private fun validateName(name: String, excludeId: String?): String? {
        if (name.isEmpty()) return "Profile name cannot be empty."
        if (name.length > MAX_NAME_LENGTH) return "Profile name must be $MAX_NAME_LENGTH characters or fewer."
        if (name.contains('\t') || name.contains('\n') || name.contains('\r')) {
            return "Profile name cannot contain control characters."
        }
        val duplicate = profiles.any { it.id != excludeId && it.name.equals(name, ignoreCase = true) }
        if (duplicate) return "A profile named \"$name\" already exists."
        return null
    }

    private fun generateUniqueId(): String {
        while (true) {
            val candidate = "p_" + UUID.randomUUID().toString().replace("-", "").take(12)
            if (profiles.none { it.id == candidate } && !File(rootDir, candidate).exists()) {
                return candidate
            }
        }
    }

    private fun isValidId(id: String): Boolean = ID_REGEX.matches(id)

    private fun ensureRoot() {
        if (!rootDir.exists()) {
            rootDir.mkdirs()
        }
    }

    private fun load() {
        profiles.clear()
        selectedProfileId = null
        if (!metadataFile.isFile) return

        try {
            val lines = metadataFile.readLines(StandardCharsets.UTF_8)
            for (line in lines) {
                if (line.isBlank()) continue
                val parts = line.split('\t')
                when (parts[0]) {
                    "SELECTED" -> {
                        if (parts.size >= 2 && isValidId(parts[1])) {
                            selectedProfileId = parts[1]
                        }
                    }
                    "PROFILE" -> {
                        if (parts.size >= 5) {
                            val id = parts[1]
                            val createdAt = parts[2].toLongOrNull() ?: 0L
                            val updatedAt = parts[3].toLongOrNull() ?: createdAt
                            val name = parts[4]
                            if (isValidId(id) && name.isNotBlank() && profiles.none { it.id == id }) {
                                profiles.add(StarLightProfile(id, name, createdAt, updatedAt))
                            }
                        }
                    }
                }
            }
            if (selectedProfileId != null && profiles.none { it.id == selectedProfileId }) {
                selectedProfileId = profiles.firstOrNull()?.id
            }
        } catch (_: IOException) {
            // Leave empty in-memory list if unreadable; caller can still create new profiles.
        }
    }

    private fun save() {
        ensureRoot()
        val content = buildString {
            append("SELECTED\t")
            append(selectedProfileId.orEmpty())
            append('\n')
            for (p in profiles) {
                append("PROFILE\t")
                append(p.id)
                append('\t')
                append(p.createdAtMs)
                append('\t')
                append(p.updatedAtMs)
                append('\t')
                append(p.name)
                append('\n')
            }
        }
        val tmp = File(rootDir, "profiles.tsv.tmp")
        try {
            tmp.writeText(content, StandardCharsets.UTF_8)
            try {
                Files.move(
                    tmp.toPath(),
                    metadataFile.toPath(),
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE
                )
            } catch (_: AtomicMoveNotSupportedException) {
                Files.move(
                    tmp.toPath(),
                    metadataFile.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
                )
            }
        } catch (e: IOException) {
            tmp.delete()
            throw e
        }
    }

    companion object {
        const val MAX_NAME_LENGTH = 40
        const val PENDING_DELETE_PREFIX = ".deleting_"
        private val ID_REGEX = Regex("^p_[a-z0-9]{12}$")
    }
}
