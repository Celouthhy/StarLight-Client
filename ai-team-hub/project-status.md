# Project Status
# StarLight Client — Project Status

## Primary Target Device
- **Device:** OnePlus CPH2467
- **Minecraft Bedrock version:** **26.71** — confirmed by Project Owner.
- **Development focus:** Android phone first.
- **Chromebook:** Deferred.

## Target Architecture
The Project Owner clarified the intended StarLight model on 2026-12-26:
- **Native Android injectable client** for in-game features such as Zoom, ClickGUI, FPS HUD and other native modules, subject to technical and platform feasibility.
- **Separately managed Resource Pack (.mcpack)** for supported graphical/UI texture changes such as hearts, hunger, armor, hotbar and other verified Bedrock UI assets.
- Behavior Pack + official Script API may be evaluated as a complementary path for features the official APIs support; it is not a substitute for the native client or the visual resource pack.
- The launcher/client must coordinate the native component and resource pack as distinct modules.

This is the target architecture, not a claim that injection or native integration is already implemented. Native integration remains gated by technical, licensing and compatibility research.

## Current Strategy
Hybrid Minecraft Bedrock client:
- Native Android injectable client (primary native-feature layer; research and implementation gates still apply).
- Resource Pack (.mcpack) for graphical/UI customization.
- Optional Behavior Pack + official Script API where appropriate and supported.

## Current Milestones

### TASK-010 — Flarial Code-Reuse Audit
**Status: Active — research/review only.**
- Preliminary audit identifies upstream Dear ImGui (MIT) with Android + OpenGL ES backends as a promising GUI-foundation candidate.
- Flarial dll-oss is AGPL-3.0 and Windows/MSVC/DirectX-oriented; do not treat its ClickGUI or Windows hooks as Android drop-ins.
- Flarial's ImGui fork is substantially behind upstream and appears to contain only CI/toolchain changes beyond upstream.
- No source copying, native integration, or code implementation is authorized by this audit.
- Full task: ai-team-hub/tasks/TASK-010-flarial-code-reuse-audit.md.
- Preliminary findings: ai-team-hub/reviews/task-010-preliminary-audit.md.

### Phase 1A — Original visual assets
**Status: Needs major rework.** ChatGPT's 15-file visual prototype is committed to GitHub. Grok completed its independent review on 2026-12-26 with verdict **NEEDS MAJOR REWORK** as a working Bedrock HUD pack. The assets remain useful as a visual concept kit, but are not an accepted or shippable HUD implementation.

Critical findings:
- pack_icon.png reportedly fails PNG IDAT decompression and must be verified/replaced.
- Current custom filenames under textures/ui/ are not demonstrated vanilla HUD override paths.
- No verified atlas/UV mapping or UI JSON binding exists.
- No Bedrock import, in-game display, or OnePlus device validation has been performed.

Full report: ai-team-hub/reviews/task-004-grok-phase1a-review.md.

Gemini's initial research is recorded. TASK-006 is the exact-version follow-up for Bedrock 26.71 and OnePlus: verify HUD texture paths/atlases, map prototype assets, verify stable Script API pairing, and provide a phone-only test plan.

## TASK-017 — Android Package Discovery & Profile Manager (2026-12-27)

- **Status: APPROVED FOR IMPLEMENTATION — awaiting Antigravity handoff and code submission.**
- Implementation lead: Antigravity; independent reviewer: Gemini; architect: ChatGPT.
- Goal: add non-invasive official Minecraft package discovery (package/version/ABI/signature metadata) and StarLight-owned profile metadata/directories to the existing Android shell.
- Implementation must use a dedicated branch and preserve the existing package-launch behavior.
- Profile records and directories belong only to StarLight's private storage. They do not create separate Minecraft installations, worlds, accounts, or game data.
- Hard exclusions: no Minecraft Activity hosting, APK/split extraction or copying, game-library loading, JNI, native hooks, injection, Preloader/GlossHook, authentication or integrity bypasses, in-game features, Phase 1B, GUI redesign, or C++ Core R4 changes.
- Completion requires successful CI, device validation on OnePlus CPH2467, Gemini independent review, and Project Owner acceptance.
- Full task specification: ai-team-hub/tasks/TASK-017-android-package-discovery-profile-manager.md.

## Frozen Core
C++ Core Revision 4:
- Frozen.
- No modifications without Project Owner approval.

## Team

### Active
- ChatGPT: Architect & Coordinator.
- Gemini: Researcher & QA.
- Grok: Independent Reviewer / Research.
- Antigravity: GitHub implementation and CI.

### Temporarily unavailable
- Claude: Marked unavailable by the Project Owner on 2026-12-27. Previously submitted work remains archived.
- Qwen3-Coder-Plus: Marked unavailable by the Project Owner on 2026-12-27. Previously submitted work remains archived.

### Former team members
- Kimi: Removed by the Project Owner on 2026-12-26. Historical records retained.

## Next Tasks
1. Finish TASK-010's dependency/license map, including unresolved discord-presence, rift, FreeType binary licensing and Doom provenance; retain the source-check addendum.
2. Give Qwen selected source excerpts for a focused second-pass check where independent confirmation is useful.
3. ChatGPT takes over the outstanding Bedrock 26.71 Android renderer/context and phone-integration research previously assigned to Gemini.
4. Continue TASK-007 static validator review with Qwen; obtain actual executed test evidence before acceptance.
5. Verify and replace the reported corrupt pack_icon.png.
6. Map each visual asset to verified Bedrock 26.71 HUD paths/atlases or supported UI JSON.
7. Import and test an approved smoke-test pack on OnePlus CPH2467 running Bedrock 26.71.
8. Any native integration implementation or Phase 1B requires separate Project Owner approval.

## Approval Gates
- TASK-010 is research/review only; no code or component is approved for integration yet.
- Any AGPL-covered Flarial code reuse requires a separate Project Owner licensing/distribution decision.
- Any future Dear ImGui dependency must preserve its MIT license and copyright notice and be pinned to a reviewed revision.
- Native integration requires technical/platform feasibility and a separate implementation approval.
- Phase 1B is not authorized.
- C++ Core R4 remains frozen unless the Project Owner approves a change.

## Important
The current Phase 1A prototype has not passed independent acceptance. Grok's review is not in-game validation. Do not describe the current folder as a working or shippable HUD resource pack.


## TASK-010 progress — 2026-12-26

- Claude submitted ai-team-hub/reviews/task-010-claude-source-audit.md: recommends no direct reuse of Flarial-authored code because the inspected client is Windows/DirectX/Direct2D/WinRT coupled and its module/GUI abstractions overlap StarLight Core R4. The report is a scoped source review, not a full build or legal audit.
- Gemini submitted initial findings in ai-team-hub/reviews/task-010-gemini-android-feasibility.md: Dear ImGui Android/GLES backends are real GUI candidates, but Bedrock's actual graphics API/context on the target OnePlus and exact game build remains UNVERIFIED.
- Qwen acknowledged the license/provenance audit but is blocked because its current session cannot access GitHub. Inline source materials are required; no verification report has been received.
- Grok review remains pending availability.
- Current coordinator recommendation: reject Flarial-authored code for direct reuse; keep current upstream Dear ImGui as a candidate only. No dependency or code integration is approved.


## Team capacity update — 2026-12-26

- Claude's TASK-010 report is submitted; remaining usage is above 90% of the stated allowance. Reserve further work for short, high-priority tasks.
- Gemini has departed / is unavailable. Its initial Android report remains recorded, but no follow-up is assigned.
- Grok has reached its usage limit. TASK-010 independent review is paused, not complete.
- Qwen has acknowledged the task but has no GitHub, browser, network or filesystem access in its current session; inline source handoff is required before it can verify licenses.
- ChatGPT will consolidate current evidence. This is not a substitute for an independent review.
- TASK-010 remains open and research-only. No code/component integration is approved.


## Latest TASK-010 / team update — 2026-12-26 (supersedes earlier capacity notes)

- Qwen submitted a preliminary license/provenance report, now recorded at ai-team-hub/reviews/task-010-qwen-license-provenance.md.
- ChatGPT independently checked the exact cited Flarial commit: root LICENSE is standard AGPL-3.0 text; CMake dependency refs and selected upstream license files are documented in the Qwen report's source verification addendum.
- Upstream license checks resolved NuvolaEventSystem (MIT), libhat (MIT), safetyhook (BSL-1.0), and the EquinoxHouse JsonCpp fork (public-domain/MIT terms) at the refs checked.
- Remaining provenance gaps include discord-presence, rift, the selected FreeType license for its imported prebuilt library, Doom's exact upstream GPL grant, and additional embedded/transitive components.
- AGPL effects on a possible injected/combined StarLight client remain a fact-specific legal question. No conclusion that injection or online gameplay automatically makes StarLight an AGPL derivative has been made.
- Qwen is active; Project Owner reports 344k/500k tokens. Its current xKiro session still lacks direct repository/browser/network/filesystem access, so provide scoped excerpts inline.
- Claude is wrapping up. Gemini and Grok are at usage limits. Their submitted reports remain archived; no new work is assumed from them.
- TASK-010 remains research-only. No source reuse or integration is approved.


## Phase 1A smoke-test progress — 2026-12-26

- Built a separate one-texture smoke-test pack: ai-team-hub/releases/StarLight_One_Heart_HUD_Smoke_Test_0.1.1.mcpack.
- It overrides only textures/ui/heart_background.png (9×9), a path referenced by Mojang's current public bedrock-samples resource_pack/ui/hud_screen.json as the 9×9 heart background image.
- The public Mojang sample is not a version-pinned 26.71 game extract. The exact 26.71 path remains a candidate until tested on OnePlus CPH2467.
- Pack icon, texture PNG, manifest JSON, unique UUIDs and ZIP archive integrity passed local structural validation.
- SHA-256: 83e15f62460400a010118762ed8e511b7fc3bdac8e592734328e54ee2de899b5.
- Device import and in-game HUD rendering are pending. Import success alone will not count as a HUD override pass.
- Full record: ai-team-hub/reviews/task-011-one-heart-smoke-test.md.


## TASK-012 — Android Bedrock Base Evaluation (2026-12-26)

- Research report: ai-team-hub/reviews/task-012-android-bedrock-base-evaluation.md.
- **BedrockTools** is the strongest native-mod candidate reviewed: MIT, Android ARM64, C++20, public SDK/events and HUD/Zoom modules. It requires LeviLauncher + Preloader; latest v1.5.18 release is from Dec 18. The release history documents Bedrock 26.70 support in v1.5.15, but does not establish 26.71 support.
- **CaramelClient** is the most complete full-launcher/app architecture reviewed: Apache-2.0 root project, Android ARM64, launcher + SweetLoader native runtime. Its published signature-rule table currently tops out at 1.26.66.01 and its documented workflow requires importing a user-owned APK rather than launching the system-installed Google Play copy directly. 26.71 support is not established.
- **Xelo Client** is a secondary Android Bedrock client reference under GPL-3.0; README lists key features still incomplete.
- ApexAntLamina's README states its Android-specific modifications are All Rights Reserved; no reuse without explicit permission.
- **No base selected, forked or copied.** The decision is pending exact target-version confirmation and device compatibility review.


## TASK-014 — Separate Bedrock Instance Research — 2026-12-27

- **Status: COMPLETE — research and independent review accepted.**
- Gemini submitted the four-approach comparison: Android Work Profile/OEM app cloning, virtualization containers, APK repackaging, and a dual-build StarLight shell paired with OS-level profile isolation.
- Grok independently reviewed the report and accepted the comparison and product boundaries.
- Product decision: do not redistribute, bundle, repackage, or modify Mojang's Minecraft APK. Virtualization containers are not a StarLight architecture foundation. Keep StarLight decoupled from the official Bedrock binary.
- Preferred QA direction: use an official Minecraft installation in an isolated Android user/work profile if available; a shell alone does not create a second Bedrock instance.
- Project Owner clarified that Minecraft already runs through the owner's existing LeviLauncher/Flarial setup. This confirms those tools work in the owner's setup, but does **not** establish that OxygenOS built-in App Cloner or Android Work Profile is the mechanism.
- **Remaining operational validation (not a blocker to closing the research task):** identify the actual isolation mechanism used by LeviLauncher/Flarial; verify whether it provides separate world/resource-pack data; verify Xbox sign-in and Bedrock 26.71 parity if a second isolated install is pursued.
- No files outside this project-status/team documentation were modified. No Core R4 changes, Phase 1B work, APK modification, or native integration were performed or authorized.
- Research reports were provided in the project conversation by Gemini and Grok; no claim is made that their reports were independently verified against device logs.

## TASK-006 — Bedrock 26.71 Phone Integration Research — 2026-12-27

- **Status: Research report submitted; runtime/device validation pending.**
- Report: ai-team-hub/reviews/task-006-chatgpt-integration-research.md.
- Recommended first stable behavior-pack dependency: `@minecraft/server` 2.12.0, based on Mojang's 26.70 release notes; 2.13.0-beta is not the default. Exact 26.71 runtime load still requires a OnePlus test.
- Current Mojang HUD sample provides candidate references for `heart_background`, XP bar textures and `selected_hotbar_slot`; most prototype assets (crosshair, hunger, armor, full hotbar and the 45×9 heart sheet) remain unmapped.
- Script API supports documented camera FOV, input-state events and ScreenDisplay text; it does not establish native Android drawing, OS-level raw input or hardware FPS telemetry.
- Android renderer/backend on Bedrock 26.71 / OnePlus CPH2467 remains **UNVERIFIED**. The Android OpenGL ES minimum requirement is not proof of the active backend.
- Android app overlays are separate OS windows and do not grant Minecraft process/game-state access. The existing StarLight shell remains a launcher, not an injection layer.
- Next validation: import/render the one-heart smoke test; load a minimal stable 2.12.0 behavior pack; test FOV, touch input and ScreenDisplay; record runtime renderer evidence if exposed.
- No code/assets changed; no implementation, Phase 1B or Core R4 changes authorized.
