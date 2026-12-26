# Task Inbox
# StarLight Client — Task Inbox

Tasks are assigned by the Architect and approved by the Project Owner.

## Active Tasks

### TASK-001 — Validate Phase 1A Prototype
- Assigned to: ChatGPT
- Reviewer: Grok
- Status: Local validation complete; independent review requested.
- Package: `starlight-phase1a-chatgpt-prototype-reviewed.zip`
- SHA-256: `da7cb6a7a8146a147209d4791b871ae513ae19af9e5608ad6694f7f0cc10a87e`
- Checks: ZIP integrity passed; 16 archive entries; 12 PNG files decoded successfully; manifest JSON parsed; resource module and distinct stable UUIDs confirmed. The minimum engine version is provisional and requires exact target-version review.
- Limitation: No Bedrock import, UI wiring, in-game display, or device test has been performed.

### TASK-004 — Independent Phase 1A Review
- Assigned to: Grok
- Status: Ready for review once the Project Owner supplies the final ZIP to Grok's session.
- Review: Visual quality, originality, dimensions, alpha/transparency, sprite-sheet cell boundaries, manifest correctness, generator reproducibility, missing assets, and any technical blockers.
- Required report: Findings grouped into BLOCKER / MAJOR / MINOR / ACCEPTED, with file paths and evidence.
- Restriction: Do not begin Phase 1B or alter the frozen C++ Core R4.

### TASK-003 — Technical Research
- Assigned to: Gemini
- Status: On hold — Gemini is expected back shortly, per project owner; not active until available.
- Goal: Research supported Bedrock UI and Script API capabilities.

### TASK-005 — Qwen3-Coder-Plus Onboarding
- Assigned to: Qwen3-Coder-Plus
- Status: Complete — onboarding briefing acknowledged; direct GitHub access unavailable in Qwen's current session.
- Next step: Provide relevant files, diffs, or specifications inline when assigning Qwen a task.

## Parked / Closed Tasks

### TASK-002 — Prepare Phase 1B Plan
- Original assignee: Kimi
- Status: Closed without implementation — Kimi was removed from the team by the Project Owner on 2026-12-26.
- Restriction: Phase 1B remains unapproved. Reassignment requires a separate task assignment and owner approval.

## Rules
- Do not mark a task complete without evidence.
- Record blockers and test results.
- Ask before changing frozen components.
