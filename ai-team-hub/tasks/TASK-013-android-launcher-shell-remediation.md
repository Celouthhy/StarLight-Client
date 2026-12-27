# TASK-013 — Android Launcher Shell Review & Remediation

- Owner: ChatGPT — Architect & Coordinator.
- Reviewer: Claude — read-only scaffold review submitted 2026-12-27.
- Status: **Remediation committed; CI verification pending.**
- Branch: `starlight-android-shell`.
- Baseline scaffold commit: `fe8a07915f44fcfa577060f74b428221d4f7d5e2`.

## Scope
Fix the Android preview-shell build failure and apply Claude's recommendations without modifying frozen Core R4 or beginning Phase 1B.

## Required changes
1. Escape the literal ampersand in the layout XML as `&amp;`.
2. Change package status wording to "Minecraft package found"; do not claim Play Store provenance or authenticity without verifying installer/signature.
3. Refresh package detection in `onResume()`.
4. Apply Android 15 edge-to-edge system-bar and display-cutout insets.
5. Add and use a checked-in Gradle Wrapper pinned to Gradle 8.9.
6. Keep a stable debug signing identity for repeated preview CI installs; signing key is debug-only and must never be used for production/release.

## Boundaries
- This is still a shell that detects and launches the installed package.
- No separate game instance, game-data redirection, runtime loading, shader loader, Force Vibrant Visuals, injection, or native modules are implemented.
- Do not copy MB Loader or proprietary code.
- Do not modify Core R4, start Phase 1B, or select an Android runtime base under this task.

## Acceptance
- GitHub Actions Android Preview succeeds.
- APK artifact is produced and can update an earlier preview install signed with the same preview key.
- Static review confirms lifecycle refresh, package wording, insets handling, XML validity, and wrapper pin/checksum.
- Device installation/launch remains a separate manual check by the Project Owner.
