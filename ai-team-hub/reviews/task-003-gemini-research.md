# TASK-003 — Gemini Bedrock Research & QA Report

- **Submitted by:** Gemini
- **Coordinated by:** ChatGPT, Architect & Coordinator
- **Submission date:** 2026-12-26
- **State:** Submitted; coordinator spot-check completed; exact-version and device QA remain open.
- **Mode:** Research only. No implementation or project asset changes.

## Executive Summary

Resource packs can provide cosmetic UI and texture customization within the boundaries of Bedrock's supported pack system. The official Script APIs provide player-scoped camera, input, and on-screen display features, plus forms and reactive DDUI. These APIs do not establish a native Android overlay, OS-level input hook, or hardware-accurate FPS measurement path.

## 1. Bedrock Resource Packs

### UI JSON and texture integration

Microsoft documents `_ui_defs.json` as the file listing UI JSON files to load. Its `ui_defs` array contains resource-pack-root-relative paths, commonly beginning with `ui/`.

Official source:
- https://learn.microsoft.com/en-us/minecraft/creator/reference/content/jsonuireference/examples/jsonuicomponents/ui_defs?view=minecraft-bedrock-stable
- https://learn.microsoft.com/en-us/minecraft/creator/reference/content/jsonuireference/examples/jsonuilist?view=minecraft-bedrock-stable

**Practical fit for Phase 1A**
- Plausible: cosmetic texture swaps and supported UI element styling.
- Not established by this report: exact compatibility of every prototype PNG/sprite sheet, atlas merge behavior on the target game build, or successful import/rendering in Minecraft.
- Required next check: validate each actual texture path, atlas entry, dimensions, UVs, and UI reference against the exact target Bedrock build and then load-test the pack.

## 2. Official Script API

| Surface | What official docs establish | Starlight fit / limitation |
|---|---|---|
| `Player.camera` / `Camera.setFov()` | A Player exposes a Camera; Camera documents `setFov()`. | A viable research path for scripted FOV/zoom in a supported behavior-pack world. It is not proof of a universal client-side toggle independent of a world or pack. |
| `Player.inputInfo` | Player exposes InputInfo; it documents `getButtonState()` and `getMovementVector()`. | Useful for gameplay-level input awareness. Microsoft warns very quick press/release may not be observed by polling. |
| `world.afterEvents.playerButtonInput` | Event fires when an InputButton state changes; event data includes player, button, and new state. | Better documented event path for state changes, but still a Bedrock script event, not an OS/Android raw-input hook. |
| `Player.onScreenDisplay` | Player exposes ScreenDisplay methods. | Useful for supported HUD text/title/action-bar-type output; not arbitrary native canvas drawing. |
| `@minecraft/server-ui` DDUI | Microsoft documents CustomForm, MessageBox, Observables, and reactive updates while forms remain open. | Suitable for settings/dialog forms; not evidence of a persistent free-positioned native HUD canvas. |

Official sources:
- Player: https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/player?view=minecraft-bedrock-stable
- Camera: https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/Camera?view=minecraft-bedrock-stable
- InputInfo: https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/inputinfo?view=minecraft-bedrock-stable
- Player button input event: https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/PlayerButtonInputAfterEvent?view=minecraft-bedrock-stable
- WorldAfterEvents: https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/WorldAfterEvents?view=minecraft-bedrock-stable
- DDUI guide: https://learn.microsoft.com/en-us/minecraft/creator/documents/scripting/intro-to-ddui?view=minecraft-bedrock-stable

## 3. Version Compatibility

Gemini's initial range of Bedrock 26.0–26.60 and `@minecraft/server` 2.5.0+ is **not yet established as a single compatible target matrix**.

Coordinator spot-check of Microsoft Learn on 2026-12-26:
- The stable `@minecraft/server` module reference lists 2.12.0 and describes it as the latest stable module version in its documented context; it also lists preview versions separately.
- The changelog includes later stable and preview entries, so the exact module version must be selected against the actual Minecraft release and pack manifest.
- The UI `ui_defs` reference documents the file structure, but it does not guarantee that every UI override remains compatible across all Bedrock versions.

Sources:
- https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/minecraft-server?view=minecraft-bedrock-stable
- https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/changelog?view=minecraft-bedrock-stable

**Decision:** Do not freeze a minimum engine version or Script API dependency from the broad range in the initial report. First record the exact Minecraft version installed on each test device, then choose the matching stable API module and validate the manifest.

## 4. Device QA Plan — Not Yet Run

| Test area | Chromebook | OnePlus CPH2467 |
|---|---|---|
| Pack import and activation | Pending | Pending |
| HUD scaling / resolution changes | Pending | Pending |
| Texture and UV correctness | Pending | Pending |
| Touch input / button transitions | Touch and keyboard mapping pending | Touch mapping pending |
| Camera FOV / zoom behavior | Pending | Pending |
| Content-log and script errors | Pending | Pending |
| Performance comparison | Pending | Pending |

Suggested safe tests:
1. Import a minimal test pack into a disposable test world; inspect content-log errors.
2. Check each UI texture and UV mapping at the device's normal display scale and after a resolution/window-size change where supported.
3. Exercise documented input events with ordinary tap/hold/release and keyboard/controller transitions; record what the API reports without treating it as an OS-level input feed.
4. Try camera FOV behavior only in a test world with the behavior pack enabled.
5. Compare visual behavior and performance observations across both devices; do not claim hardware FPS telemetry from Script API timing alone.

## 5. Coordinator Review — Findings and Caveats

**Accepted as supported by official documentation**
- `_ui_defs.json` lists UI JSON resources through `ui_defs`.
- Player exposes `camera`, `inputInfo`, and `onScreenDisplay`.
- Camera exposes `setFov()`.
- InputInfo exposes button-state and movement-vector methods; the documentation warns polling can miss very quick press/release.
- `playerButtonInput` is documented as a button-state-change event.
- DDUI supports reactive forms and Observable-driven updates.

**Needs further verification**
- Whether the 15 prototype assets map correctly to the exact target Bedrock texture/UI paths.
- Current atlas/flipbook integration and override behavior for the target game build.
- Exact Minecraft release ↔ `@minecraft/server` module version pairing.
- Input behavior on the user's Chromebook and OnePlus.
- Any claim of accurate FPS/frametime telemetry or performance improvement.

**Not demonstrated**
- Native Android overlay or OS-level input hooks through official Script API.
- Successful pack import, in-game display, or device QA.
- Any change to Preloader licensing status.

## Project Restrictions

- Research only; no implementation in this task.
- Phase 1B remains unapproved.
- Frozen C++ Core R4 remains untouched.
- No native integration is authorized by this report.
