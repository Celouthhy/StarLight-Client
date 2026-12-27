# TASK-006 — Bedrock 26.71 Phone Integration Research

- **Prepared by:** ChatGPT — Architect & Coordinator
- **Date:** 2026-12-27
- **Target:** Minecraft Bedrock 26.71 on OnePlus CPH2467
- **Mode:** Research only
- **Status:** Research report submitted; runtime/device validation remains pending.
- **Restrictions:** No code or asset edits, no implementation, no Phase 1B, and no changes to frozen C++ Core R4.

## Executive summary

1. **Resource-pack mapping is partial, not complete.** The current public Mojang Bedrock sample HUD JSON directly references several UI texture paths. A few prototype assets have plausible target paths, but the prototype as a whole is not mapped or accepted as a working HUD pack.
2. **Stable Script API starting point:** use `@minecraft/server` **2.12.0** as the conservative stable dependency for the 26.70/26.71 release family. The official 26.70 changelog released 2.12.0 as stable and 2.13.0-beta as beta. The 26.71 hotfix notes do not announce a Script API module change. This is a documentation-based recommendation, not a substitute for loading and testing the pack on the exact installed 26.71 build.
3. **Script API can support limited world-scoped features.** `Player.camera.setFov()` is a documented route for a behavior-pack camera/FOV experiment; input APIs expose button transitions and movement data; ScreenDisplay provides titles/action-bar text and HUD visibility controls. These APIs do not provide a native Android drawing canvas, OS-wide input hooks, or documented hardware FPS/frametime telemetry.
4. **Android renderer remains unverified for this exact game build/device.** Minecraft's Android requirements specify OpenGL ES 3.1 or higher as a supported graphics capability, but that minimum requirement alone does not prove which backend the installed 26.71 build actually uses. No official 26.71-specific backend declaration for OnePlus CPH2467 was found in the reviewed sources. Do not hard-code an OpenGL ES or Vulkan assumption into the adapter yet.
5. **The existing StarLight Android shell is not an injection layer.** Android documents that apps run in separate processes with file-permission isolation. An application overlay is a separate system window requiring user-granted permission; it does not provide Minecraft process/game-state access or become part of the game's own render pipeline.

## 1. Target-version and Script API compatibility

### Evidence

- Mojang's [26.70 changelog](https://feedback.minecraft.net/hc/en-us/articles/50315932701837-Minecraft-Bedrock-Edition-26-70-Changelog) says `@minecraft/server` **2.12.0** was released and **2.13.0-beta** was added.
- Microsoft's [stable module reference](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/minecraft-server?view=minecraft-bedrock-stable) currently documents 2.12.0 as the stable module version in the 1.27.0-beta.22 documentation context.
- The [26.71 hotfix changelog](https://feedback.minecraft.net/hc/en-us/articles/51139845580557-Minecraft-Bedrock-Edition-26-71-Hotfix-Changelog) lists gameplay, input and stability fixes, but does not announce a Script API module version change.
- Microsoft explains that Script API module versions are independently versioned and do not equal the Minecraft product version: [Script Module Versioning](https://learn.microsoft.com/en-us/minecraft/creator/documents/scripting/versioning?view=minecraft-bedrock-stable).

### Recommendation

| Dependency | Recommendation for first 26.71 test | Confidence |
|---|---|---|
| `@minecraft/server` | **2.12.0** stable | Best supported stable starting point from official 26.70 release notes; exact 26.71 runtime still needs testing |
| `@minecraft/server` | 2.13.0-beta | Do not use as default; beta only |
| `@minecraft/server-ui` | Select only after checking the exact API module version and required features | Exact 26.71 pairing not yet verified in this task |

Do not copy a preview/beta dependency from a creator sample without confirming that the target game build supports it. A successful manifest parse is not proof that the script module loads at runtime.

## 2. Verified Script API capabilities and limits

| API surface | Documentation establishes | Starlight relevance / boundary |
|---|---|---|
| `Player.camera` and `Camera.setFov()` | A player exposes a Camera; Camera exposes `setFov()`. | Candidate for a behavior-pack, world-scoped FOV/zoom proof of concept. Not evidence of a client-wide toggle independent of a world or behavior pack. |
| `Player.inputInfo` | Exposes input mode, button-state polling and movement vector. | Useful for supported gameplay input awareness. Polling can miss very quick press/release transitions. |
| `world.afterEvents.playerButtonInput` | Reports a player's button-state transition. | Better event-based test for button changes, but still a Script API event—not an Android raw-input hook. |
| `Player.onScreenDisplay` / `ScreenDisplay` | Supports action-bar text, titles/subtitles and HUD visibility controls. | Useful for simple script-driven text/status output. Not an arbitrary positioned native canvas or full custom HUD renderer. |
| FPS / frametime | No documented Player API for hardware frame rate or frame-time telemetry was identified in the reviewed references. | Do not claim a Script API FPS counter is accurate. Native measurement would need a separately verified route. |

Relevant Microsoft references:
- [Player](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/player?view=minecraft-bedrock-stable)
- [Camera](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/camera?view=minecraft-bedrock-stable)
- [InputInfo](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/inputinfo?view=minecraft-bedrock-stable)
- [PlayerButtonInputAfterEvent](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/PlayerButtonInputAfterEvent?view=minecraft-bedrock-stable)
- [ScreenDisplay](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/screendisplay?view=minecraft-bedrock-stable)

## 3. HUD texture path and prototype asset mapping

### Source basis

The current public [Mojang bedrock-samples HUD file](https://github.com/Mojang/bedrock-samples/blob/8f675ac1018d3c170a8cc1027421275c7867ad2b/resource_pack/ui/hud_screen.json) was inspected at commit `8f675ac1018d3c170a8cc1027421275c7867ad2b`. It contains direct UI texture references including:

- `textures/ui/heart_background` — 9×9 image element.
- `textures/ui/experiencebarempty`
- `textures/ui/experiencebarfull` — clipped from the left according to XP progress.
- `textures/ui/selected_hotbar_slot` — selected slot image, declared at 24×24.
- `textures/ui/hotbar_0` and `textures/ui/hotbar_8` — used for left/right artwork in the hotbar ellipsis panels.
- `textures/ui/hotbar_start_cap` and `textures/ui/hotbar_end_cap` — hotbar end caps.

This is a public sample on a pinned repository commit, **not a version-pinned extraction of the actual 26.71 game assets**. It proves that the sample UI JSON refers to these paths; it does not prove that all corresponding overrides work in 26.71 on Android.

Microsoft's [`_ui_defs.json` documentation](https://learn.microsoft.com/en-us/minecraft/creator/reference/content/jsonuireference/examples/jsonuicomponents/ui_defs?view=minecraft-bedrock-stable) describes how UI JSON screen files are listed for loading. That documentation does not certify every vanilla-screen override on every current platform/build.

### Prototype mapping

Prototype source: `ai-team-hub/reviews/starlight-phase1a-chatgpt-prototype/ASSET_INVENTORY.md`.

| Prototype asset | Existing size | Candidate mapping | Finding |
|---|---:|---|---|
| `crosshair_dot.png` | 32×32 | None verified | No matching direct texture reference found in the inspected HUD sample. |
| `crosshair_cross.png` | 32×32 | None verified | No matching direct texture reference found in the inspected HUD sample. |
| `crosshair_circle.png` | 32×32 | None verified | No matching direct texture reference found in the inspected HUD sample. |
| `hotbar.png` | 182×22 | None verified for the complete bar | The sample uses a custom hotbar renderer and separate cap/slot elements; it does not establish one full-bar texture slot matching this file. |
| `hotbar_selected.png` | 22×22 | `textures/ui/selected_hotbar_slot` | Plausible candidate, but sample declares the selected image as 24×24. Exact size/UV/runtime compatibility is unverified. |
| `hearts_sheet.png` | 45×9 | None verified for the full sheet | The sample references a separate 9×9 `heart_background` image and uses a custom heart renderer. The 45×9 sheet is not shown as a direct sheet binding. |
| `hunger_sheet.png` | 45×9 | None verified | HUD sample uses a custom hunger renderer; no direct texture path for this sheet was established. |
| `armor_sheet.png` | 45×9 | None verified | HUD sample uses a custom armor renderer; no direct texture path for this sheet was established. |
| `xp_bar_empty.png` | 182×5 | `textures/ui/experiencebarempty` | Plausible candidate by role and 5-pixel height; filename differs and actual 26.71 asset dimensions/UVs are unverified. |
| `xp_bar_full.png` | 182×5 | `textures/ui/experiencebarfull` | Plausible candidate by role and 5-pixel height; filename differs and the sample clips it by progress. Exact runtime match is unverified. |
| `pack_icon.png` | 256×256 | Resource-pack icon only | Not an in-game HUD texture. The previous independent review reported a PNG decoding problem; this remains a separate asset-validation issue. |

### One-heart smoke test

The separate `StarLight_One_Heart_HUD_Smoke_Test_0.1.1.mcpack` overrides only `textures/ui/heart_background.png` at 9×9. The Mojang sample contains a matching `heart_image` reference at 9×9, making this a reasonable single-texture test candidate.

**Acceptance is still pending:** Minecraft import success and visible in-game HUD override are separate checks. The public sample is not an exact 26.71 game extract, so a no-change result must not be treated as proof that arbitrary other paths work.

## 4. Android renderer and integration context

### Renderer finding

- Minecraft's [Android requirements and troubleshooting page](https://help.minecraft.net/hc/en-us/articles/4408896232461-Minecraft-Java-Edition-and-Bedrock-Edition) specifies **OpenGL ES 3.1 or higher** as the Android graphics capability requirement.
- That is a device requirement, not a build-specific statement of the active graphics backend.
- The reviewed official 26.71 hotfix notes do not identify the renderer backend.
- No official source reviewed here confirms the exact active backend/context for Bedrock 26.71 on OnePlus CPH2467.

**Status: UNVERIFIED.** Do not freeze the adapter to GLES or Vulkan based only on the device's supported graphics APIs or on reports for other devices/versions. Record runtime evidence from the target phone before selecting a renderer-specific integration path.

### Android app boundary

- Android's [application fundamentals documentation](https://developer.android.com/guide/components/fundamentals) explains that apps run in separate processes with file permissions that restrict access to other apps.
- Android's [SYSTEM_ALERT_WINDOW permission reference](https://developer.android.com/reference/android/Manifest.permission#SYSTEM_ALERT_WINDOW) describes an application overlay window that appears above other apps after the user grants permission.
- The overlay mechanism is an OS-level window. It does not itself provide Minecraft memory/game-state access, a supported Bedrock plugin interface, or drawing inside RenderDragon's own frame.
- The current StarLight Android shell's tested behavior—detecting and launching the installed Minecraft package—remains a launcher-shell capability only. It does not demonstrate injection or native in-game modules.

**Integration conclusion:** no public, officially supported native C++ extension point for the exact 26.71 Android client was established by this research. Native integration remains a separate gated investigation. Existing Preloader/licensing/provenance blockers are unchanged; this task does not authorize reuse or bundling.

## 5. OnePlus CPH2467 phone-only validation checklist

Run only after a separate test pack/behavior pack is approved for testing. Use a disposable test world and keep the existing Core R4 and prototype assets unchanged.

### A. Record baseline
- [ ] Record the full Minecraft version/build string shown by the installed game.
- [ ] Record Android version and device model.
- [ ] Record Minecraft graphics mode/settings and screen resolution/scale.
- [ ] Record whether the test uses the official Play Store Minecraft installation.
- [ ] Capture the initial HUD and note any active resource packs.

### B. Resource-pack path validation
- [ ] Import the one-heart smoke-test pack.
- [ ] Record import success/failure separately.
- [ ] Activate it in a disposable world or global resources, with conflicting packs disabled.
- [ ] Enter a world with the survival HUD visible.
- [ ] Record whether the 9×9 heart-background override is visible.
- [ ] Capture a screenshot for both pass and no-change outcomes.
- [ ] Do not infer that unrelated crosshair, hunger, armor or hotbar prototype files work from a heart-only pass.

### C. Script API module validation
- [ ] Use a minimal behavior pack declaring stable `@minecraft/server` 2.12.0.
- [ ] Confirm the pack loads without a missing-module or script initialization error.
- [ ] Record the content/script log output.
- [ ] Test one documented `ScreenDisplay` text output.
- [ ] In a disposable world, test a temporary camera FOV change and reset using `Player.camera` / `Camera.setFov()`.
- [ ] Test touch input state reporting with normal tap, hold and release interactions.
- [ ] Confirm no script behavior is mistaken for a native overlay or hardware FPS measurement.

### D. Renderer and performance evidence
- [ ] Capture available runtime/log evidence that identifies the active graphics backend and context, if exposed by the installed build.
- [ ] Record whether evidence explicitly identifies GLES or Vulkan; if it does not, keep the result **unknown**.
- [ ] Record crashes, visual corruption, overlay conflicts and input issues without attempting unsupported runtime modifications.
- [ ] Do not report Script API tick timing as hardware FPS or frametime.

## 6. Compatibility and decision table

| Area | Current result | Next evidence needed |
|---|---|---|
| Stable Script API | 2.12.0 is the recommended starting point | Successful 26.71 behavior-pack load on OnePlus |
| Script zoom/FOV | Documented API candidate | In-world test and reset behavior |
| Script input | Documented touch/input APIs | OnePlus touch test; note polling limitations |
| Script HUD text | Documented title/action-bar support | In-world display test |
| Accurate FPS/frametime | Not established by reviewed Script API | Separate native measurement research |
| Heart background texture | Direct sample path and matching 9×9 smoke test | Import + visible 26.71 HUD result |
| Selected hotbar texture | Direct sample path; prototype is 22×22 vs sample 24×24 | Exact target build test |
| XP bar textures | Direct sample paths; prototype dimensions look plausible | Exact target build test |
| Crosshair/hunger/armor/full hotbar | No prototype mapping verified | Version-specific vanilla asset/UI inspection |
| Android graphics backend | Unverified for 26.71 on CPH2467 | Runtime evidence from target phone |
| Native C++ integration | No supported 26.71 Android extension point established | Separate approved platform/runtime research |
| Android app overlay | OS-level overlay possible with user permission | Does not solve game-state access or in-renderer drawing |

## 7. Final recommendation

- Keep C++ Core R4 frozen.
- Keep the resource pack, Script API behavior pack, and native Android client as distinct layers.
- Use stable `@minecraft/server` 2.12.0 as the first test dependency, subject to 26.71 runtime validation.
- Treat FOV/zoom through Script API as a limited world-scoped experiment, not the final native Zoom module.
- Use the one-heart smoke test as the first texture-path test; do not map the rest of the prototype by guesswork.
- Do not choose a native renderer backend or claim a working native overlay until the OnePlus 26.71 runtime has supplied evidence.
- Do not change assets, write integration code, alter Core R4, or start Phase 1B under TASK-006.

## Sources

1. [Minecraft: Bedrock Edition 26.70 Changelog — Mojang](https://feedback.minecraft.net/hc/en-us/articles/50315932701837-Minecraft-Bedrock-Edition-26-70-Changelog)
2. [Minecraft: Bedrock Edition 26.71 Hotfix Changelog — Mojang](https://feedback.minecraft.net/hc/en-us/articles/51139845580557-Minecraft-Bedrock-Edition-26-71-Hotfix-Changelog)
3. [`@minecraft/server` Module — Microsoft Learn](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/minecraft-server?view=minecraft-bedrock-stable)
4. [Script Module Versioning — Microsoft Learn](https://learn.microsoft.com/en-us/minecraft/creator/documents/scripting/versioning?view=minecraft-bedrock-stable)
5. [Player — Microsoft Learn](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/player?view=minecraft-bedrock-stable)
6. [Camera — Microsoft Learn](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/camera?view=minecraft-bedrock-stable)
7. [InputInfo — Microsoft Learn](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/inputinfo?view=minecraft-bedrock-stable)
8. [PlayerButtonInputAfterEvent — Microsoft Learn](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/PlayerButtonInputAfterEvent?view=minecraft-bedrock-stable)
9. [ScreenDisplay — Microsoft Learn](https://learn.microsoft.com/en-us/minecraft/creator/scriptapi/minecraft/server/screendisplay?view=minecraft-bedrock-stable)
10. [Mojang bedrock-samples HUD JSON — pinned commit](https://github.com/Mojang/bedrock-samples/blob/8f675ac1018d3c170a8cc1027421275c7867ad2b/resource_pack/ui/hud_screen.json)
11. [JSON UI `ui_defs` — Microsoft Learn](https://learn.microsoft.com/en-us/minecraft/creator/reference/content/jsonuireference/examples/jsonuicomponents/ui_defs?view=minecraft-bedrock-stable)
12. [Minecraft Android requirements — Minecraft Help](https://help.minecraft.net/hc/en-us/articles/4408896232461-Minecraft-Java-Edition-and-Bedrock-Edition)
13. [Android application fundamentals — Android Developers](https://developer.android.com/guide/components/fundamentals)
14. [Android SYSTEM_ALERT_WINDOW — Android Developers](https://developer.android.com/reference/android/Manifest.permission#SYSTEM_ALERT_WINDOW)
