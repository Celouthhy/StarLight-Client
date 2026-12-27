# TASK-014 — Separate Bedrock Instance Research

**Status: COMPLETE — research and independent review accepted**  
**Date:** 2026-12-27  
**Target:** OnePlus CPH2467 / Minecraft Bedrock 26.71  
**Mode:** Research-only

## Participants
- Gemini — Researcher & QA; submitted the approach comparison.
- Grok — Independent Reviewer; accepted the comparison and product boundaries.
- ChatGPT — Architect & Coordinator.

## Scope
Evaluate four possible ways to run an isolated Bedrock environment alongside the official Play Store installation:
1. Android Work Profile / OEM App Cloner.
2. Virtualization containers.
3. APK repackaging with a modified package identity.
4. StarLight shell paired with OS-level profile isolation.

## Accepted Findings
- **Work Profile / OS-level app isolation:** preferred QA direction because the official app binary can remain unchanged while Android provides profile-scoped app data. Device-specific support and sign-in still require testing.
- **OEM App Cloner:** potentially useful, but the owner's current LeviLauncher/Flarial setup does not prove that OxygenOS's built-in Dual Apps feature is involved.
- **Virtualization containers:** rejected as the product architecture foundation due to reliability, account/integrity, performance, and closed-source concerns identified in the submitted reports.
- **APK repackaging:** prohibited for StarLight distribution. Do not modify, bundle, or redistribute Mojang's Minecraft APK.
- **StarLight shell:** can launch or coordinate with the official installation, but does not itself create a second Bedrock binary or isolated data profile.

## Owner Clarification
The Project Owner stated that Minecraft already runs through their existing LeviLauncher and Flarial setup. Record this only as evidence that their current setup works. The precise mechanism (launcher-managed instance, cloned package, work profile, or another arrangement) has not been established.

## Decision
Keep StarLight decoupled from the Minecraft APK. For QA requiring a second isolated environment, prefer an official Minecraft installation under a supported Android user/work profile, if the device supports it. If not, test packs on one official installation with careful activation/deactivation rather than repackaging the game.

## Remaining Optional Device Validation
These checks are outside the completed research deliverable and remain unverified:
- Identify how LeviLauncher/Flarial currently isolate or manage game data.
- Confirm whether a second environment has separate worlds and resource-pack directories.
- Verify Xbox/Microsoft sign-in and online-play behavior in that environment.
- Confirm both environments can use the same Bedrock 26.71 build.

## Boundaries Preserved
- Research only; no implementation authorization.
- C++ Core Revision 4 remains frozen.
- Phase 1B remains unauthorized.
- No native integration, injection, APK modification, or third-party code reuse was performed or authorized.
