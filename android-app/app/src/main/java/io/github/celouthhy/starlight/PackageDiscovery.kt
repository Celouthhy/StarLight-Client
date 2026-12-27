package io.github.celouthhy.starlight

import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Build
import java.security.MessageDigest

/**
 * Pure diagnostic snapshot of an installed package.
 * Never extracts, copies, maps, or loads any APK or native library.
 */
data class MinecraftPackageInfo(
    val packageName: String,
    val versionName: String?,
    val versionCode: Long?,
    val supportedAbis: List<String>,
    val abiStatus: AbiStatus,
    val signatureDigestsSha256: List<String>,
    val signatureNote: String = DIAGNOSTICS_ONLY_NOTE
) {
    fun displayVersion(): String {
        val namePart = versionName?.takeIf { it.isNotBlank() } ?: "unavailable"
        val codePart = versionCode?.toString() ?: "unavailable"
        return "$namePart (code: $codePart)"
    }

    fun displayAbiSummary(): String {
        val abis = if (supportedAbis.isEmpty()) "none reported" else supportedAbis.joinToString(", ")
        val devicePart = when (abiStatus) {
            AbiStatus.SUPPORTED_ARM64 -> "Device: $abis (ARM64 supported)"
            AbiStatus.UNSUPPORTED -> "Device: $abis (unsupported; ARM64 expected)"
            AbiStatus.UNKNOWN -> "Device: $abis (ABI status unknown)"
        }
        return "$devicePart; Minecraft APK ABI: unverified (APKs not inspected)"
    }

    fun displaySignatureSummary(): String {
        if (signatureDigestsSha256.isEmpty()) {
            return "Unavailable ($signatureNote)"
        }
        val shortDigests = signatureDigestsSha256.joinToString(", ") { digest ->
            if (digest.length > 23) "${digest.take(11)}…${digest.takeLast(8)}" else digest
        }
        return "SHA-256: $shortDigests\n($signatureNote)"
    }

    companion object {
        const val MINECRAFT_PACKAGE = "com.mojang.minecraftpe"
        const val DIAGNOSTICS_ONLY_NOTE =
            "Diagnostics only; does not prove Play Store provenance or entitlement."
    }
}

enum class AbiStatus {
    SUPPORTED_ARM64,
    UNSUPPORTED,
    UNKNOWN
}

sealed class DiscoveryResult {
    data class Found(val info: MinecraftPackageInfo) : DiscoveryResult()
    data class NotInstalled(val packageName: String) : DiscoveryResult()
    data class Error(val packageName: String, val message: String) : DiscoveryResult()
}

object PackageDiscovery {
    const val MINECRAFT_PACKAGE = MinecraftPackageInfo.MINECRAFT_PACKAGE

    fun evaluateAbiStatus(supportedAbis: List<String>): AbiStatus {
        if (supportedAbis.isEmpty()) return AbiStatus.UNKNOWN
        return if (supportedAbis.any { it.equals("arm64-v8a", ignoreCase = true) }) {
            AbiStatus.SUPPORTED_ARM64
        } else {
            AbiStatus.UNSUPPORTED
        }
    }

    fun formatSha256(bytes: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(bytes)
        return digest.joinToString(":") { "%02X".format(it) }
    }

    fun buildInfo(
        packageName: String,
        versionName: String?,
        versionCode: Long?,
        supportedAbis: List<String>,
        signatureDigestsSha256: List<String>
    ): MinecraftPackageInfo = MinecraftPackageInfo(
        packageName = packageName,
        versionName = versionName?.takeIf { it.isNotBlank() },
        versionCode = versionCode,
        supportedAbis = supportedAbis,
        abiStatus = evaluateAbiStatus(supportedAbis),
        signatureDigestsSha256 = signatureDigestsSha256
    )

    @Suppress("DEPRECATION")
    fun inspect(
        packageManager: PackageManager,
        packageName: String = MINECRAFT_PACKAGE
    ): DiscoveryResult {
        return try {
            val flags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                PackageManager.GET_SIGNING_CERTIFICATES
            } else {
                PackageManager.GET_SIGNATURES
            }
            val pkgInfo = packageManager.getPackageInfo(packageName, flags)
            val versionCode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                pkgInfo.longVersionCode
            } else {
                pkgInfo.versionCode.toLong()
            }
            val abis = Build.SUPPORTED_ABIS?.toList().orEmpty()
            val digests = extractSignatureDigests(pkgInfo)
            DiscoveryResult.Found(
                buildInfo(
                    packageName = packageName,
                    versionName = pkgInfo.versionName,
                    versionCode = versionCode,
                    supportedAbis = abis,
                    signatureDigestsSha256 = digests
                )
            )
        } catch (_: PackageManager.NameNotFoundException) {
            DiscoveryResult.NotInstalled(packageName)
        } catch (e: Exception) {
            DiscoveryResult.Error(packageName, e.message ?: e.javaClass.simpleName)
        }
    }

    @Suppress("DEPRECATION")
    private fun extractSignatureDigests(pkgInfo: PackageInfo): List<String> {
        return try {
            val rawSigs = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                val signingInfo = pkgInfo.signingInfo ?: return emptyList()
                if (signingInfo.hasMultipleSigners()) {
                    signingInfo.apkContentsSigners
                } else {
                    signingInfo.signingCertificateHistory
                }
            } else {
                pkgInfo.signatures
            }
            rawSigs.orEmpty().map { formatSha256(it.toByteArray()) }
        } catch (_: Exception) {
            emptyList()
        }
    }
}
