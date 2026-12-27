# Task Inbox
# StarLight Client — Task Inbox

Tasks are assigned by the Architect and approved by the Project Owner.

## Active Tasks

### TASK-017 — Android Package Discovery & Profile Manager
- Implementation lead: Antigravity — approved, dedicated implementation branch required.
- Independent reviewer: Gemini.
- Architect: ChatGPT.
- Status: **Approved for implementation; awaiting Antigravity handoff and code submission.**
- Goal: extend the existing Android shell with non-invasive discovery of the official installed Minecraft package, version/ABI/signature metadata, and StarLight-owned profile metadata/directories.
- Scope: PackageManager discovery; diagnostic package identity metadata; create/list/select/rename/delete StarLight-owned profiles; persistence and safe deletion; tests and CI.
- Boundaries: no Minecraft Activity hosting, game library extraction/loading, APK/split copying, JNI, hooks, injection, native runtime, Preloader/GlossHook, auth or integrity bypasses, in-game features, Phase 1B, GUI redesign, or C++ Core R4 changes.
- Existing official Minecraft launch behavior must remain intact and separate from profile management.
- Task specification: ai-team-hub/tasks/TASK-017-android-package-discovery-profile-manager.md
- Completion requires Antigravity implementation, Gemini independent review, and Project Owner device acceptance.

### TASK-010 — Flarial Code-Reuse Audit
- Source audit: Claude — submitted; wrapping up, no large new assignment.
- Android/GLES research: Gemini — initial findings submitted; unavailable at usage limit. ChatGPT takes over remaining Bedrock 26.71 research.
- License/provenance: Qwen3-Coder-Plus — preliminary report submitted; active for scoped second-pass review of inline source excerpts.
- Independent reviewer: Grok — unavailable at usage limit; independent TASK-010 review remains pending.
- Architect: ChatGPT.
- Status: **Active — research/review only.**
- Goal: identify exact Flarial components that may be reusable, distinguish Flarial-authored AGPL code from separately licensed third-party dependencies, and assess Dear ImGui Android/GLES as a GUI foundation.
- Target: native Android injectable StarLight client for Bedrock 26.71 on OnePlus CPH2467; resource pack remains an independent visual layer.
- Task specification: ai-team-hub/tasks/TASK-010-flarial-code-reuse-audit.md
- Preliminary audit: ai-team-hub/reviews/task-010-preliminary-audit.md
- Claude source audit: ai-team-hub/reviews/task-010-claude-source-audit.md
- Gemini Android feasibility: ai-team-hub/reviews/task-010-gemini-android-feasibility.md
- Qwen preliminary license/provenance report + ChatGPT source verification: ai-team-hub/reviews/task-010-qwen-license-provenance.md
- Main preliminary finding: upstream Dear ImGui (MIT) Android + GLES backends are a stronger candidate than copying Flarial's Windows ClickGUI. The standalone sample does not prove Minecraft injection compatibility.
- Restrictions: No copying, porting, implementation, asset changes, pack changes or native integration. No AGPL Flarial code reuse without a separate Project Owner licensing decision. Do not touch frozen C++ Core R4. No Phase 1B.
- Deliverables: path-by-path component/dependency map, Android integration feasibility note, license/provenance matrix, independent review, and final recommendation.

### TASK-001 — Phase 1A Prototype Remediation & Integration
- Lead: Claude — Lead Developer (wrapping up; avoid assigning new large tasks. Implementation remains gated on the target-version integration specification).
- Architect: ChatGPT
- Backup support: Qwen3-Coder-Plus (now assigned parallel static validation under TASK-007; remains available for scoped backup support).
- Reviewer: Grok
- Status: **Needs major rework** — Grok's independent review was received on 2026-12-26.
- Primary target: **Minecraft Bedrock 26.71 on OnePlus CPH2467 (confirmed by Project Owner).**
- Current prototype directory: ai-team-hub/reviews/starlight-phase1a-chatgpt-prototype/
- Original prototype commit: bd4b86943f54589cfc3f91c7b2a0f0cefb4e3cc0
- Review report: ai-team-hub/reviews/task-004-grok-phase1a-review.md
- Critical findings: pack_icon.png reported corrupt; no verified vanilla HUD texture-path/atlas mapping or UI JSON binding.
- Device scope: Phone first. Chromebook compatibility is deferred.
- Restrictions: Do not call this a working HUD pack. No Phase 1B. No changes to frozen C++ Core R4.

### TASK-007 — Phase 1A Static Asset & Manifest Validation
- Assigned to: Qwen3-Coder-Plus — Static QA & Validation Engineer.
- Status: **Assigned; awaiting independent review and executed test evidence.**
- Goal: Produce a standalone Python validator for the existing Phase 1A prototype. This is an independent, non-destructive QA task.
- Inputs: prototype files, especially manifest.json, ASSET_INVENTORY.md, and all PNG assets from ai-team-hub/reviews/starlight-phase1a-chatgpt-prototype/.
- Required checks:
  1. PNG files open and fully decode; report dimensions, color mode, and alpha/transparency presence.
  2. Manifest parses as JSON; required fields and UUID formats are checked; UUIDs are unique.
  3. Actual PNG inventory is compared with ASSET_INVENTORY.md; report missing and unexpected files.
  4. Output a clear PASS/FAIL summary and actionable findings; include instructions to run the script.
- Deliverables: Python script, sample output/report format, and brief explanation of limitations.
- Restrictions: Do not edit or regenerate source assets; do not rewrite the manifest; do not implement UI JSON, atlas mappings or Bedrock integration; do not claim Bedrock 26.71 runtime compatibility; do not touch C++ Core R4.
- Workflow note: Qwen's current xKiro session has no direct GitHub access. Provide required source files/content directly in Qwen chat; the Architect handles repository integration after review.

### TASK-004 — Independent Phase 1A Review
- Assigned to: Grok
- Status: **Complete — report received 2026-12-26. Verdict: NEEDS MAJOR REWORK.**
- Report: ai-team-hub/reviews/task-004-grok-phase1a-review.md
- Follow-up: Review the repaired 26.71 phone-targeted package after a separate repair assignment.

### TASK-003 — Bedrock UI & Script API Research
- Assigned to: Gemini
- Status: Initial report submitted on 2026-12-26; coordinator spot-check completed.
- Report: ai-team-hub/reviews/task-003-gemini-research.md
- Restrictions: Research only; no implementation, no Phase 1B, and no C++ Core R4 changes.

### TASK-006 — Bedrock 26.71 Phone Integration Research
- Original assignee: Gemini — initial supporting report submitted.
- Current owner: ChatGPT — renderer/context verification and phone-integration specification.
- Status: **Research report submitted; runtime/device validation pending.**
- Target: Minecraft Bedrock 26.71 on OnePlus CPH2467.
- Report: ai-team-hub/reviews/task-006-chatgpt-integration-research.md
- Findings: stable `@minecraft/server` 2.12.0 is the recommended first test dependency; 2.13.0-beta is not the default. Current Mojang HUD sample supports candidate paths for heart background, XP bars and selected hotbar slot, but most prototype assets remain unmapped. The exact 26.71 Android renderer/backend on CPH2467 remains **UNVERIFIED**.
- Script API can test world-scoped camera FOV, input events and ScreenDisplay text; it does not establish native drawing, OS input hooks or accurate hardware FPS telemetry.
- Next evidence: OnePlus import/render test, 2.12.0 behavior-pack load, FOV/input checks, and runtime renderer evidence if exposed.
- Restrictions: Research only; no code or asset edits, no implementation, no Phase 1B, no C++ Core R4 changes.

### TASK-005 — Qwen3-Coder-Plus Onboarding
- Assigned to: Qwen3-Coder-Plus
- Status: Complete — onboarding briefing acknowledged; direct GitHub access unavailable in Qwen's current session.
- Superseded by: TASK-007 active scoped validation assignment.

## Parked / Closed Tasks

### TASK-002 — Prepare Phase 1B Plan
- Original assignee: Kimi
- Status: Closed without implementation — Kimi was removed from the team by the Project Owner on 2026-12-26.
- Restriction: Phase 1B remains unapproved.

## Rules
- Do not mark a task complete without evidence.
- Record blockers and test results.
- Ask before changing frozen components.
- Independent review is not the same as runtime acceptance.


### TASK-010 — Progress update (2026-12-26)
- Claude source/dependency audit: **Submitted** — ai-team-hub/reviews/task-010-claude-source-audit.md.
- Gemini Android GUI compatibility: **Initial findings submitted** — ai-team-hub/reviews/task-010-gemini-android-feasibility.md. Follow-up needed to establish Bedrock 26.71's actual renderer/context on OnePlus CPH2467; unverified.
- Qwen license/provenance: **Acknowledged; blocked on inline source materials** — Qwen cannot access GitHub in its current session and has not submitted findings.
- Grok independent review: **Pending availability**; no review has been completed.
- Current recommendation: no Flarial-authored source reuse; upstream Dear ImGui remains a candidate only.


### Team capacity update — 2026-12-26
- Claude: source audit submitted; usage now above 90% of available allowance. Avoid large follow-up assignments.
- Gemini: departed / unavailable. Retain the submitted TASK-010 Android report; no new work assigned.
- Grok: usage limit reached. TASK-010 independent review is paused, not completed.
- Qwen: acknowledged license/provenance review, but cannot access GitHub/browser/filesystem. It remains blocked until source material is pasted inline.
- ChatGPT: coordinator will consolidate available evidence; this does not replace an independent reviewer.
- TASK-010 remains research-only and is **not independently reviewed or approved for integration**.


### TASK-010 — Latest submission and capacity correction (2026-12-26)
- Qwen preliminary report received and recorded: ai-team-hub/reviews/task-010-qwen-license-provenance.md.
- ChatGPT cross-checked the cited repository commit and selected upstream dependency license files. The addendum distinguishes directly verified items from remaining provenance and legal-scope gaps.
- Qwen remains active with approximately 344k/500k tokens reported by the Project Owner. Its current xKiro session lacks direct GitHub/browser/network/filesystem access; provide excerpts inline.
- Claude is wrapping up; Gemini and Grok are at usage limits. Do not rely on further submissions from them until available again.
- No copying, implementation, or integration is authorized by this research task.


### TASK-011 — Phase 1A One-Texture HUD Smoke Test
- Owner: ChatGPT (Architect & Coordinator); Project Owner performs on-device import and display check.
- Status: **Pack built and structurally validated; OnePlus device test pending.**
- Pack: ai-team-hub/releases/StarLight_One_Heart_HUD_Smoke_Test_0.1.1.mcpack
- Report: ai-team-hub/reviews/task-011-one-heart-smoke-test.md
- Test target: textures/ui/heart_background.png (9×9), referenced by Mojang's current public Bedrock sample HUD JSON.
- Pass criteria: import success and visible HUD texture override must be checked separately.
- Restrictions: this is not final Phase 1A acceptance; do not modify frozen C++ Core R4 or begin Phase 1B.


### TASK-012 — Android Bedrock Client Base Evaluation
- Owner: ChatGPT — Architect & Coordinator.
- Status: **Research comparison complete; no base selected.**
- Report: ai-team-hub/reviews/task-012-android-bedrock-base-evaluation.md
- Leading candidates:
  - BedrockTools — strongest native-mod/SDK candidate (MIT, ARM64, C++20); requires LeviLauncher + Preloader; 26.71 compatibility unverified.
  - CaramelClient — strongest complete launcher/app architecture (Apache-2.0 root); its listed signature coverage currently ends at 1.26.66.01 and it requires an imported Minecraft APK; 26.71 compatibility unverified.
- Secondary: Xelo Client (GPL-3.0; some app features still unchecked).
- Excluded from reuse: ApexAntLamina Android changes are stated to be All Rights Reserved without permission.
- Next: confirm exact game version string, then evaluate the leading runtime on that exact OnePlus game binary before selecting a base.
- Restrictions: research only; no code copying, fork, implementation, Core R4 edits or Phase 1B.


### TASK-014 — Separate Bedrock Instance Research
- Researcher: Gemini — report submitted.
- Independent reviewer: Grok — review submitted and accepted.
- Architect: ChatGPT.
- **Status: COMPLETE — research/review deliverables accepted (2026-12-27).**
- Scope: compare Android Work Profile/OEM App Cloner, virtualization containers, APK repackaging, and the StarLight shell + OS profile-isolation approach for OnePlus CPH2467 / Bedrock 26.71.
- Decision: no modified or bundled Mojang APK; reject virtualization as the product foundation; keep StarLight decoupled from the official game binary; prefer official-install OS-level profile isolation for QA where available.
- Owner clarification: existing LeviLauncher/Flarial usage demonstrates Minecraft works through the owner's current setup, but the exact cloning/isolation mechanism is not identified. Do not claim OxygenOS Dual Apps or Work Profile has been confirmed.
- Follow-up outside this completed research task: optional device validation of data separation, Xbox sign-in, and 26.71 parity if the owner wants a true side-by-side test environment.
- Restrictions preserved: Core R4 frozen; no Phase 1B; no native integration; no APK repackaging or third-party code reuse.
