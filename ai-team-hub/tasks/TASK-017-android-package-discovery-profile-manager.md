# TASK-017 — Android Package Discovery & Profile Manager

- **Status:** Approved for implementation; awaiting Antigravity handoff and code submission.
- **Project Owner approval:** 2026-12-27, in project conversation.
- **Implementation lead:** Antigravity — GitHub Implementation & CI.
- **Independent reviewer:** Gemini — Researcher & QA.
- **Architect:** ChatGPT.
- **Target device:** OnePlus CPH2467 (Android; ARM64).
- **Game target:** Official Google Play Minecraft Bedrock 26.71, already installed by the user.
- **Implementation branch:** Create a dedicated branch from the current approved Android shell baseline. Do not implement directly on `ai-team-hub`.

## Goal

Extend the existing StarLight Android launcher shell with a safe, non-invasive package-discovery and profile-management foundation. The app may inspect the installed official Minecraft package and manage StarLight-owned profile metadata and directories. It must not attempt to load or host the game.

## Existing baseline

TASK-013 established that the current Android shell installs and opens on the OnePlus CPH2467, detects the installed Minecraft package, and launches it through Android's package launch intent. That app is still a launcher shell, not a Minecraft host runtime or native client.

## Approved scope

1. **Package discovery**
   - Discover `com.mojang.minecraftpe` using supported Android PackageManager APIs and the required package-visibility declaration.
   - Handle missing package, lookup errors, and unsupported ABI gracefully.
   - Display the discovered package name and installed version/version code when Android exposes them.
   - Read supported ABI/native-library metadata only; do not extract, copy, map, or load game libraries.

2. **Package identity checks**
   - Inspect signing-certificate information using supported Android APIs.
   - Report the result as package/signature metadata for diagnostics.
   - Do not claim that this alone proves Play Store provenance, purchase entitlement, or Play Integrity status.
   - Do not bypass Android package, signature, licensing, or integrity checks.

3. **StarLight profile management**
   - Create, list, select, rename, and delete StarLight-owned profile records.
   - Store profile metadata and any profile-owned directories under StarLight's private app storage.
   - Keep profiles clearly labelled as StarLight configuration/data profiles. They are not separate Minecraft installations and do not imply separate Minecraft worlds, accounts, or game data.
   - Validate profile identifiers and handle duplicate names, missing directories, and storage errors safely.
   - Deleting a StarLight profile must never delete or alter Minecraft package files, Minecraft app data, worlds, or resource packs.

4. **UI and diagnostics**
   - Keep the existing app layout and visual identity; no redesign is part of this task.
   - Clearly distinguish “Minecraft detected” from “Minecraft hosted” or “native client active.”
   - Show profile selection and basic package diagnostics without exposing private paths unnecessarily.

5. **Tests and CI**
   - Add unit or instrumentation tests for profile metadata operations and error handling where feasible.
   - Add validation for absent package, present package, version metadata unavailable, and unsupported ABI.
   - Keep the existing Android build workflow passing and provide installable debug APK artifact.

## Explicit exclusions / hard boundaries

- No Minecraft Activity subclassing, Activity hosting, or game-process/runtime loading.
- No APK or split-APK copying, extraction, repackaging, patching, or redistribution.
- No `.so` extraction, `dlopen`, custom linker namespace work, JNI bridge, native hooks, injection, memory access, or renderer interception.
- No Preloader, GlossHook, BedrockTools, CaramelClient, Flarial, or other third-party runtime integration.
- No Xbox authentication, Play Integrity workarounds, entitlement bypass, or security-check bypass.
- No resource-pack edits, Behavior Pack substitution, Script API implementation, HUD features, Zoom, ESP, FPS HUD, ClickGUI, or other in-game feature implementation.
- No Phase 1B work.
- No changes to frozen C++ Core Revision 4.
- No GUI redesign.

## Acceptance criteria

- [ ] App builds successfully in CI from the dedicated implementation branch.
- [ ] App installs and opens on the OnePlus CPH2467.
- [ ] With official Minecraft installed, app displays detected package, version metadata (when exposed), and ABI information.
- [ ] With Minecraft absent, app displays a clear non-crashing “not found” state.
- [ ] Package identity/signature metadata is displayed without making unsupported claims about Play Store provenance or entitlement.
- [ ] User can create, list, select, rename, and delete StarLight-owned profiles.
- [ ] Profile metadata persists across app restarts.
- [ ] Deleting a profile only affects that StarLight profile's own data.
- [ ] Existing “launch official Minecraft” behavior remains intact and separate from profile management.
- [ ] No excluded runtime-loading or game-modification behavior is present.
- [ ] Gemini completes an independent scope, code, and test review.
- [ ] Project Owner performs device acceptance before TASK-017 is marked complete.

## Required handoff

**TO: Antigravity — Implementation Lead**
Implement only the approved scope above on a dedicated branch. First inspect the current Android shell and report the proposed file-level changes. Preserve existing working launch behavior. Do not expand scope or touch Core R4. Submit the branch, commit SHA, CI run, APK artifact, test evidence, and a short list of limitations.

**TO: Gemini — Independent Reviewer**
After Antigravity submits the branch, review package-discovery correctness, Android package visibility/version/signature handling, profile isolation and deletion safety, test coverage, and adherence to all exclusions. Do not assume runtime hosting or native integration is part of this task.

## Completion rule

TASK-017 is complete only after Antigravity's implementation, Gemini's independent review, and Project Owner device acceptance. A successful build alone is not sufficient.
