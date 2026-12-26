# TASK-010 — Preliminary Flarial Code-Reuse Audit

- Prepared by: ChatGPT — Architect & Coordinator
- Date: 2026-12-26
- Scope: Public repository metadata, README, build configuration, selected source paths, fork comparison and Android backend/sample files.
- Status: PRELIMINARY — awaiting Claude, Gemini, Qwen and (when available) Grok review. This is not final integration approval.

## Executive summary

The best initial shortcut is not to transplant Flarial's Windows ClickGUI or injector. It is to evaluate Dear ImGui as a separate MIT-licensed GUI dependency and use its upstream Android and OpenGL ES backends as a starting point. A custom StarLight bridge would still be required to render inside Bedrock and route input safely.

## Findings

### 1. Flarial dll-oss

Repository: https://github.com/flarialmc/dll-oss

- GitHub repository metadata identifies the repository license as GNU AGPL-3.0.
- README: https://github.com/flarialmc/dll-oss/blob/main/README.md
  - States the public source model excludes key private portions and delays version-specific updates.
  - Lists Windows 10/11 (64-bit) as supported platform.
  - Build guide requires MSVC and says Clang would not work.
- Build configuration: https://github.com/flarialmc/dll-oss/blob/main/CMakeLists.txt
  - Sets C++23.
  - Uses MSVC-specific compiler and linker switches.
  - Links D3D11, D3D12, DXGI, Windows libraries, and Windows-oriented dependencies/hooks.
- Entry point: https://github.com/flarialmc/dll-oss/blob/main/main.cpp
  - Includes Windows.h and Flarial Win32/client/render/hook facilities.
- ClickGUI: https://github.com/flarialmc/dll-oss/tree/main/src/Client/Module/Modules/ClickGUI
  - ClickGUI.cpp and ClickGUI.hpp exist; the implementation is a large Flarial module.
  - Treat the actual UI implementation as AGPL/provenance review required and tightly coupled until Claude maps dependencies.

Initial result: useful for feature/architecture reference; not a suitable Android code drop-in. Any actual AGPL code reuse is a separate owner decision, even if only selected files are copied.

### 2. Flarial's ImGui fork

Repository: https://github.com/flarialmc/imgui

- GitHub metadata identifies this as a fork of ocornut/imgui with MIT license.
- Its LICENSE.txt preserves the Dear ImGui MIT notice (copyright line in this fork is 2014–2024).
- Comparing upstream master to the fork's master showed 2 fork-only commits and 2,729 commits that the fork lacks relative to current upstream. The two fork-only commits affect CI workflow/toolchain files only. There is no evidence from this comparison that the fork adds a Flarial-specific GUI engine.
- It contains Android and OpenGL3 backends, but the fork is substantially behind upstream.

Initial result: prefer current upstream https://github.com/ocornut/imgui over the Flarial fork if Dear ImGui is selected. Verify the exact upstream revision and keep its MIT LICENSE.txt and copyright notices.

### 3. Android and OpenGL ES support in Dear ImGui

Files:
- https://github.com/flarialmc/imgui/blob/master/backends/imgui_impl_android.cpp
- https://github.com/flarialmc/imgui/blob/master/backends/imgui_impl_opengl3.cpp
- https://github.com/flarialmc/imgui/tree/master/examples/example_android_opengl3

Observed:
- Android backend is a platform/input backend and expects Android native APIs, including ANativeWindow; its source describes Android keyboard and mouse/touch/pen support, with some missing features.
- OpenGL3 backend documents embedded OpenGL ES 2.0 and 3.0 support; Android targets enable the ES path.
- Android sample builds ImGui core + Android platform backend + OpenGL3 renderer + Android native_app_glue as a shared native library and links android, EGL, GLESv3 and log.
- This demonstrates a standalone Android NativeActivity example, not an in-process Minecraft overlay or injection mechanism.

Initial result: a promising GUI foundation candidate. Integration into Bedrock would require StarLight's own host/window/context/render lifecycle bridge and touch/input integration. No such bridge has been implemented or tested.

### 4. Flarial's vendored ImGui inside dll-oss

Directory: https://github.com/flarialmc/dll-oss/tree/main/lib/ImGui

The inspected directory contains Dear ImGui core sources and DX11, DX12 and Win32 backend files. It does not show the Android backend. The DLL repository is therefore using Windows-oriented renderer/platform bindings.

Important provenance caveat: the root AGPL license does not automatically resolve the license of every third-party file vendored in the tree. Claude/Qwen must inspect individual copyright and license notices before any component-level reuse decision.

## Initial component decisions

| Component | Current decision | Reason |
|---|---|---|
| Current upstream Dear ImGui core | REUSE CANDIDATE | MIT; suitable to evaluate for native GUI widgets. Pin revision and preserve notice. |
| Dear ImGui Android backend | REUSE CANDIDATE | Android platform backend exists; integration model differs from a standalone app and needs proof. |
| Dear ImGui OpenGL3/GLES backend | REUSE CANDIDATE | Supports GLES2/3; must validate against Bedrock's existing render context before use. |
| Flarial ClickGUI implementation | REFERENCE ONLY / HOLD | Flarial AGPL-3.0 codebase and Windows-specific coupling; requires separate licensing decision. |
| Flarial injector, Win32 hooks, DirectX backends | REJECT for Android port | Windows platform dependencies do not map directly to Android ARM64/GLES. |
| Flarial icons/assets | REFERENCE ONLY | No copying without per-asset provenance and rights review. |

## Open questions for the team

1. Can Dear ImGui's Android backend be adapted to an already-running Bedrock NativeActivity/process without taking ownership of Bedrock's ANativeWindow or replacing its input loop?
2. What is the least intrusive render path for an injected Android module: integrate into an existing GLES context, create an independent surface, or use another host-supported mechanism? Do not choose without evidence.
3. Which of Flarial's ClickGUI settings/module abstractions are generic concepts versus inseparable from Windows hooks, signatures, SDK types or its private services?
4. Do the exact source files we might reuse have separate third-party license notices? Resolve before any future copying.
5. Would using upstream Dear ImGui directly be simpler and safer than using the stale Flarial fork? Preliminary answer: yes.

## Current recommendation

Continue the audit. Keep Flarial application code as reference only. Treat upstream Dear ImGui with Android + GLES as the leading GUI-library candidate, but do not start a Minecraft integration or injection proof-of-concept until Gemini maps the platform assumptions, Claude maps the host-side constraints, and the Project Owner approves a separate implementation task.


## Team submissions — 2026-12-26

### Claude source/dependency audit received

Claude's conclusion is **no direct reuse of Flarial-authored client code** for the Android target. The ClickGUI and core module/gui abstractions are tied to the Flarial game SDK and Windows/DirectX/Direct2D/WinRT facilities; StarLight Core R4 already has its own module, settings, event and HUD abstractions. The full path-by-path report is recorded in ai-team-hub/reviews/task-010-claude-source-audit.md.

New license/provenance flag: the Doom module README attributes ozkl/doomgeneric and includes GPL version 2 text. This is evidence that the root AGPL-3.0 label is not a complete inventory of every component's notices. Exact third-party provenance and all dependency licenses remain for Qwen to verify. Do not state the Doom license as GPL-2.0-or-later unless that version option is verified.

Claude's review method did not include full code compilation or exhaustive dependency graph analysis; some counts are keyword heuristics. Treat the report as a strong initial map, not an exhaustive legal or technical audit.

### Gemini Android compatibility findings received

Gemini confirms that Dear ImGui has Android and OpenGL ES 2/3 backends, but stresses that this does not establish Bedrock injection compatibility. Most importantly, the graphics API/context actually used by Bedrock 26.71 on the OnePlus CPH2467 is **not yet verified**. EGL context ownership, render-state restoration, lifecycle and touch routing remain unknown. See ai-team-hub/reviews/task-010-gemini-android-feasibility.md.

### Updated coordinator position

- Flarial-authored ClickGUI, Windows hooks and native platform code: **REJECT FOR CODE REUSE** on the Android target. High-level feature behavior may be considered as product requirements only; do not build StarLight from Flarial source files.
- Flarial-vendored ImGui Windows copy: **REJECT THIS COPY**; no Android/GLES backend in the inspected vendored folder.
- Current upstream Dear ImGui MIT core + Android + GLES backend: **REUSE CANDIDATE ONLY**, pending Qwen provenance/license cross-check, Gemini's Bedrock render-context research, and Grok review.
- This task does not authorize code copying, dependency addition, native integration, injection work, Phase 1B or changes to C++ Core R4.
- Legal conclusions about what would constitute a derivative/combined work require qualified review; repository license labels alone do not resolve every per-file question.
