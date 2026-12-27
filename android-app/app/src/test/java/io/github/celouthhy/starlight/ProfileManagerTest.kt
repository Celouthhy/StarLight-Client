package io.github.celouthhy.starlight

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class ProfileManagerTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private fun newManager(root: File = tempFolder.newFolder("profiles")): ProfileManager {
        var now = 1000L
        return ProfileManager(rootDir = root, clockMs = { now++ })
    }

    @Test
    fun createListSelectAndPersistAcrossRestart() {
        val root = tempFolder.newFolder("persist")
        val manager1 = newManager(root)

        val p1 = (manager1.create("Default") as ProfileResult.Success).value
        val p2 = (manager1.create("PvP Config") as ProfileResult.Success).value
        assertEquals(2, manager1.list().size)
        assertEquals(p1.id, manager1.getSelected()?.id)

        assertTrue(manager1.select(p2.id) is ProfileResult.Success)
        assertEquals(p2.id, manager1.getSelected()?.id)

        // Simulate app restart with a fresh ProfileManager instance on the same directory
        val manager2 = newManager(root)
        assertEquals(2, manager2.list().size)
        assertEquals(p2.id, manager2.getSelected()?.id)
        assertEquals("PvP Config", manager2.getSelected()?.name)
    }

    @Test
    fun rejectBlankAndDuplicateNames() {
        val manager = newManager()
        assertTrue(manager.create("   ") is ProfileResult.Failure)
        assertTrue(manager.create("Alpha") is ProfileResult.Success)
        assertTrue(manager.create("alpha") is ProfileResult.Failure)
        assertEquals(1, manager.list().size)
    }

    @Test
    fun renameUpdatesNameAndRejectsDuplicate() {
        val manager = newManager()
        val p1 = (manager.create("One") as ProfileResult.Success).value
        manager.create("Two")

        assertTrue(manager.rename(p1.id, "two") is ProfileResult.Failure)
        val renamed = (manager.rename(p1.id, "One Updated") as ProfileResult.Success).value
        assertEquals("One Updated", renamed.name)
        assertEquals("One Updated", manager.list().first { it.id == p1.id }.name)
    }

    @Test
    fun deleteRemovesOnlyTargetProfileDirectory() {
        val root = tempFolder.newFolder("delete")
        val manager = newManager(root)
        val p1 = (manager.create("Keep") as ProfileResult.Success).value
        val p2 = (manager.create("Remove") as ProfileResult.Success).value

        val dir1 = manager.getProfileDir(p1.id)!!
        val dir2 = manager.getProfileDir(p2.id)!!
        File(dir1, "keep.txt").writeText("safe")
        File(dir2, "gone.txt").writeText("delete me")

        assertTrue(manager.select(p2.id) is ProfileResult.Success)
        assertTrue(manager.delete(p2.id) is ProfileResult.Success)

        assertFalse(dir2.exists())
        assertTrue(dir1.exists())
        assertTrue(File(dir1, "keep.txt").isFile)
        assertEquals(p1.id, manager.getSelected()?.id)
    }

    @Test
    fun rejectsPathTraversalProfileId() {
        val manager = newManager()
        assertNull(manager.getProfileDir("../outside"))
        assertTrue(manager.delete("../outside") is ProfileResult.Failure)
        assertNotNull(manager.list())
    }

    @Test
    fun directoryRenameFailurePreservesMetadataDirectoryAndSelection() {
        val root = tempFolder.newFolder("rename-fail")
        val manager = ProfileManager(rootDir = root, renameDir = { _, _ -> false })
        val p1 = (manager.create("KeepMe") as ProfileResult.Success).value
        val dir1 = manager.getProfileDir(p1.id)!!
        File(dir1, "data.txt").writeText("intact")

        val result = manager.delete(p1.id)
        assertTrue(result is ProfileResult.Failure)
        assertTrue(dir1.exists())
        assertEquals("intact", File(dir1, "data.txt").readText())
        assertEquals(1, manager.list().size)
        assertEquals(p1.id, manager.getSelected()?.id)
    }

    @Test
    fun metadataPersistenceFailureAfterStagingRestoresDirectoryAndMetadata() {
        val root = tempFolder.newFolder("persist-fail-delete")
        val manager = newManager(root)
        val p1 = (manager.create("RestoreMe") as ProfileResult.Success).value
        val dir1 = manager.getProfileDir(p1.id)!!
        File(dir1, "data.txt").writeText("still-here")

        val metadataFile = File(root, "profiles.tsv")
        assertTrue(metadataFile.delete())
        assertTrue(metadataFile.mkdirs())
        File(metadataFile, "blocker").writeText("prevent replace")

        val result = manager.delete(p1.id)
        assertTrue(result is ProfileResult.Failure)
        assertEquals(1, manager.list().size)
        assertEquals(p1.id, manager.getSelected()?.id)
        assertTrue(dir1.exists())
        assertEquals("still-here", File(dir1, "data.txt").readText())
    }

    @Test
    fun cleanupFailureAfterMetadataPersistenceKeepsProfileDeleted() {
        val root = tempFolder.newFolder("cleanup-fail")
        val manager = ProfileManager(rootDir = root, deleteDir = { false })
        val p1 = (manager.create("DeletedProfile") as ProfileResult.Success).value
        val dir1 = manager.getProfileDir(p1.id)!!

        val result = manager.delete(p1.id)
        assertTrue(result is ProfileResult.Success)
        assertTrue(manager.list().isEmpty())
        assertNull(manager.getSelected())
        assertFalse(dir1.exists())

        val stagedLeftovers = root.listFiles().orEmpty()
            .filter { it.name.startsWith(ProfileManager.PENDING_DELETE_PREFIX) }
        assertEquals(1, stagedLeftovers.size)
    }

    @Test
    fun startupRecoveryRemovesLeftoverPendingDeleteDirectories() {
        val root = tempFolder.newFolder("recovery")
        val orphan = File(root, "${ProfileManager.PENDING_DELETE_PREFIX}p_abcdef123456_999")
        assertTrue(orphan.mkdirs())
        File(orphan, "stale.txt").writeText("remove")

        val manager = newManager(root)
        assertFalse(orphan.exists())
        assertTrue(manager.list().isEmpty())
    }

    @Test
    fun failedPersistenceOnCreateRollsBackMemoryAndSelection() {
        val root = tempFolder.newFolder("fail-persist-create")
        val metadataBlocker = File(root, "profiles.tsv")
        assertTrue(metadataBlocker.mkdirs())
        File(metadataBlocker, "blocker").writeText("prevent replace")

        val manager = newManager(root)
        val result = manager.create("ShouldFail")
        assertTrue(result is ProfileResult.Failure)
        assertTrue(manager.list().isEmpty())
        assertNull(manager.getSelected())
    }

    @Test
    fun failedPersistenceOnSelectRollsBackSelectedProfile() {
        val root = tempFolder.newFolder("fail-persist-select")
        val manager = newManager(root)
        val p1 = (manager.create("First") as ProfileResult.Success).value
        val p2 = (manager.create("Second") as ProfileResult.Success).value
        assertEquals(p1.id, manager.getSelected()?.id)

        // Replace metadata file with a non-empty directory so atomic move fails
        val metadataFile = File(root, "profiles.tsv")
        assertTrue(metadataFile.delete())
        assertTrue(metadataFile.mkdirs())
        File(metadataFile, "blocker").writeText("prevent replace")

        val result = manager.select(p2.id)
        assertTrue(result is ProfileResult.Failure)
        assertEquals(p1.id, manager.getSelected()?.id)
    }

    @Test
    fun profileDirectoriesAreDistinctAndStrictlyInsideRoot() {
        val root = tempFolder.newFolder("isolation")
        val manager = newManager(root)
        val p1 = (manager.create("One") as ProfileResult.Success).value
        val p2 = (manager.create("Two") as ProfileResult.Success).value

        val dir1 = manager.getProfileDir(p1.id)!!
        val dir2 = manager.getProfileDir(p2.id)!!
        assertEquals(root.canonicalFile, dir1.parentFile)
        assertEquals(root.canonicalFile, dir2.parentFile)
        assertFalse(dir1.canonicalPath == dir2.canonicalPath)

        File(dir1, "config.txt").writeText("one")
        assertFalse(File(dir2, "config.txt").exists())
    }
}
