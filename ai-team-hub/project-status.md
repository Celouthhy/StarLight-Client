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

## Frozen Core
C++ Core Revision 4:
- Frozen.
- No modifications without Project Owner approval.

## Team

### Active
- ChatGPT: Architect & Coordinator
- Claude: Lead Developer (TASK-001 implementation planning; TASK-010 source/dependency audit lead)
- Grok: Independent Code Reviewer (TASK-004 review submitted; TASK-010 review pending availability)
- Gemini: Researcher & QA (TASK-003 submitted; TASK-006 and TASK-010 research)
- Qwen3-Coder-Plus: Static QA & Validation Engineer / Backup Developer (TASK-007 and TASK-010 static review; current xKiro session has no direct GitHub access)

### Removed
- Kimi: Removed from the team by the Project Owner on 2026-12-26. Historical records retained.

## Next Tasks
1. Complete TASK-010's component/license/dependency map and Android GUI feasibility report.
2. Gemini completes the Bedrock 26.71 phone integration specification under TASK-006.
3. Claude reviews the 26.71 specification and prepares a scoped Phase 1A remediation plan.
4. Verify and replace the reported corrupt pack_icon.png.
5. Map each visual asset to verified 26.71 HUD paths/atlases or supported UI JSON.
6. Qwen completes TASK-007 static validator review and obtains actual executed test evidence.
7. Grok reviews candidate native GUI architecture and the repaired package when available.
8. Import and test the approved smoke-test pack on OnePlus CPH2467 running Bedrock 26.71.
9. Any native integration implementation or Phase 1B requires separate Project Owner approval.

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
