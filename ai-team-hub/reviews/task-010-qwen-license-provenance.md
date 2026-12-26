# TASK-010 — Qwen License & Provenance Report (Preliminary)

- Reviewer: Qwen3-Coder-Plus
- Submitted by Project Owner in chat: 2026-12-26
- Repository reviewed in the handoff: `flarialmc/dll-oss`
- Branch: `main`
- Commit: `40ad1870efd021138241192894cfbfacef1aefa5`
- Review basis: entirely the task handoff and Claude's report. Qwen stated it had not accessed the repository, read the license files, or run analysis. This is a preliminary cross-check, not an independent source inspection or legal opinion.

## Qwen's preliminary findings

### Root license
Qwen accepted the handoff statement that the root license is AGPL-3.0, but explicitly marked the exact license text as unverified. It also cautioned that it could not confirm whether subdirectories contain separate license files or whether embedded third-party code is separately licensed.

### Third-party components and provenance (as reported by Qwen)
The following were identified from the handoff and Claude's findings, not verified by Qwen against source files:

| Component | Preliminary license/provenance note |
|---|---|
| EnTT | MIT; upstream skypjack/entt; verify exact pinned version |
| fmt | MIT; upstream fmtlib/fmt |
| magic_enum | MIT; upstream Neargye/magic_enum |
| LuaBridge3 | MIT; upstream kunitoki/LuaBridge3 |
| JsonCpp | MIT/public-domain style licensing; upstream EquinoxHouse/jsoncpp |
| curl | curl license; upstream curl/curl |
| FreeType | Dual licensing: FTL or GPLv2; determine applicable choice |
| MinHook | BSD-2-Clause |
| safetyhook | BSL-1.0 likely; verify |
| discord-presence | MIT likely; exact upstream unclear |
| rift | Unknown pending source review |
| NuvolaEventSystem | Unknown pending source review |
| libhat | Unknown pending source review |
| Lua | MIT; exact version to verify |
| Vendored ImGui | MIT; reported version 1.91.8, requiring in-tree confirmation |
| Optional Doom module | README attributes ozkl/doomgeneric and reproduces GPL version 2 text; exact grant (GPL-2.0-only or -or-later) requires confirmation |

### Moving dependency references
Qwen flagged non-immutable FetchContent references as a reproducibility and provenance risk. Because Qwen had not seen the CMake text, its report did not identify the exact declarations. Its recommendation was to pin all dependencies to immutable commit SHAs.

### Copyleft and compatibility concerns
Qwen identified the root AGPL-3.0 license and the optional Doom module's GPLv2 text as a potential copyleft compatibility concern. It correctly treated the legal effect of combining/injecting client code into Minecraft as nuanced and requiring legal review rather than a technical conclusion.

Qwen also noted that AGPL-3.0 section 13's network-interaction provisions are distinct from ordinary conveyance obligations, and that GPL-2.0-only is not interchangeable with GPL-3.0 for compatibility purposes.

### Attribution and source disclosure
Qwen's report listed preservation of MIT/BSD/BSL notices, AGPL notices and source obligations, and the Doom module's GPL terms as items to evaluate if the relevant components are distributed. The report cautioned that StarLight-specific consequences depend on what code is actually reused or combined.

### Items Qwen could not resolve without source access
1. Exact root LICENSE text and any subdirectory license files.
2. All license/copyright/SPDX headers and provenance.
3. Exact FetchContent URLs, refs and pinned commit SHAs.
4. Licenses and source provenance for rift, NuvolaEventSystem, libhat and discord-presence.
5. The Doom module's exact GPL grant.
6. Which FreeType license applies to the linked binary.
7. Vendored ImGui's exact version and retained license text.
8. Provenance and licensing of prebuilt binary blobs.
9. Exact upstream repository for discord-presence.

## ChatGPT source verification addendum

Read-only repository checks were performed against the exact Flarial commit cited above. These checks are separate from Qwen's preliminary report.

### Confirmed

- The root `LICENSE` file contains the standard **GNU Affero General Public License, Version 3, 19 November 2007** text.
- The recursive Git tree contained 2,840 entries and was not truncated. The filename scan found the root `LICENSE` as the only path matching the conventional names `LICENSE`, `COPYING`, `NOTICE` or `COPYRIGHT`. This does not rule out license text embedded in READMEs, source headers or differently named files.
- The root `CMakeLists.txt` contains these FetchContent references:
  - EnTT — commit `303801c23bf116404fc687bdc103a3a696c17d97` (pinned commit).
  - NuvolaEventSystem — `main` (moving branch).
  - libhat — commit `d6297514b05fd238f5b46d003325f108c22741e3` (pinned commit).
  - fmt — `master` (moving branch).
  - magic_enum — `master` (moving branch).
  - LuaBridge3 — `master` (moving branch).
  - safetyhook — `main` (moving branch).
  - JsonCpp — `mcbe` (branch reference, not an immutable commit).
  - discord-presence — `main` (moving branch).
  - rift — tag `v2.0.2` (tag reference; pinning a commit SHA is preferable for strict reproducibility).
- CMake identifies these upstream URLs: DisabledMallis/NuvolaEventSystem, BasedInc/libhat, cursey/safetyhook, EquinoxHouse/jsoncpp, EclipseMenu/discord-presence and EclipseMenu/rift.
- At the specific refs inspected, NuvolaEventSystem's LICENSE is MIT; libhat's LICENSE is MIT; safetyhook's LICENSE is Boost Software License 1.0; and EquinoxHouse/jsoncpp's LICENSE text offers public-domain/MIT terms. These checks do not replace auditing the exact fetched source contents and transitive dependencies.
- The CMake file only adds the bundled FreeType headers to include paths, while linking an imported prebuilt `lib/freetype/libs/freetype.lib`. The repository snapshot did not provide a clear record of which FreeType license choice governs that binary. FreeType upstream offers FTL or GPLv2; FTL is BSD-style with a credit clause, not simply an MIT/BSD-equivalent license.
- The Doom README attributes the module to `ozkl/doomgeneric` and reproduces the GNU GPL Version 2 text. CMake only compiles this module when `compiledoom.txt` exists. The README does not by itself settle the exact upstream grant or whether the source is GPL-2.0-only versus GPL-2.0-or-later.
- GitHub API lookups for EclipseMenu/discord-presence and EclipseMenu/rift did not resolve at the inspected refs. Treat their license/provenance as unresolved, not as evidence that they are deleted or unlicensed.

### Important legal-scope clarification

The Qwen report's overall caution is appropriate, but the following formulation should not be treated as a settled conclusion: that any DLL injection or runtime linking automatically makes StarLight a derivative/combined AGPL work. Whether StarLight is a covered derivative or combined work is a fact- and law-dependent copyright question. Injection, linking, or interacting with Minecraft online is not, by itself, a conclusive legal test.

AGPL-3.0 conveyance obligations and the additional section 13 remote-network-interaction condition should be analyzed separately. Section 13's special source-offer condition applies to a modified version that supports users interacting with it remotely through a computer network; it is not triggered merely because ordinary client software connects to an online game server. GNU's FAQ describes the intended case as software expressly designed to accept network requests and send responses. The exact StarLight design and any reused covered code would need review.

FreeType's own license page states that FTL is BSD-style with a credit clause, compatible with GPLv3 but not GPLv2, and that a GPLv2 option is also available. The chosen license for the imported binary remains unverified.

## Current audit assessment

- Root AGPL-3.0 text: **verified at the cited commit**.
- Some dependency licenses: **verified at specified upstream refs** (NuvolaEventSystem, libhat, safetyhook and JsonCpp).
- Other dependency licenses/provenance: **partially unresolved**, particularly discord-presence, rift, transitive dependencies and binary blobs.
- Moving dependency refs: **confirmed**; pin to immutable commits before any future reproducible build.
- FreeType license election: **unresolved**.
- Doom license grant: **GPLv2 text observed; exact upstream scope/version wording unresolved**.
- Flarial-to-StarLight copyleft effect: **not determined; requires fact-specific legal review if reuse is contemplated**.

## Recommendation

Continue to reject direct reuse of Flarial-authored code for StarLight at this stage. Prefer clean-room implementation and independently licensed dependencies with verified provenance and pinned revisions. Do not treat any Flarial component as approved for integration based on this report.

No code was copied. No implementation was performed. C++ Core R4 remains frozen. Phase 1B remains unauthorized. This is an engineering provenance audit, not legal advice.
