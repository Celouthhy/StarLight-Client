# StarLight Android Preview

This is the first native Android application shell for StarLight.

## Current behaviour
- Detects the installed Minecraft Bedrock package `com.mojang.minecraftpe`.
- Opens the installed Minecraft app through Android's normal launch intent.
- Shows planned shader/runtime areas without pretending they are implemented.

## Explicit limitations
This preview does **not** create a separate Minecraft instance, read Minecraft's private data, load MBL2/Draco/Fuse, force Vibrant Visuals, inject native modules, or modify Minecraft.

MB Loader's public source is not available. Its Play Store listing and public usage documentation establish its user-facing features, but not its internal implementation. StarLight must use a clean-room implementation and independently verify Android packaging, data isolation, licensing, and Bedrock 26.71 compatibility before attempting a managed runtime.

## Build
Open this directory in Android Studio, or use the repository's Android CI workflow to build the debug APK.


## Android shell review fixes
- Package detection is refreshed in `onResume()`; the UI says "Minecraft package found" and does not claim Play Store provenance or verify the signing certificate.
- Android 15 edge-to-edge system-bar and display-cutout insets are applied through AndroidX Core.
- Debug preview builds use a stable, repository-visible **debug-only** signing key so repeated CI builds can update the same installation. This key is public by design and must never be used for a production/release build.
- The Gradle Wrapper is checked in at the repository root of this Android project. CI invokes it rather than a separately installed Gradle version.
