# Task Inbox
# StarLight Client — Task Inbox

Tasks are assigned by the Architect and approved by the Project Owner.

## Active Tasks

### TASK-001 — Phase 1A Prototype Remediation & Integration
- Assigned to: ChatGPT — Architect & Coordinator
- Support: Qwen3-Coder-Plus — Backup Developer, on standby; assign specific fixes only after reviewing the source files and scope.
- Reviewer: Grok
- Status: **Needs major rework** — Grok's independent review was received on 2026-12-26.
- Current prototype directory: `ai-team-hub/reviews/starlight-phase1a-chatgpt-prototype/`
- Original prototype commit: `bd4b86943f54589cfc3f91c7b2a0f0cefb4e3cc0`
- Review report: `ai-team-hub/reviews/task-004-grok-phase1a-review.md`
- Critical findings: `pack_icon.png` reported corrupt; no verified vanilla HUD texture-path/atlas mapping or UI JSON binding.
- Restrictions: Do not call this a working HUD pack. No Phase 1B. No changes to frozen C++ Core R4.

### TASK-004 — Independent Phase 1A Review
- Assigned to: Grok
- Status: **Complete — report received 2026-12-26. Verdict: NEEDS MAJOR REWORK.**
- Report: `ai-team-hub/reviews/task-004-grok-phase1a-review.md`
- Scope reviewed: Visual quality, dimensions, transparency, sprite-sheet cell boundaries, manifest, generator, missing assets and Bedrock integration readiness.
- Follow-up: Any remediation must be separately assigned; review completion does not equal project acceptance.

### TASK-003 — Bedrock UI & Script API Research
- Assigned to: Gemini
- Status: Report submitted on 2026-12-26; coordinator spot-check completed; exact-version mapping and device QA remain open.
- Report: `ai-team-hub/reviews/task-003-gemini-research.md`
- Scope: JSON UI entry points, resource-pack texture feasibility, Player camera/input/display APIs, DDUI, compatibility caveats, and Chromebook/OnePlus QA plan.
- Remaining work: Verify actual Phase 1A texture paths/atlases against the exact target game version and run proposed device tests.
- Restrictions: Research only; no implementation, no Phase 1B, and no C++ Core R4 changes.

### TASK-005 — Qwen3-Coder-Plus Onboarding
- Assigned to: Qwen3-Coder-Plus
- Status: Complete — onboarding briefing acknowledged; direct GitHub access unavailable in Qwen's current session.
- Current availability: Backup Developer on standby; no Phase 1A changes assigned yet.
- Next step: Provide relevant files/diffs and a narrowly scoped repair task directly when needed.

## Parked / Closed Tasks

### TASK-002 — Prepare Phase 1B Plan
- Original assignee: Kimi
- Status: Closed without implementation — Kimi was removed from the team by the Project Owner on 2026-12-26.
- Restriction: Phase 1B remains unapproved. Reassignment requires a separate task assignment and owner approval.

## Rules
- Do not mark a task complete without evidence.
- Record blockers and test results.
- Ask before changing frozen components.
- Independent review is not the same as runtime acceptance.
