# Task Inbox
# StarLight Client — Task Inbox

Tasks are assigned by the Architect and approved by the Project Owner.

## Active Tasks

### TASK-001 — Phase 1A Prototype Remediation & Integration
- Assigned to: ChatGPT — Architect & Coordinator
- Support: Qwen3-Coder-Plus — Backup Developer, on standby; assign specific fixes only after the 26.71 integration specification is reviewed.
- Reviewer: Grok
- Status: **Needs major rework** — Grok's independent review was received on 2026-12-26.
- Primary target: **Minecraft Bedrock 26.71 on OnePlus CPH2467 (confirmed by Project Owner).**
- Current prototype directory: `ai-team-hub/reviews/starlight-phase1a-chatgpt-prototype/`
- Original prototype commit: `bd4b86943f54589cfc3f91c7b2a0f0cefb4e3cc0`
- Review report: `ai-team-hub/reviews/task-004-grok-phase1a-review.md`
- Critical findings: `pack_icon.png` reported corrupt; no verified vanilla HUD texture-path/atlas mapping or UI JSON binding.
- Restrictions: Do not call this a working HUD pack. No Phase 1B. No changes to frozen C++ Core R4.
- Device scope: Phone first. Chromebook compatibility is deferred.

### TASK-004 — Independent Phase 1A Review
- Assigned to: Grok
- Status: **Complete — report received 2026-12-26. Verdict: NEEDS MAJOR REWORK.**
- Report: `ai-team-hub/reviews/task-004-grok-phase1a-review.md`
- Follow-up: Review the repaired 26.71 phone-targeted package after a separate request.

### TASK-003 — Bedrock UI & Script API Research
- Assigned to: Gemini
- Status: Initial report submitted on 2026-12-26; coordinator spot-check completed.
- Report: `ai-team-hub/reviews/task-003-gemini-research.md`
- Restrictions: Research only; no implementation, no Phase 1B, and no C++ Core R4 changes.

### TASK-006 — Bedrock 26.71 Phone Integration Research
- Assigned to: Gemini — Researcher & QA
- Status: **Ready for direct-chat follow-up.** Gemini does not need GitHub access; return findings in chat for coordinator transfer.
- Target: Minecraft Bedrock **26.71** on OnePlus CPH2467 only.
- Scope:
  1. Verify exact Bedrock 26.71 HUD texture paths, atlases, file names, sprite dimensions and UV expectations using reliable sources.
  2. Identify which current prototype assets can map to those paths and what must be split, resized, or regenerated.
  3. Verify the stable `@minecraft/server` module version that pairs with Bedrock 26.71 and confirm documented camera/input/display APIs relevant to later work.
  4. Separate official documentation from community findings and unverified assumptions; provide exact source links.
  5. Provide a phone-only test checklist for OnePlus CPH2467.
- Deliverable: A precise 26.71 integration specification and compatibility table.
- Restrictions: Research only. No code or asset edits, no implementation, no Phase 1B, no C++ Core R4 changes.

### TASK-005 — Qwen3-Coder-Plus Onboarding
- Assigned to: Qwen3-Coder-Plus
- Status: Complete — onboarding briefing acknowledged; direct GitHub access unavailable in Qwen's current session.
- Current availability: Backup Developer on standby; no remediation task assigned yet.
- Next step: Provide relevant files/diffs and a narrowly scoped implementation task after TASK-006 findings are reviewed.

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
