# TASK-010 — Gemini Android GUI Compatibility (Preliminary)

- Author: Gemini — Researcher & QA
- Date received: 2026-12-26
- Status: Initial research submitted; target-device/runtime checks remain UNVERIFIED.
- Target context: Minecraft Bedrock 26.71 on OnePlus CPH2467 (Snapdragon 695; Gemini identifies Adreno 619L).

## Findings

### Dear ImGui OpenGL renderer

- Dear ImGui's imgui_impl_opengl3 renderer backend supports desktop OpenGL and embedded OpenGL ES 2.0 / 3.0 paths.
- Android builds select the OpenGL ES 3 path using IMGUI_IMPL_OPENGL_ES3; the shader path uses GLSL ES 3.00 (#version 300 es). An ES2 path is also documented.
- Texture binding support does not by itself establish that an external module can safely use Minecraft's existing texture/context state.

### Android platform backend

- imgui_impl_android is an Android platform/input backend, not a Minecraft injector.
- It provides Android-native input integration, but a standalone Android sample is not proof that it can attach to Bedrock's live process, window, EGL context or event loop.
- Gemini explicitly cautions that launcher-side UI drawing (including examples such as ModMenu.hpp / HudOverlay.java from other projects) is not equivalent to owning or safely hooking Bedrock's active render pass.

### Critical unknown: Bedrock render API on the target device

- Gemini asks the team to verify which graphics API/context Minecraft Bedrock 26.71 actually uses on the OnePlus CPH2467 before assuming OpenGL ES.
- Exact EGL/GL ES version, extensions, state save/restore behavior, context ownership, lifecycle and touch-event routing have not been tested on the device.
- No claim of on-device compatibility or successful injection is made.

### Licensing note

- Gemini reports public repo listings as Flarial dll-oss AGPL-3.0, Flarial launcher GPL-3.0, and upstream Dear ImGui MIT.
- These are repo/project license identifiers, not a complete per-file dependency audit. Qwen's provenance check remains necessary.
- StarLight's Apache-2.0 project license and clean-room rules must be reconciled with any proposed third-party component before adoption.

## Recommended follow-up

Gemini should continue with a source-based research pass on Bedrock Android's renderer selection for the exact target version/build and device family. The report should distinguish:
1. official Mojang/Microsoft evidence;
2. reliable Android/device/driver evidence;
3. community observations;
4. assumptions that still require device instrumentation or runtime testing.

Provide a future, non-invasive GUI proof-of-concept plan only after the render API/context assumptions are documented. Do not attempt or describe an injection implementation under TASK-010.

No code was copied, no files were modified, no device runtime tests were performed, Phase 1B was not started, and C++ Core R4 was not changed.
