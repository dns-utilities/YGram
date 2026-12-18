# Milestones

| Milestone | Scope |
| --- | --- |
| 0 · 0.0.1-dev | Independent beta identity, repeatable build, CI, QA and upstream maintenance |
| 1A · 0.1.0-alpha.1–3 | YGram client identity, launcher icons, splash, onboarding and in-app branding |
| 1A · 0.1.0-alpha.4 | Verify first-launch Chats gestures and in-place updates on ARM64 with standard Telegram tabs |
| 1B · 0.1.0-alpha.5 | Six device preferences inside Privacy and Security and Chat Settings. Validate against the OnePlus baseline. |
| 1C · 0.1.0-alpha.6 | Combined test build for Profile swipes, IDs, voice and media behavior, menu actions, chat appearance and export. Device acceptance pending. |
| 1D · 0.1.0-alpha.7 | Startup, flat appearance and Starred Messages. Installed on OnePlus 12. |
| 1E · 0.1.0-alpha.8 | Navigation, profile, photo, settings search and background export refinements. |
| 1F · 0.1.0-alpha.9 | Navigation and swipe fixes, flat themes, startup, Starred pinning, sticker fade and privacy review. |
| 1F · 0.1.0-alpha.9.1 | Profile swipe dispatch, persistent shortcut bar and Starred empty state |
| 1F · 0.1.0-alpha.9.2 | Starred bottom-bar backdrop and last-row clearance |
| 1G · 0.1.0-alpha.10 | Saved reader, account reveal and confirmed restarts |
| 1G · 0.1.0-alpha.10.1 | Media tools, filtered export, chat categories, folder tags and bulk unban |
| 1G · 0.1.0-alpha.10.2 | Native Saved screen, Starred tabs and T41–T48 fixes |
| 1G · 0.1.0-alpha.10.3 | GIF conversion and owned sticker packs, folder feedback, export controls and Saved header corrections |
| 1H · 0.1.0-alpha.11 | Local Activity, bot destination review, quick forwarding and Starred category fixes |
| 1H · 0.1.0-alpha.11.1 | Unified tags, tab wheel, sticker recovery, bot selector and startup diagnostics |
| 1H · 0.1.0-alpha.11.2 | Beta DEX packaging, locale initialization and opt-in device benchmarks |
| 2 · 0.2.0-beta | Optional customization and everyday quality-of-life changes |
| 3 | Original workflows for power users, utility bots and productivity |
| 4 · 1.0.0 | Owner-approved public stable release after release and regression gates |

[Earlier build and install records](BUILD_HISTORY.md)

## Alpha 11.1

Revision da665fbea. The arm64-v8a beta passed signature, branding, resource, native library and manifest checks. The OnePlus 12 in-place upgrade retained the original installation. The first cold frame took 1,441 ms. [Cold launch analysis](STARTUP.md).

## Alpha 11.2

Revision b5360600b. Offline arm64-v8a AfatDebug build with ygramLocalBenchmark enabled and the existing private configuration. This is a development-signed test build. Verified the signer against Alpha 11.1, package, ABI, alignment, nine stored DEX files, native libraries, manifest components, branding, and source matches for 29 changed build inputs. The installed APK digest matched the local artifact and the original install time was unchanged.

94 JVM tests passed. The UI check covered 29 search results and four launcher mappings. The Activity SQLite fixtures passed. A standalone localization comparison used a SparseArray test double and checked negative keys, collisions, overlays and up to 25,000 generated entries. Live acceptance remains in the [test queue](TEST_QUEUE.md).
