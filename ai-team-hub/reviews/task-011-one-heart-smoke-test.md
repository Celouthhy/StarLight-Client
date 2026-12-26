# TASK-011 — Phase 1A One-Texture HUD Smoke Test

- Date: 2026-12-26
- Owner: ChatGPT (Architect & Coordinator)
- Target device: OnePlus CPH2467
- Target game: Minecraft Bedrock 26.71
- Status: **Pack created and structurally validated; device import/render test pending.**
- Pack: `ai-team-hub/releases/StarLight_One_Heart_HUD_Smoke_Test_0.1.1.mcpack`
- SHA-256: `83e15f62460400a010118762ed8e511b7fc3bdac8e592734328e54ee2de899b5`
- Pack build commit: `068fab496868a6024e7c3160dd306e48caf078f3`

## Goal

Test one known resource-pack texture override independently of the unfinished Phase 1A concept kit. This is a single-texture smoke test, not a finished HUD pack.

## Evidence for candidate path

Mojang's public `bedrock-samples` repository's current `resource_pack/ui/hud_screen.json` defines a `heart_image` whose texture is `textures/ui/heart_background` and whose size is `[9, 9]`:
- https://github.com/Mojang/bedrock-samples/blob/main/resource_pack/ui/hud_screen.json

This supports `textures/ui/heart_background.png` as a reasonable candidate override. However, the sample is on the moving `main` branch and is not a version-pinned Bedrock 26.71 resource extract. The exact target-version behavior must be proven on the OnePlus device.

Mojang's Bedrock 26.71 hotfix notes (posted 15 December 2026) mention a rebuilt main menu and a resource-pack activation fix, but do not publish HUD texture changes:
- https://feedback.minecraft.net/hc/en-us/articles/51139845580557-Minecraft-Bedrock-Edition-26-71-Hotfix-Changelog

The community Bedrock Wiki notes that JSON UI is being deprecated in favor of Ore UI and that Ore UI is hardcoded / not modifiable by resource packs. This reinforces that only a runtime test can establish whether the in-game HUD slot remains overridable on the target build:
- https://wiki.bedrock.dev/json-ui/json-ui-intro

## Pack contents

- `manifest.json` — resource-pack manifest, format version 2, resource module, unique UUIDs.
- `pack_icon.png` — newly generated 256×256 RGBA PNG.
- `textures/ui/heart_background.png` — newly generated 9×9 RGBA teal test heart.
- `README.md` — scope and caveats.

The test texture changes the heart-background texture slot, not the health fill renderer, half-heart renderer, hunger, armor, hotbar, or crosshair. If the override works, it may affect every empty-heart background instance that uses that texture, not just one health position.

## Structural validation completed

- Both PNGs opened and fully decoded with Pillow.
- Heart texture dimensions verified as 9×9.
- Pack icon dimensions verified as 256×256.
- Manifest parsed as JSON.
- Header and module UUIDs are unique.
- ZIP archive CRC / integrity test passed.
- Archive contains exactly the README, manifest, pack icon and one texture override.
- Archive size: 3,139 bytes.
- SHA-256 recorded above.

These checks establish package structure only. They do not establish that Minecraft imports the pack, that the target version resolves this texture path, or that the HUD renders the replacement.

## Device test procedure

1. Download the `.mcpack` to the OnePlus CPH2467.
2. Open it from Downloads / the file manager with Minecraft.
3. Confirm Minecraft reports that the pack import succeeded.
4. In Minecraft Settings → Global Resources → My Packs, select and activate the smoke-test pack. Alternatively, activate it for a test world if preferred.
5. Enter a Survival world with the HUD visible. Place the pack above any other resource packs that might override the same texture.
6. Check whether the empty-heart background changes to the teal test heart. Capture a screenshot if it does or does not.
7. Report import success/failure separately from HUD render success/failure.

## Acceptance criteria

- **Import pass:** Minecraft imports and lists the pack without an error.
- **HUD override pass:** the target Bedrock 26.71 HUD visibly renders the teal heart-background replacement.
- **Not a pass:** import success alone.
- **If import passes but no HUD change appears:** do not force a UI JSON edit based on assumption. Re-check the exact 26.71 game assets / renderer path before changing the pack.

## Boundaries

- This test does not close Phase 1A or certify a complete HUD pack.
- No code was copied from Flarial.
- No C++ Core R4 changes.
- No native Android integration.
- Phase 1B remains unauthorized.
