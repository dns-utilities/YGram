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
| 1H · 0.1.0-alpha.11.3 | Blue layered Y, Vintage, Aqua and Nox artwork, unified themed icon and splash checks |
| 1H · 0.1.0-alpha.11.4 | Slider, category gestures and header menus. [OnePlus follow-up](ALPHA_11_4_TESTS.md) and [release review](ALPHA_11_4_REVIEW.md). |
| 1H · 0.1.0-alpha.11.5 | Folder count spacing and first Saved swipe. [Device results](ALPHA_11_5_TESTS.md). |
| 1H · 0.1.0-alpha.11.6.1 | Message ordering, preview loading, Activity unread default, Profile camera and timestamp star. [Device checks](ALPHA_11_6_TESTS.md). |
| 1I · 0.1.0-alpha.12 | Opt-in Material controls, folder badges, Saved polls, shortcut chooser and static Activity. [Morning checks](ALPHA_12_TESTS.md). |
| 2 · 0.2.0-beta | Optional customization and everyday quality-of-life changes |
| 3 | Original workflows for power users, utility bots and productivity |
| 4 · 1.0.0 | Owner-approved public stable release after release and regression gates |

[Earlier build and install records](BUILD_HISTORY.md)

## Public Alpha 1 · source snapshot

[Release notes](ALPHA_1_SOURCE.md) · The tested 12.3 application sources are consolidated on master. No binary, signing material or live configuration accompanies this release.

## Alpha 12.3 · restart regression build

[Evidence and open gates](ALPHA_12_2_QA.md) · 6648b77ad and 47a232cfe. Private ARM64 beta. All 107 JVM tests, SQL fixtures and static UI guards passed. Package, signer, branding and alignment verified. Installed on OnePlus 12. All 21 confirmed restarts completed in one process.

## Alpha 12.2 · private candidate

[QA record](ALPHA_12_2_QA.md) · Source 9b3a2f7a7, tests 28115bf22. ARM64 beta installed in place and checked on OnePlus 12. An intermittent restart dialog crash blocks this build.

## Alpha 12.1 · verified private baseline

Built ARM64 AfatDebug with ygramLocalBenchmark using production inputs from 85914101c and QA changes in 882879a2c. SHA-256 `AB6BCD7DD7B2380E4814C7C874B1AE68E05E21EFF089B4D4950BA150C412837B`. Verified beta identity, existing signer, branding, ZIP alignment, non-debuggable package and absence of prototype controls and keys across nine DEX files. The Material prototype lives on feat/material-3-expressive at b892e268a. Keep its QA separate.

105 JVM tests, Activity and Saved SQL and 31 search entries passed. Installed in place over Alpha 12 on OnePlus 12. Verified the installed APK digest and unchanged original install time. Native titles, scrolling, Back, shared Show seconds state and menu reorder persistence passed in light mode. Restored the original setting and order.

5b003d2f5 moved Message menu order to a native settings page. 5d201d1e7 added the YGram Settings entry and reused Chat Settings rows. [Follow-up checks](ALPHA_12_TESTS.md#alpha-121).

## Alpha 12 · verified local build

Production code 384414fdc. Tests and acceptance notes 4a7d1bf0d. Offline arm64-v8a AfatDebug with ygramLocalBenchmark, version code 74219, local development certificate. No publication or device installation. The OnePlus remains on 11.6 until the owner resumes testing.

- APK SHA-256 `47CB9E090F069892B0E3B199C23A50D632ED17E62EAEAEA30B9F0A30C9CB2CD0`
- Gradle :TMessagesProj_App:assembleAfatDebug succeeded in 9m 30s. Checked the existing 11.6 signer, beta package, manifest, branding, all 41 changed inputs from b7dd0543f, uncompressed DEX, ZIP alignment and four ARM64 ELF libraries. No 16 KB hardware test.
- scripts/test-jvm.ps1 passed 105 tests. scripts/test-activity-cache.ps1 passed the synthetic Activity and Saved queries. scripts/verify-ygram-ui.ps1 checked 26 action IDs, 32 search results, six launcher mappings and splash geometry. Six in-memory source mutations failed the expected guard.
- [Device acceptance is pending](ALPHA_12_TESTS.md). In particular, verify the message order crash fix before sharing this build with testers.

## Alpha 11.1

Revision da665fbea. The arm64-v8a beta passed signature, branding, resource, native library and manifest checks. The OnePlus 12 in-place upgrade retained the original installation. The first cold frame took 1,441 ms. [Cold launch analysis](STARTUP.md).

## Alpha 11.2

Revision b5360600b. Offline arm64-v8a AfatDebug build with ygramLocalBenchmark enabled and the existing private configuration. This is a development-signed test build. Verified the signer against Alpha 11.1, package, ABI, alignment, nine stored DEX files, native libraries, manifest components, branding, and source matches for 29 changed build inputs. The installed APK digest matched the local artifact and the original install time was unchanged.

94 JVM tests passed. The UI check covered 29 search results and four launcher mappings. The Activity SQLite fixtures passed. A standalone localization comparison used a SparseArray test double and checked negative keys, collisions, overlays and up to 25,000 generated entries. Live acceptance remains in the [test queue](TEST_QUEUE.md).

## Alpha 11.3

Code revisions 21e841c58 and 793bdde81. Built offline for arm64-v8a using the same local benchmark settings as 11.2. Verified the existing signer, beta identity, nine uncompressed DEX files, alignment, unchanged native libraries, linked branding resources and source matches for 37 changed inputs. The UI script checked 29 search results, six icon mappings and matching splash layers. The OnePlus 12 in-place update retained the original installation time and Vintage launcher alias. The installed APK SHA-256 matched the verified package. YGram was left unopened. See [T12a–c](TEST_QUEUE.md) for launcher and welcome screen acceptance.

## Alpha 11.4

OnePlus 12 in-place upgrade verified, original installation time retained. Testing paused at the owner’s request. Both builds use the same version label, version code 74219 and development signing key.

| Revision | Status | SHA-256 |
| --- | --- | --- |
| 36fc5a0c2 | Installed and partially tested | D3A3B719C6724794FD0B647C1DDA71EC80ECC161F0E6E64DBBFD58396CCA806E |
| bc2b2bc7c | Ready for local in-place update, pending device verification | 6193292BDABB6D10FD56C630FF076500DCAC70397D5D442319C5A60197F21B0E |

The local ARM64 AfatDebug build used ygramLocalBenchmark and private owner configuration. The newer package passed signer, beta identity, branding, manifest, native library and alignment checks, including 16 KB ZIP and ELF alignment on four ARM64 libraries. The APK is non-debuggable, contains nine uncompressed DEX entries and matches the 19 changed inputs. A real 16 KB device test remains open.

Ran scripts/test-jvm.ps1 (98 tests), scripts/test-activity-cache.ps1 and scripts/verify-ygram-ui.ps1 (29 search results, six launcher mappings, splash and gesture wiring). In-memory removal of each of 12 required navigation and menu hooks triggered the guard. These checks do not establish rendering or animation quality. [Resume with N13–N17](ALPHA_11_4_TESTS.md). [Public release on hold](ALPHA_11_4_REVIEW.md).
