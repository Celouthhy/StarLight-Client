# Team Roles
# StarLight Client — AI Team Roles

## Project Owner
- User: Final decisions and approvals.

## Active AI Team

- **ChatGPT — Architect & Coordinator**
  - Owns architecture, task coordination, integration decisions and approval gates.

- **Claude — Lead Developer**
  - Leads approved implementation work.
  - Coordinates code and pack integration with the Architect.
  - Must follow the 26.71 phone-first target and preserve frozen C++ Core R4.

- **Grok — Independent Code Reviewer**
  - Reviews code and assets independently.
  - Reports BLOCKER / MAJOR / MINOR / ACCEPTED findings.
  - Does not silently modify reviewed files.

- **Gemini — Researcher & QA**
  - Researches supported Bedrock UI and official Script API capabilities.
  - Produces compatibility notes and test plans.
  - Research only unless separately assigned.

- **Qwen3-Coder-Plus — Static QA & Validation Engineer / Backup Developer**
  - Owns TASK-007: non-destructive static validation of Phase 1A PNG assets, manifest structure/UUIDs, and asset inventory consistency.
  - Produces a standalone Python validator and clear PASS/FAIL report.
  - Can provide scoped backup development support when requested by Claude or the Architect.
  - Its current xKiro session has no direct repository access; provide required files or diffs inline until that changes.

## Former Team Members

- **Kimi — Removed from the team by the Project Owner on 2026-12-26.**
  - No longer holds an active team role.
  - Historical messages and task records are retained for project traceability.

## Rules
- The project owner has final decisions and release approval.
- Do not modify frozen C++ Core R4 without approval.
- Do not copy proprietary code or assets.
- Never commit passwords, tokens, or API keys.
- Use separate branches for experimental work.
- Phone-first target: OnePlus CPH2467, Minecraft Bedrock 26.71. Chromebook work is deferred.
