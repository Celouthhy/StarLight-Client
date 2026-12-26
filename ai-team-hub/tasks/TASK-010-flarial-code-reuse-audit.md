# TASK-010 — Flarial Code-Reuse Audit

- Status: ACTIVE — research and review only.
- Project Owner: User (final approval).
- Architect / Coordinator: ChatGPT.
- Lead technical audit: Claude.
- Android compatibility research: Gemini.
- License/provenance cross-check: Qwen3-Coder-Plus.
- Independent reviewer: Grok (pending availability).
- Target: StarLight native Android injectable client for Minecraft Bedrock 26.71 on OnePlus CPH2467, with a separately managed resource-pack visual layer.

## Goal

Identify exactly which public Flarial components, if any, can save StarLight development time. Evaluate components one by one. Do not assume that using only a small amount of code removes license obligations. Distinguish Flarial-authored code from separately licensed third-party libraries vendored inside its repository.

## Architect's preliminary findings (2026-12-26)

1. Flarial's public dll-oss repository is marked AGPL-3.0. Its README says the public model keeps key portions private and delays version-specific updates. The README lists Windows 10/11 (64-bit) and MSVC as supported/build targets.
2. Its CMakeLists uses MSVC-specific compiler/linker flags and links Windows/DirectX components including D3D11, D3D12, DXGI, WinRT/Windows libraries, alongside hooks and other dependencies. main.cpp directly includes Windows.h and Windows-oriented client/render/hook facilities.
3. Flarial's ClickGUI implementation is present at src/Client/Module/Modules/ClickGUI/ClickGUI.cpp and ClickGUI.hpp. It is a candidate for architectural study, not a drop-in Android component. Any direct reuse of Flarial-authored code requires a separate AGPL compatibility and distribution decision.
4. Flarial's public imgui repository is a fork of ocornut/imgui and is marked MIT. Comparing its master branch against current upstream master showed two fork-only commits, both limited to GitHub Actions CI/toolchain workflow files; the fork is 2,729 commits behind current upstream. It does not appear to contain a Flarial-specific GUI engine.
5. The fork contains backends/imgui_impl_android.cpp and backends/imgui_impl_opengl3.cpp. The Android platform backend handles Android input/window integration; the OpenGL3 renderer supports OpenGL ES 2.0/3.0. Its Android sample uses the NDK NativeActivity/native_app_glue approach and links Android, EGL, GLESv3 and log.
6. Flarial's dll-oss vendored lib/ImGui directory contains ImGui core plus DX11, DX12 and Win32 backends; the inspected directory does not contain the Android backend. Its current vendored integration is therefore Windows-specific.

## Initial decision matrix

| Candidate | Initial decision | Reason / next check |
|---|---|---|
| Dear ImGui core from upstream ocornut/imgui | REUSE CANDIDATE | MIT; use a current upstream revision rather than Flarial's stale fork. Preserve LICENSE.txt and notices; pin exact version/commit. |
| Dear ImGui Android platform backend | REUSE CANDIDATE | Android NDK backend exists. Gemini must assess whether its NativeActivity/window/input assumptions can be adapted to an in-process Bedrock client. |
| Dear ImGui OpenGL3/GLES renderer backend | REUSE CANDIDATE | GLES2/3 support exists. Need a separate technical proof that StarLight can safely integrate with Minecraft's existing render context and state. |
| Flarial ClickGUI application code | REFERENCE ONLY / HOLD | AGPL-3.0 repo, app-coupled, not shown Android-portable. Do not copy pending separate license and architecture approval. |
| Flarial Windows injector, hooks, Win32 input/window and DirectX renderer | REJECT for Android port | Platform/API mismatch with ARM64 Android and GLES. Study only high-level design if useful. |
| Flarial visual assets/icons | REFERENCE ONLY | Do not copy assets without individual provenance and license verification. |

Important: Dear ImGui is a GUI toolkit, not a Minecraft injector. Its standalone Android example does not prove it can render inside Bedrock. StarLight would still need its own permitted, version-specific process integration, render-context bridge, lifecycle handling, and touch/input routing. Do not start that implementation under TASK-010.

## Assignments

### Claude — lead source/dependency audit
- Inspect the public dll-oss code structure and ClickGUI/module/settings abstractions.
- Identify candidate files or concepts and their dependency chains; distinguish platform-neutral logic from Win32/DirectX/hook-bound code.
- Check per-file provenance for the vendored ImGui code and other third-party dependencies. Do not infer that every vendored file has the repository root license.
- Deliver a path-by-path component map with decision REUSE / ADAPT / REFERENCE ONLY / REJECT and a short rationale.
- No code copying, porting, refactoring or commits to implementation.

### Gemini — Android GUI feasibility
- Inspect the ImGui Android backend, OpenGL ES renderer and Android sample.
- Explain what the sample assumes about NativeActivity, ANativeWindow, EGL/GLES context ownership and input events.
- Assess what changes would be required to use the GUI inside the existing Bedrock process rather than as a standalone NativeActivity.
- Consider the OnePlus CPH2467 target and its available Android/GLES environment, but do not claim device tests.
- Deliver a feasibility note and a minimal future proof-of-concept test plan. Research only.

### Qwen3-Coder-Plus — license/provenance cross-check
- Review this task file and the preliminary audit report.
- Build a compact table of source repository, exact component/path, declared license, upstream origin, notices/attribution obligations, and unresolved provenance questions.
- Flag any overbroad license assumptions, missing third-party notices or misleading reuse recommendations.
- Current xKiro session lacks direct GitHub access; use the supplied report/source references and request inline excerpts if needed.
- No code or asset changes.

### Grok — independent review (when available)
- Independently challenge the technical and licensing conclusions.
- Check whether the ImGui fork comparison and Android-backend claims are represented accurately.
- Identify blockers, major risks and missing evidence.
- Do not edit the files under review. Review is pending until Grok is available.

## Deliverables and acceptance criteria

1. One consolidated report with exact repository, branch/commit, file paths, license, upstream provenance, platform dependencies and reuse recommendation for each candidate.
2. A clear answer on whether upstream Dear ImGui Android/GLES is a feasible GUI foundation for a future StarLight prototype, separate from whether it can be injected into Minecraft.
3. A list of license notices and source-offer obligations that would apply to any selected component.
4. Severity-tagged independent review from Grok when available.
5. A recommendation for the Project Owner. No component is approved for integration merely because it is listed as a candidate.

## Restrictions

- Research/review only. No code copying, porting, assets, pack, manifest, native library or implementation commits.
- Do not add AGPL-covered code to StarLight unless the Project Owner separately approves the licensing/distribution consequences after reviewing the obligations.
- Preserve all third-party license notices for any future approved dependency.
- Do not copy Flarial icons, art, branding or other assets.
- No changes to frozen C++ Core R4.
- No Phase 1B.
- Do not claim Android injection, Minecraft 26.71 compatibility or device runtime success based on a standalone GUI example.
- Report uncertainties and unverified facts explicitly.

## Primary sources

- https://github.com/flarialmc/dll-oss
- https://github.com/flarialmc/dll-oss/blob/main/README.md
- https://github.com/flarialmc/dll-oss/blob/main/CMakeLists.txt
- https://github.com/flarialmc/dll-oss/blob/main/main.cpp
- https://github.com/flarialmc/dll-oss/tree/main/src/Client/Module/Modules/ClickGUI
- https://github.com/flarialmc/dll-oss/tree/main/lib/ImGui
- https://github.com/flarialmc/imgui
- https://github.com/flarialmc/imgui/blob/master/LICENSE.txt
- https://github.com/flarialmc/imgui/blob/master/backends/imgui_impl_android.cpp
- https://github.com/flarialmc/imgui/blob/master/backends/imgui_impl_opengl3.cpp
- https://github.com/flarialmc/imgui/tree/master/examples/example_android_opengl3
- https://github.com/ocornut/imgui
- https://github.com/ocornut/imgui/blob/master/LICENSE.txt



## Progress update — 2026-12-26

- Claude: source/dependency audit submitted; report at ai-team-hub/reviews/task-010-claude-source-audit.md.
- Gemini: initial Android GUI compatibility findings submitted; report at ai-team-hub/reviews/task-010-gemini-android-feasibility.md. A follow-up is needed on Bedrock's actual rendering API/context on the OnePlus CPH2467; this remains unverified.
- Qwen: acknowledged the license/provenance task but cannot access GitHub URLs/files in its session. It has requested the task spec, preliminary findings and source excerpts inline. No completed verification report yet.
- Grok: independent review remains pending availability.
- Preliminary direction: reject Flarial-authored code as a reuse candidate for this Android target; retain current upstream Dear ImGui as a candidate only. No integration approved.
