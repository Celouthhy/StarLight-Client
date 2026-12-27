package io.github.celouthhy.starlight

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PackageDiscoveryTest {

    @Test
    fun evaluateAbiStatus_recognizesArm64() {
        assertEquals(
            AbiStatus.SUPPORTED_ARM64,
            PackageDiscovery.evaluateAbiStatus(listOf("arm64-v8a", "armeabi-v7a"))
        )
    }

    @Test
    fun evaluateAbiStatus_rejectsUnsupportedAbi() {
        assertEquals(
            AbiStatus.UNSUPPORTED,
            PackageDiscovery.evaluateAbiStatus(listOf("armeabi-v7a", "x86"))
        )
    }

    @Test
    fun evaluateAbiStatus_handlesEmptyList() {
        assertEquals(
            AbiStatus.UNKNOWN,
            PackageDiscovery.evaluateAbiStatus(emptyList())
        )
    }

    @Test
    fun buildInfo_handlesUnavailableVersionMetadata() {
        val info = PackageDiscovery.buildInfo(
            packageName = PackageDiscovery.MINECRAFT_PACKAGE,
            versionName = "  ",
            versionCode = null,
            supportedAbis = listOf("arm64-v8a"),
            signatureDigestsSha256 = emptyList()
        )
        assertEquals("unavailable (code: unavailable)", info.displayVersion())
        assertTrue(info.displaySignatureSummary().contains("Diagnostics only"))
    }

    @Test
    fun formatSha256_producesColonSeparatedUppercaseHex() {
        val hex = PackageDiscovery.formatSha256("starlight".toByteArray(Charsets.UTF_8))
        assertEquals(32 * 2 + 31, hex.length)
        assertTrue(hex.matches(Regex("([0-9A-F]{2}:){31}[0-9A-F]{2}")))
    }

    @Test
    fun buildInfo_formatsPresentPackageAndSignatureNote() {
        val digest = PackageDiscovery.formatSha256(byteArrayOf(1, 2, 3, 4))
        val info = PackageDiscovery.buildInfo(
            packageName = PackageDiscovery.MINECRAFT_PACKAGE,
            versionName = "1.26.71",
            versionCode = 982607100L,
            supportedAbis = listOf("arm64-v8a"),
            signatureDigestsSha256 = listOf(digest)
        )
        assertEquals("1.26.71 (code: 982607100)", info.displayVersion())
        assertTrue(info.displayAbiSummary().contains("Device: arm64-v8a (ARM64 supported)"))
        assertTrue(info.displayAbiSummary().contains("Minecraft APK ABI: unverified"))
        assertTrue(info.displaySignatureSummary().contains("SHA-256:"))
        assertTrue(info.displaySignatureSummary().contains("does not prove Play Store provenance"))
    }
}
