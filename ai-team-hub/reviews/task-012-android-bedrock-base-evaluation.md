# TASK-012 — Android Bedrock Client Base Evaluation

- Date: 2026-12-26
- Owner: ChatGPT — Architect & Coordinator
- Target: Android ARM64, OnePlus CPH2467, Minecraft Bedrock 26.71 (full version string/build number to reconfirm from the device)
- Status: Research comparison complete; no base selected or code copied.
- Purpose: Find an open-source foundation for StarLight's native Android Bedrock client and/or launcher.

## Executive recommendation

There are two different kinds of "base":

1. **Native mod/client layer:** BedrockTools is the best immediate candidate to study or potentially fork. It is a real Android ARM64 Bedrock native C++ mod with a public SDK/event system and MIT license. It requires LeviLauncher + Preloader and is not a complete launcher app.
2. **Full Android launcher + native-mod app:** CaramelClient is the most complete current app architecture found. It has an Android launcher, mod menu, native SweetLoader runtime and ARM64 support under an Apache-2.0 project license. However, its documented signature rules currently reach only 1.26.66.01, below the stated StarLight target if "26.71" means 1.26.71.x. It also cannot launch the system-installed Google Play copy; it expects the owner to import a licensed APK.

Do not combine the two codebases. They use different runtime and package conventions. They can be studied separately, but integration would require a deliberate architecture choice and license/dependency audit.

## Candidate comparison

### A. QYCottage/BedrockTools — recommended native-mod candidate

Repository: https://github.com/QYCottage/BedrockTools
License: MIT (root LICENSE inspected).
Latest release observed: v1.5.18, published 2026-12-18.
Latest source commit observed: 590e49e76baca84b993c681a6ce2b55f7b777ed9.

Evidence:
- README describes an Android-native Minecraft Bedrock mod built for LeviLauncher and Preloader.
- Android 9+ and arm64-v8a are explicit requirements.
- Native C++20, public C++ SDK headers and typed runtime event system.
- Lists approximately 50 modules, including Zoom and multiple HUD modules.
- Build uses Android NDK r28c and xmake; output is a native `.so` plus `.mcmod` package.
- CMake/xmake dependency declaration references Preloader's moving `main` branch, so the build dependency is not pinned to an immutable revision.
- Latest release page shows v1.5.18 on Dec 18. The release history explicitly records v1.5.15 as adding support for Bedrock 26.70. The v1.5.18 release notes do not document 26.71 support. Do not infer that 26.70 support includes 26.71.

Limitations:
- This is a native mod/plugin, not a complete standalone StarLight launcher.
- It expects LeviLauncher/Preloader's runtime and mod manager.
- Exact compatibility of v1.5.18 with the Project Owner's Bedrock 26.71 build is not verified.
- Its MIT license is favorable for reuse, but preserve license notices and audit its bundled/transitive dependencies and Preloader dependency before copying.

Assessment: **Best first choice for the native module layer**, subject to exact version compatibility and runtime/license verification.

### B. ChimeraAnt-DEV/CaramelClient — recommended full-app architecture reference / conditional app-base candidate

Repository: https://github.com/ChimeraAnt-DEV/CaramelClient
Root project license: Apache-2.0 (LICENSE inspected).
Latest source commit observed: acd72e355aeb9ad066979c1c0439ad142e71f471, dated 2026-12-26.
Latest published release observed: OV.3, published 2026-12-10.

Evidence:
- Full Android launcher app written with Kotlin/Java and C++, arm64-v8a.
- Architecture separates launcher app, native SweetLoader runtime and optional BerryAPI script runtime.
- Includes in-game overlays/mod menu, mod manager, touch input bridge, native loading and separate mod package format.
- README documents Android 9+ and ARM64, and requires a user-owned Minecraft Bedrock APK.
- Compatibility guide explicitly says the system-installed Google Play copy cannot be used by this launcher; it expects an imported APK. The Play Store installation can stay installed, but the launcher runs the imported copy.
- The SweetLoader compatibility document's newest listed rule is 1.26.66.01. There is no 1.26.71 rule in revision 10.
- Module status documentation says Zoom is `needs-hook` on the documented 1.26.33.1 build until an FOV provider is registered. Do not treat menu entries as proof of working game hooks.
- Root README reports Apache-2.0. This is compatible in principle with StarLight's Apache-2.0 direction, but the repository contains separately licensed third-party components and bundled runtime libraries requiring component-by-component review.

Limitations:
- If StarLight target means 1.26.71.x, existing published signature rules do not cover it.
- Requires APK import instead of launching the Play Store-installed game package directly.
- Large and complex repository; adopting it wholesale would be a major architecture commitment.
- Its current runtime and mod package format differ from BedrockTools; the two cannot simply be dropped together.

Assessment: **Closest complete Android launcher/app architecture**, but conditional and not ready for the 26.71 target without a new compatibility investigation and device test.

### C. Xelo-Client/Xelo-Client — secondary reference

Repository: https://github.com/Xelo-Client/Xelo-Client
License: GPL-3.0 (LICENSE inspected).
Latest source commit observed: a810750f22bd11f5b02c5ec1ca0cd4fe852443cd, dated 2026-12-20.

Evidence:
- Android Bedrock client/launcher with Java/Kotlin and native C++ libraries.
- Includes native overlay/core directories and launcher-based modules.
- README lists features such as fullbright, no-fog, hurt-camera changes and optimization toggles.
- README's feature checklist still marks the in-game mod menu, version manager/installer and cosmetics as incomplete.
- GPL-3.0 creates a copyleft licensing choice for StarLight; don't mix code into an Apache-2.0 project without deciding whether to adopt GPL obligations and auditing the whole dependency graph.

Assessment: **Useful reference, not the first base to adopt**.

### D. selauraclient/selaura — older cross-platform client candidate

Repository: https://github.com/selauraclient/selaura
License: GPL-3.0 (LICENSE inspected).
Latest source commit observed: aa8f6d746dedf5ab0d8eaeea28a59b1ccc11f29d, dated 2025-11-09.

Evidence:
- README aims to support Windows 10/11, Android 9+ ARM64 and mcpelauncher-linux.
- Uses native C++/CMake and lists several common C++ libraries.

Limitations:
- Repository's latest commit is substantially older than the other leading candidates.
- No exact support statement for the StarLight target build was found in the reviewed README.
- GPL-3.0 copyleft makes it a less straightforward fit for the current Apache-2.0 StarLight direction.

Assessment: **Reference only unless later source/version research changes the assessment**.

### E. ChimeraAnt-DEV/ApexAntLamina — do not reuse without explicit permission

Repository: https://github.com/ChimeraAnt-DEV/ApexAntLamina

The repository describes an Android ARM64 LeviLamina port. However, its README expressly says its Android-specific modifications are All Rights Reserved and that the upstream LGPL license files were removed from the fork. This is not an acceptable code-reuse candidate without explicit permission and a complete legal/provenance review.

Assessment: **Do not copy or fork its Android-specific code**.

### F. SculptAPI-Team/SculptLauncher — version mismatch

Repository: https://github.com/SculptAPI-Team/SculptLauncher

README lists Minecraft support for 1.16.201, 1.20.60.04 and 1.21.0.03. These are too old for the target build.

Assessment: **Not suitable for the current target**.

## Recommended path for StarLight

Do not select a base solely by feature count.

1. Keep the visual-resource-pack smoke-test work independent.
2. For the native layer, use BedrockTools as the primary reference and MIT-licensed candidate, but first confirm its Preloader integration and game-version support against the exact installed build.
3. For the full launcher, keep CaramelClient as the most relevant architecture candidate. Before adopting it, resolve the APK-import workflow, test on the OnePlus and add support for the exact 26.71 binary if it is outside the existing signature-rule ranges.
4. Do not merge BedrockTools and CaramelClient directly; choose one native runtime/package system.
5. Keep StarLight's existing C++ Core R4 frozen unless the Project Owner approves a separate change. No implementation or Phase 1B is authorized by this research report.

## Required next verification

The exact Minecraft version string shown by the device should be recorded (for example, 1.26.71.xx if that is what "26.71" represents). Then test the candidate runtime on that exact game binary and OnePlus CPH2467. Until then, all candidate support must be labelled unverified.

No code was copied, no base was forked, no native module was built, and no launcher was changed.
