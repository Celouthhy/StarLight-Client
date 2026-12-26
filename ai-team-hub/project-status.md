# Project Status
# StarLight Client — Project Status

## Current Strategy
Hybrid Minecraft Bedrock client:
- Resource Pack
- Behavior Pack + official Script API
- Native Android integration (future research only)

## Current Milestone
Phase 1A — Original visual assets.

**Status: Needs major rework.** ChatGPT's 15-file visual prototype is committed to GitHub. Grok completed its independent review on 2026-12-26 with verdict **NEEDS MAJOR REWORK** as a working Bedrock HUD pack. The assets remain useful as a visual concept kit, but are not an accepted or shippable HUD implementation.

Critical review findings:
- `pack_icon.png` reportedly fails PNG IDAT decompression and must be verified/replaced.
- Current custom filenames under `textures/ui/` are not demonstrated vanilla HUD override paths.
- No verified atlas/UV mapping or UI JSON binding exists.
- No Bedrock import, in-game display, or Chromebook/OnePlus device validation has been performed.

Full report: `ai-team-hub/reviews/task-004-grok-phase1a-review.md`.

Gemini submitted TASK-003 research. The report and coordinator spot-check identify supported JSON UI registration, Player camera/input/on-screen-display surfaces, button-input events and DDUI form capabilities. Exact game/API version pairing, prototype texture/atlas mapping and device QA remain open. See `ai-team-hub/reviews/task-003-gemini-research.md`.

## Frozen Core
C++ Core Revision 4:
- Frozen.
- No modifications without project owner approval.

## Team

### Active
- ChatGPT: Architect & Coordinator
- Grok: Independent Code Reviewer (TASK-004 review submitted; available for follow-up review)
- Gemini: Researcher & QA (TASK-003 report submitted; exact-version and device QA pending)
- Qwen3-Coder-Plus: Backup Developer (on standby; no remediation task assigned yet)

### Expected Back Shortly — Not Yet Active
- Claude: Lead Developer

### Removed
- Kimi: Removed from the team by the Project Owner on 2026-12-26. Historical records retained.

## Next Tasks
1. Verify the reported corruption in the exact committed `pack_icon.png`; regenerate and validate if confirmed.
2. Set the exact target Minecraft Bedrock version for Chromebook and OnePlus.
3. Produce a target-version-specific HUD integration map for every asset (vanilla paths/atlases or supported UI JSON).
4. Assign Qwen a narrowly scoped repair task only after the mapping and requirements are reviewed.
5. Have Grok review the repaired package.
6. Import and test the pack on Chromebook and OnePlus; record version, pack order, screenshots and content-log output.
7. Decide whether Phase 1B can begin only after review and project-owner approval.

## Approval Gates
- Phase 1B is not authorized yet.
- No native integration until licensing and technical requirements are verified.
- C++ Core R4 remains frozen unless the project owner approves a change.

## Important
The current Phase 1A source prototype has not passed independent acceptance. Grok's completed review is a design/technical review, not an in-game validation. Do not describe the current folder as a working or shippable HUD resource pack.
