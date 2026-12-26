# Project Status
# StarLight Client — Project Status

## Current Strategy
Hybrid Minecraft Bedrock client:
- Resource Pack
- Behavior Pack + official Script API
- Native Android integration (future research only)

## Current Milestone
Phase 1A — Original visual assets.

Status: ChatGPT's 15-file source prototype is committed to GitHub. Grok's independent asset review is requested and still pending. No Bedrock import, UI wiring, in-game display, runtime, or device validation has been performed.

Gemini has acknowledged and submitted TASK-003 research. Microsoft Learn spot-check confirms the documented JSON UI entry point, Player camera/input/on-screen-display surfaces, button-input events, and DDUI form capabilities. Exact game/API version pairing, prototype texture/atlas mapping, and device QA remain open. See `ai-team-hub/reviews/task-003-gemini-research.md`.

## Frozen Core
C++ Core Revision 4:
- Frozen.
- No modifications without project owner approval.

## Team

### Active
- ChatGPT: Architect & Coordinator
- Grok: Independent Code Reviewer
- Gemini: Researcher & QA (TASK-003 report submitted; device QA pending)
- Qwen3-Coder-Plus: Backup Developer (onboarding acknowledged; awaiting task assignment)

### Expected Back Shortly — Not Yet Active
- Claude: Lead Developer

### Removed
- Kimi: Removed from the team by the Project Owner on 2026-12-26. Historical records retained.

## Next Tasks
1. Grok independently reviews the Phase 1A source package in GitHub.
2. Resolve any BLOCKER / MAJOR findings Grok reports.
3. Confirm exact Minecraft versions on Chromebook and OnePlus, then pin the matching stable Script API dependency.
4. Verify Phase 1A texture paths, atlases, dimensions, and UVs against the target Bedrock build.
5. Test an approved pack on Chromebook and OnePlus.
6. Decide whether Phase 1B can begin only after review and owner approval.
7. Assign Qwen3-Coder-Plus a suitable task; provide files or diffs inline while its current session lacks direct repository access.

## Approval Gates
- Phase 1B is not authorized yet.
- No native integration until licensing and technical requirements are verified.
- C++ Core R4 remains frozen unless the project owner approves a change.

## Important
No Phase 1A package has completed independent review. Research submission and documentation checks are not the same as Bedrock import, integration, or device validation.
