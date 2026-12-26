# Project Status
# StarLight Client — Project Status

## Primary Target Device
- **Device:** OnePlus CPH2467
- **Minecraft Bedrock version:** **26.71** — confirmed by Project Owner.
- **Development focus:** Android phone first.
- **Chromebook:** Deferred.

## Current Strategy
Hybrid Minecraft Bedrock client:
- Resource Pack
- Behavior Pack + official Script API
- Native Android integration (future research only)

## Current Milestone
Phase 1A — Original visual assets.

**Status: Needs major rework.** ChatGPT's 15-file visual prototype is committed to GitHub. Grok completed its independent review on 2026-12-26 with verdict **NEEDS MAJOR REWORK** as a working Bedrock HUD pack. The assets remain useful as a visual concept kit, but are not an accepted or shippable HUD implementation.

Critical findings:
- `pack_icon.png` reportedly fails PNG IDAT decompression and must be verified/replaced.
- Current custom filenames under `textures/ui/` are not demonstrated vanilla HUD override paths.
- No verified atlas/UV mapping or UI JSON binding exists.
- No Bedrock import, in-game display, or OnePlus device validation has been performed.

Full report: `ai-team-hub/reviews/task-004-grok-phase1a-review.md`.

Gemini's initial research is recorded. TASK-006 is the exact-version follow-up for Bedrock 26.71 and OnePlus: verify HUD texture paths/atlases, stable Script API pairing, asset mapping and a phone-only test plan.

## Frozen Core
C++ Core Revision 4:
- Frozen.
- No modifications without project owner approval.

## Team

### Active
- ChatGPT: Architect & Coordinator
- Claude: Lead Developer (back online; leads approved implementation)
- Grok: Independent Code Reviewer (TASK-004 review submitted; follow-up review after remediation)
- Gemini: Researcher & QA (TASK-003 report submitted; TASK-006 research pending)
- Qwen3-Coder-Plus: Backup Developer (on standby)

### Removed
- Kimi: Removed from the team by the Project Owner on 2026-12-26. Historical records retained.

## Next Tasks
1. Gemini completes the 26.71 phone integration specification.
2. Claude reviews the specification and prepares a scoped Phase 1A remediation plan.
3. Verify and replace the reported corrupt `pack_icon.png`.
4. Map each asset to verified 26.71 HUD paths/atlases or supported UI JSON.
5. Qwen remains backup unless Claude requests a narrowly scoped task.
6. Grok reviews the repaired package.
7. Import and test on OnePlus CPH2467 running Bedrock 26.71.
8. Phase 1B requires separate project-owner approval.

## Approval Gates
- Phase 1B is not authorized.
- No native integration until licensing and technical requirements are verified.
- C++ Core R4 remains frozen unless the project owner approves a change.

## Important
The current Phase 1A prototype has not passed independent acceptance. Grok's review is not in-game validation. Do not describe the current folder as a working or shippable HUD resource pack.
