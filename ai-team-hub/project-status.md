# Project Status
# StarLight Client — Project Status

## Primary Target Device
- **Device:** OnePlus CPH2467
- **Minecraft Bedrock version:** **26.71** — confirmed by Project Owner.
- **Development focus:** Android phone first.
- **Chromebook:** Deferred; not part of the current Phase 1A acceptance target.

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
- No Bedrock import, in-game display, or OnePlus device validation has been performed.

Full report: `ai-team-hub/reviews/task-004-grok-phase1a-review.md`.

Gemini submitted initial TASK-003 research. A phone-only, exact-version follow-up (TASK-006) is now defined for Bedrock 26.71: verify HUD texture paths/atlases and stable Script API module pairing, then provide a OnePlus integration/test specification. Research only; no code changes.

## Frozen Core
C++ Core Revision 4:
- Frozen.
- No modifications without project owner approval.

## Team

### Active
- ChatGPT: Architect & Coordinator
- Grok: Independent Code Reviewer (TASK-004 review submitted; follow-up review after remediation)
- Gemini: Researcher & QA (TASK-003 report submitted; TASK-006 phone/version research ready)
- Qwen3-Coder-Plus: Backup Developer (on standby; implementation task waits for integration specification)

### Expected Back Shortly — Not Yet Active
- Claude: Lead Developer

### Removed
- Kimi: Removed from the team by the Project Owner on 2026-12-26. Historical records retained.

## Next Tasks
1. Gemini provides exact Bedrock 26.71 HUD texture/atlas and Script API compatibility research for the OnePlus.
2. Verify and replace the reported corrupt `pack_icon.png`.
3. Produce a concrete 26.71 mapping for each Phase 1A asset.
4. Assign Qwen narrowly scoped fixes after requirements are reviewed.
5. Have Grok review the repaired phone-targeted package.
6. Import and test on OnePlus CPH2467 running Bedrock 26.71; record pack activation, screenshots and content-log output.
7. Decide whether Phase 1B can begin only after review and project-owner approval.

## Approval Gates
- Phase 1B is not authorized yet.
- No native integration until licensing and technical requirements are verified.
- C++ Core R4 remains frozen unless the project owner approves a change.

## Important
The current Phase 1A source prototype has not passed independent acceptance. Grok's completed review is a design/technical review, not an in-game validation. Do not describe the current folder as a working or shippable HUD resource pack.
