# Team Roles
# StarLight Client — AI Team Roles

## Project Owner
- User: Final decisions and approvals.

## Active AI Team

- **ChatGPT — Architect & Coordinator**
  - Owns architecture, task coordination, integration decisions and approval gates.
  - Leads TASK-010 consolidation and final component recommendations.

- **Claude — Lead Developer**
  - Leads approved implementation work.
  - Leads source/dependency mapping under TASK-010.
  - Coordinates code and pack integration with the Architect.
  - Must follow the 26.71 phone-first target and preserve frozen C++ Core R4.
  - TASK-010 is research-only; no copying or implementation is authorized by that task.

- **Grok — Independent Code Reviewer**
  - Reviews code, assets, and research independently.
  - Reports BLOCKER / MAJOR / MINOR / ACCEPTED findings.
  - Does not silently modify reviewed files.
  - TASK-010 independent review is pending availability.

- **Gemini — Researcher & QA**
  - Researches supported Bedrock UI and official Script API capabilities.
  - Produces compatibility notes and test plans.
  - Leads Android GUI feasibility research for TASK-010.
  - Research only unless separately assigned.

- **Qwen3-Coder-Plus — Static QA & Validation Engineer / Backup Developer**
  - Owns TASK-007: non-destructive static validation of Phase 1A PNG assets, manifest structure/UUIDs, and asset inventory consistency.
  - Cross-checks licenses and source provenance under TASK-010.
  - Produces static QA reports and clear findings.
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
- Verify licenses per component/file, including third-party vendored code.
- Never commit passwords, tokens, or API keys.
- Use separate branches for experimental work.
- Phone-first target: OnePlus CPH2467, Minecraft Bedrock 26.71. Chromebook work is deferred.
