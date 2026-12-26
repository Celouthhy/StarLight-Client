# TASK-010 — Claude Source and Dependency Audit

- Author: Claude — Lead Developer
- Date received: 2026-12-26
- Status: Submitted; research only.
- Repository examined: https://github.com/flarialmc/dll-oss
- Branch / revision: main @ 40ad1870efd021138241192894cfbfacef1aefa5
- Method limitations: repository file listing, selected headers/includes, build configuration and README review. ClickGUI/module implementations were not read in full or compiled. Some coupling counts are keyword heuristics, not a complete dependency graph.

## Executive result

Claude recommends **no direct reuse of Flarial-authored client code** for StarLight's Android native client. The inspected client is AGPL-3.0, Windows-oriented and tightly coupled to Windows rendering/game-SDK facilities. StarLight's existing C++ Core R4 already has its own module, settings, event and HUD abstractions.

This is an engineering recommendation for this target and project direction, not a legal opinion that every possible use of AGPL code is categorically impossible. Any copying/adaptation of AGPL-covered files would require a separate licensing and distribution review before use.

## Component map

| Path / component | Decision | Evidence / rationale |
|---|---|---|
| src/Client/Module/Modules/ClickGUI/ | REJECT FOR CODE REUSE; feature-level reference only | ClickGUI includes Client.hpp, SDK packets, WinRT/platform utilities, input listener, D2D engine, swapchain hook and script components. Not a portable Android UI module. |
| src/Client/GUI/ | REJECT | Claude reports 58 source files, 31 with Windows/DirectX/SDK/render coupling. Constraints.hpp includes d2d1.h. |
| src/Client/Module/Modules/Module.hpp | REJECT | Includes d2d1.h and dwrite.h; uses DWRITE_TEXT_ALIGNMENT. |
| src/Client/Module/Manager.cpp | REJECT | Imports/initializes essentially every Flarial module; not a small portable component. |
| src/Client/Module/ModuleRegistry.*, IModule.hpp | REFERENCE ONLY | Some abstractions look more portable, but are AGPL-root-repo code and overlap StarLight Core R4's existing registry/module system. |
| src/Config/Settings.hpp | REFERENCE ONLY | Uses JSON/logger abstractions, but is AGPL-root-repo code and overlaps StarLight settings. |
| src/Client/Events/ | REFERENCE ONLY | Event manager couples to game SDK and NuvolaEventSystem. |
| src/Client/Hook/, src/SDK/, src/Utils/Memory, src/Utils/Render | REJECT | Windows/game-version-specific hook, SDK, memory and render dependencies. |
| src/Scripting/ | REJECT | Out of scope and coupled to Flarial client/module framework. |
| src/Client/Module/Modules/Doom/ | REJECT | Doom module README attributes ozkl/doomgeneric and reproduces a GPL version 2 license. Do not presume the root AGPL notice is the only license in this tree. Whether the precise applicable variant is GPL-2.0-only or another form needs provenance verification. |
| src/Assets/ | REJECT | Per-asset provenance not established; includes branding and third-party artwork/fonts/audio. |
| lib/ImGui/ | REJECT THIS VENDORED COPY | Version identified by Claude as 1.91.8; contains DX11, DX12 and Win32 backends, with no Android/GLES backend in the inspected folder. Use upstream candidate instead. |
| Upstream ocornut/imgui | REUSE CANDIDATE | MIT-licensed. Claude reports latest stable tag seen as v1.93.1. Still requires Android feasibility and dependency review. |

## Third-party / vendored dependency gaps

Claude identified the following as needing Qwen's independent provenance and license check. These are not approved StarLight dependencies.

| Component | Evidence observed | Remaining verification |
|---|---|---|
| lib/minhook | BSD-style notice in header | Windows-specific; reject for Android. Verify exact upstream/version if documenting. |
| lib/asio | Boost Software License 1.0 notice | Verify exact version and complete notice. |
| lib/curl | SPDX marker curl | Identify all bundled components and complete licenses. |
| lib/json | SPDX MIT marker and one Apache mention | Determine which files/components carry which notice. |
| lib/xorstr.hpp | Apache notice mention | Verify upstream and complete notice. |
| lib/miniaudio.h, miniz, stb_image_write.h | Public-domain / MIT text observed | Verify exact file terms, version and attribution requirements. |
| lib/lua | MIT notice mention | Verify full license and version. |
| lib/crow, lib/freetype, lib/glm, lib/kiero, HTTPRequest | No license file/header match found in Claude's scoped search | Unknown is not equivalent to unlicensed; inspect upstream/package metadata. |
| FetchContent dependencies: entt, NuvolaEventSystem, libhat, fmt, magic_enum, LuaBridge3, safetyhook, jsoncpp, discord-presence, rift | Listed in CMake FetchContent declarations | Verify each upstream license and exact resolved commit. Several tags point to moving main/master, so builds may not be reproducible. |

## Licensing notes and cautions

- GitHub identifies the dll-oss repository root license as AGPL-3.0.
- A component's exact licensing must be checked at file/upstream level. A repository root license should not be assumed to replace notices for independent third-party components.
- Directly copying/adapting AGPL-covered Flarial code could trigger strong-copyleft obligations for the covered/combined work. The precise scope depends on facts and applicable law; obtain a proper license review before any such use.
- The Doom module README explicitly reproduces GPL version 2 text and attributes ozkl/doomgeneric. The report does not establish whether a later-version option applies.
- Dear ImGui upstream is MIT. Preserve its license/copyright notice and pin the exact revision if selected. Check any additional embedded third-party notices before distribution.
- This report is not legal advice.

## Dear ImGui and Android

- The Flarial vendored copy inspected by Claude is Windows-backend focused.
- The separate upstream Dear ImGui project has Android and OpenGL ES backends, and is the stronger GUI-library candidate.
- Dear ImGui does not provide Minecraft Bedrock process integration, a Bedrock render hook, an EGL context bridge or safe touch routing.
- Bedrock's actual rendering API/context on the target OnePlus CPH2467 and Bedrock 26.71 remains unverified. Gemini has been asked to investigate this rather than assume GLES.

## Recommendation

1. Do not copy Flarial-authored client code into StarLight.
2. Treat Flarial's ClickGUI only as a high-level feature reference; StarLight UI should be independently designed and implemented.
3. Keep upstream Dear ImGui as a separate MIT candidate pending Android/Bedrock feasibility and provenance review.
4. Qwen should independently verify the dependency/license table and flag unresolved notices.
5. Grok should review the report when available.

No code was copied, built, committed or modified by Claude under this task. No Phase 1B work or C++ Core R4 changes occurred.
