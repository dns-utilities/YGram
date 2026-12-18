# Roadmap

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
| 2 · 0.2.0-beta | Optional customization and everyday quality-of-life changes |
| 3 | Original workflows for power users, utility bots and productivity |
| 4 · 1.0.0 | Owner-approved public stable release after release and regression gates |

## Active batch · Alpha 11

Code revisions adb36de4d and b7b90f573 on feat/alpha11-activity-tools. [OnePlus checklist](TESTING.md#alpha-11-regression-checks).

| ID | Owner report on 10.3 | Alpha 11 follow-up |
| --- | --- | --- |
| T42, T47 | Deferred | [ ] Revisit cutout wording, placement and slider. Test Removed Users in a disposable group. |
| T44 | Sent sticker tap entered message selection | [ ] Check single tap, owned packs, emoji choice, cancellation and long press. |
| T45, T46 | Accepted | Folder tag dragging and export filters passed. Keep further export changes for a separate request. |
| T48a | Saved passed except icon | [ ] Check pencil and composer placement. |
| T48b–c | Starred styling, category filters and checkmarks failed | [ ] Compare native strip and dialog cells. Confirm filtering precedes grouping, radio choice, pins, media pages and navigation. |
| T49 | New | [ ] Activity bell, search handoff, optional left shortcut and account-local feed. |
| T50 | New | [ ] One bot → multiple chats, explicit role review, cancellation and partial results. No live admin actions during engineering checks. |
| T51 | New | [ ] Quick multi-forward, hide sender on first open, overrides, cancellation and restricted messages. |

December 18, 2026 · 94 JVM tests passed via scripts/test-jvm.ps1. scripts/verify-ygram-ui.ps1 checked 28 search destinations, four launcher mappings and the new routes. scripts/test-activity-cache.ps1 passed with synthetic messages in memory.

The first build at adb36de4d predated four source fixes and failed the delivery source comparison. Rebuilt offline at b7b90f573 with JDK 17, arm64-v8a and :TMessagesProj_App:assembleAfatDebug in 8m 24s. Verified 18 source inputs, package, ABI, DEX, resources, branding, manifest components, native library hashes and signer continuity with Alpha 10.3. Local YGram-Beta-0.1.0-alpha.11-arm64.apk SHA-256 `5af82e6e843bad096404b3ff14d50c31aaf6f9fc834b3b215dc045f32340a9af`.

[x] Installed Alpha 11 over Alpha 10.3 on OnePlus 12 at 11:46 IST on December 18, 2026. Android retained the original installation timestamp. The installed base APK matched the verified Alpha 11 SHA-256. Left unopened for the first-swipe check.

[ ] Collect the [full OnePlus report](ALPHA_11_TESTS.md). No live bot grants or message sends during installation. Device behavior, memory, frame timing, startup optimization and Stories remain open.

## Alpha 10.3

Alpha 10.2 owner results and [retest steps](TESTING.md#alpha-103-regression-checks). Code revisions 9bf4293ac and fbbc061f9 on fix/alpha10-native-tools.

| ID | Owner report on 10.2 | Follow-up |
| --- | --- | --- |
| T41 | WhatsApp transfer passed | Keep as a regression check for the sticker menu. |
| T42 | Base accepted | [ ] Polish background removal placement, Telegram-style wording and tolerance slider in a later batch. |
| T43 | Photo timer passed | Timing is local. An overdue timer can request deletion on account resume. Verify killed process, offline and lost rights separately. |
| T44 | Conversion passed | Retest one-tap send, 🎥, cancellation, tap a standalone sticker, pack selection and editable emoji. |
| T45 | Tags passed apart from moving selection | Retest pressed, selected and dragged tag boundaries. |
| T46 | Export passed | Retest Advanced options and confirm disabled filters do not affect exports. |
| T47 | Owner deferred | [ ] Complete the Removed Users test on a disposable admin group. |
| T48 | Screenshot confirmed overlap of Saved title and tabs. Starred strip and menu need corrections. | Retest status bar clearance, inline categories, floating button, navigation and account switching. |

92 JVM tests passed and scripts/verify-ygram-ui.ps1 covered 25 settings search results, four icon mappings and the new interaction routes. Physical UI, frame timing, retained memory and account-specific server actions need separate verification.

After correcting the missing View import, offline ARM64 `:TMessagesProj_App:assembleAfatDebug` at fbbc061f9 passed in 10m 5s. Checked all 13 changed inputs, DEX and resources, native libraries, branding, manifest and signer continuity. Installed over Alpha 10.2 via ADB on the OnePlus 12 on December 18 at 02:35 IST. Original install time unchanged. Installed APK SHA-256 matched `96e176cae20962e7b9a02afc442dda27b341db16412e3c7b79928a2def1bdf67`. Left unopened. Phone acceptance pending.

## Alpha 10.2

Owner feedback on 10.1 and follow-up revisions d422553dd, 632b274e7 and 49901e930 on fix/alpha10-native-tools. [OnePlus retest steps](TESTING.md#alpha-102-regression-checks). T38–T40 remain open. Activity and bulk bot work stay separate.

| ID | Owner report and follow-up | State |
| --- | --- | --- |
| T41 | Failure after choosing either WhatsApp target. No matching Android exception captured. One dialog for target and labeled fields, sequential split imports with cancellation. | Retest both apps and a split pack |
| T42 | Background removal baseline accepted. Refine editor placement, wording and tolerance slider in a later batch. | Polish deferred |
| T43 | Timer hard to find. Added group and channel photo preview control, warning and send acknowledgement hook. Keep the sent-photo timer as well. | Retest. No view-once guarantee |
| T44 | Move conversion to the keyboard GIF preview. Drop creation of shareable packs. | Retest with an owned GIF |
| T45 | Tags worked but background strip remained. Clear the strip in tag mode only. | Retest |
| T46 | Export missing across chats. Show after Search, explain blocked exports, preserve protected-content checks. | Retest all chat types |
| T47 | Add multi-select inside Removed Users. Native row checks, Select all, count and confirmation. | Retest with disposable group |
| T48 | Replace custom Saved selector and reader with native MediaActivity. Default sidebar swipe off, retain menu and stock opt-in. Starred uses Telegram’s tab strip, page-local search and media filters, categories and direct original-message navigation. | Retest both bottom tabs and account switching |

92 JVM tests passed including five new pack tests replacing five tests for the retired Saved reader. UI checks passed for 25 search entries, four icon mappings and updated source routes. Acceptance on the phone remains pending.

After correcting the sticker progress count, the final offline ARM64 `:TMessagesProj_App:assembleAfatDebug` passed in 8m 55s at 49901e930. Verified 27 changed build inputs, branding, package, provider, export service, DEX, resources, native library continuity and signing certificate. Installed 0.1.0-alpha.10.2 over 10.1 via ADB on the OnePlus 12 on December 18 at 01:51 IST. Original install time unchanged. Device SHA-256 matched `d75b59a40cdd1e88774dca4ddb698045b7841f538e1bab25e227115af4032d32`. Left unopened by request.

## Alpha 10.1

Pre-Activity work on feat/alpha10-tools. Code bcd1eb5a2 and 1e8aa378e. The owner reported Alpha 10 looked good initially. Keep the unconfirmed T38–T40 checks open. Activity and bot bulk actions remain separate.

The offline ARM64 AfatDebug assembly passed in 8m 23s after fixing a resource import collision. 92 JVM tests passed. UI checks covered 25 search results and four icon mappings. A separate WebP container check passed on four local resources. Verified all 31 changed build inputs, branding, provider declaration, ABI, unchanged native libraries and Alpha 10 signing continuity. Installed in place on the OnePlus 12, December 18 at 00:31 IST. Version 0.1.0-alpha.10.1 and SHA-256 `2d69473d88ddd16b36879a3361852022ed6d67e0e5419cfa964fcf458641cab2` matched. Left unopened by request. Device tests pending.

| ID | OnePlus acceptance checks |
| --- | --- |
| T41 | Open regular, animated and video packs via a sticker and via the sticker picker. Check target selection with one or both WhatsApp variants, name, publisher, progress, cancel and acceptance of split parts. |
| T42 | Remove background from an ordinary downloaded photo, then from a local photo by holding the editor pencil. Change tolerance. Check the PNG transparency and the unchanged original. Check missing model and protected media. |
| T43 | In a disposable test group and channel, try Delete after on your own sent photo. Check cancellation, 10 and 30 second requests, delayed restart, permission loss and account isolation. Verify from another client. Never assume confidentiality. |
| T44 | Try a downloaded GIF you own. Confirm pack creation once, cancel sending, add another GIF and confirm both land in the same pack. Check duration, sound, size, permission failures and account switching. |
| T45 | Toggle Folder tags. Check hit areas, unread badges, editing, bottom tabs, RTL, large text and stock swiping with tags off. |
| T46 | Export selected IDs and usernames with text or caption filters. Compare HTML, JSON and media contents. Test blank and invalid inputs. |
| T47 | In a disposable admin test group check both routes to Removed Users, manual selection, Select all, deselect, cancel, permissions and partial failure. Check no invites are sent. |
| T48 | Check Saved Chats and Posts, Starred Chats, category filters and source navigation. Test Saved sidebar swipe on/off with its button intact. Verify News on eligible accounts, default fallback otherwise, and compare with T32–T33a. |

## Alpha 10

- [x] T33a owner confirmed the Starred backdrop fix on Alpha 9.2. The matching issue on Saved is tracked as T38. Retain the populated, reverse-drag and separate Profile regression cases below.
- [ ] T38 · Choose Saved as the left shortcut. Tap and swipe in from Chats. Check the shadow, last post clearance, empty state, scrolling and Back. The pencil opens the normal self chat with the composer. A post opens its original. Check return, a draft, a new save, an edit and a deletion.
- [ ] T39 · On first launch, swipe Profile up and down, then use the long-press picker. Check that the transition starts at Profile, reaches the full window including the bar and keeps the current section. Check different account histories, disabled animations, lock and backgrounding.
- [ ] T40 · Settings ⋮ → Restart YGram. Cancel and confirm. Repeat for Glass, Separate Profile and Left shortcut, including dragging past the middle choice, Back, interrupted gestures and accessibility adjustments.
- [ ] Repeat T32, T33a and T29 on the same device. Compare frame pacing and retained memory with Alpha 9.2. Carry all remaining open and skipped checks forward.

Code 6632b1278, tests 432571304. Offline ARM64 AfatDebug assembly passed in 6m 38s. Package, ABI, Alpha 9.2 signing continuity, both native libraries, DEX, resources, branding and all 11 changed inputs verified. Local APK SHA-256 `79c85ee48542c3fbefee8afa020455954a47f1794e775d7ffdaf47c4b703097c`. Installed in place over Alpha 9.2 on the OnePlus 12 on December 17 at 23:30 IST. Android reported 0.1.0-alpha.10, the original install time was unchanged and the installed APK matched the verified SHA-256. First launch left to the owner for T32 and T39.

All 85 JVM tests passed. UI checks passed for the two reader routes, account transition, restart prompts, 23 search destinations and four icon mappings. Physical acceptance pending.

## Alpha 9.2

T33a follow-up, fix 6f7426b6a. The owner reported a glitch and missing shadow under the Starred bottom bar in 9.1. The shortcut now uses the same full-height list backdrop and footer fade as Contacts. Only the Saved composer page retains its separate bottom margin. The standalone Starred screen, Profile gesture and account switching logic are unchanged.

- [x] T33a on the OnePlus 12 with the standard bar. Entered Starred by tapping from Chats and Settings. Sampled a slow partial drag toward Chats, cancellation and a completed swipe. The bar stayed visible and aligned. No hard strip was observed. The Starred page margin was 0 px, list bottom padding 360 px and native footer fade 216 px high with alpha 1.0. The backdrop was attached.
- [ ] Check the reverse drag from Chats, separate Profile and account changes.
- [x] T29 on the OnePlus 12. The empty All category displayed “Nothing starred” and its instruction.
- [ ] Check a populated list. Scroll the last row above the bar, open a source and return. Verify the same after rotation and across glass settings.
- [ ] Check Saved with the keyboard, return to Chats and retry T32. Carry the remaining Alpha 9.1 checks forward.

Offline ARM64 debug build passed. The signer matches 9.1. Verified app identity, native libraries, all three source inputs, packaged Starred tab and insets code. SHA-256 `d3b224a0651aba315f3f39e4ab9c71a29edd4a3b4fcde2cd8fc55f0a5af7611f`. Installed in place on the OnePlus 12 on December 17 at 20:15 IST. Android reported 0.1.0-alpha.9.2 and the installed APK digest matched. First device checks passed on the empty Starred tab. Final visual acceptance with content pending. All 80 JVM tests passed. The UI check verifies the Starred tab factory, full page height, list padding, both glass sources and the standard footer fade.

## Alpha 9.1

Fix revision 8ce4284f0. Offline ARM64 debug assembly passed. Signing continuity, APK contents, branding and seven build inputs verified. Installed in place on the OnePlus 12 on December 17 at 18:58 IST. Installed SHA-256 matched `4bd7015b17c1b360c753e067857420c4c38a439ec314ea80d4d6e8d25b50f609`. Foreground check showed a visible bar, matching Profile handler and active account, multiple accounts, idle pager and no transition. The first generic launch intent failed to resolve. The launcher alias succeeded with an already running process, so this does not provide a new cold-start measurement. Actual switching and shortcut visuals pending owner verification. The 80 JVM tests and UI wiring checks passed. See the [gesture verification notes](TESTING.md#alpha-91-profile-and-shortcuts).

| Test | Alpha 9 report | Alpha 9.1 device check |
| --- | --- | --- |
| T32 · First Profile swipe | Failed on first boot. A foreground check found the listener missing while multiple accounts, selected account and lifecycle checks passed. | Launch with two accounts. Before tapping or holding Profile, swipe up and then down. Long-press, dismiss without switching and swipe again. Repeat after dismissal from Recents. Try standard and detached Profile. |
| T04 · Account isolation | Retest with permanent bar | Switch from Starred and Saved. Confirm the same section opens for the correct account, including draft and unread state. Check taps, partial reversals and Back. |
| T33a · Left shortcut | Bottom bar disappeared on shortcuts | Verify the bar throughout tap, drag, cancellation and arrival on Starred and Saved. Check last row, composer and keyboard. Switch between tabs directly and repeat with the default layout. |
| T29 · Empty Starred | Empty list looked broken | On an account with no stars expect “Nothing starred” and a hint. Try a category without matches and check the return path to All. An inaccessible original must retain its separate unavailable state. |
| T26 · Launch | Owner observed about one second improvement but launch still feels slow | Continue separate cold-frame and usable-Chats timing in optimization. T01 remains parked. |

Carry the remaining Alpha 9 checks forward. No device acceptance is implied by source or JVM checks.

## Alpha 9

**Built and verified.** Source ef79b7a0b and 9e35de386. Offline ARM64 debug assembly passed. The signer matches Alpha 8. Verified all 21 changed Android inputs, branding, ABI, packaged code and resources, unchanged native libraries and export components. APK SHA-256 `cac8cf88765590b0582641e95d40bd3a18776b43ac9d00499c27b3e5b458a6c8`. Installed in place on the OnePlus 12 on 17 December 2026 at 18:40 IST. Android reported 0.1.0-alpha.9, the original installation date was unchanged and the installed APK matched the verified SHA-256. First launch left to the owner. Device acceptance pending. All 80 JVM tests passed. The UI check covers 23 settings destinations, launcher mappings and the shortcut pager. [Privacy review](PRIVACY_REVIEW.md).

### OnePlus test order for Alpha 9

Start with T26 before changing settings. Time the first launch after the update separately, then dismiss from Recents and relaunch three times. Report splash duration and time until Chats accepts input for each attempt. Continue with T33 and the remaining checks below.

| Test | Alpha 8 feedback | Alpha 9 retest |
| --- | --- | --- |
| T33a · Left shortcut | Swipe opened News | Set Chat Settings → Bottom bar to Saved. Restart. Tap, swipe from Chats and cancel a partial swipe. Confirm the correct account and composer. Back returns to Chats. Repeat with Starred, then Default. |
| T33b · Separate Profile | Highlight overran the circle | With Separate Profile on, tap Settings → Profile. Drag slowly both ways, cancel halfway, then release. Check the selector lands centrally and does not overrun. Repeat with the standard bar and Calls. |
| T32, T04 · Switching | Working except for the bottom strip | With two accounts, swipe Profile up and down from Chats and Settings. Verify full-screen coverage, same section, correct avatar, counters and no old-account drafts. |
| T21, T22 · Profile and calls | Hide now missing and literal asterisks visible | Reveal your own number and open the Mobile menu. Tap Hide number now. Repeat and wait ten seconds. Check a voice and video prompt for a bold name. Cancel both. |
| T16 · Sticker time | Timing inconsistent | Watch static and animated stickers untouched for five seconds. Touch to reveal and wait again. Check a newly sent sticker in Saved and scroll away and back. |
| T27, T28 · Themes | Remaining glass and separate preset | Search for Glass and blur effects. Check Browse Themes. Cancel once. Confirm off, verify Dark Blue after restart and inspect folders, bottom bar, profile, QR, menus and spoiler coverage. Re-enable and check the theme. If already off in Alpha 8, turn on and off once to test the new transition. |
| T29–T31 · Stars | Flicker on return and oversized star | Star a test item. Open its source and go Back. Pin five across categories, reject the sixth, unpin and retry. Check restart, account isolation, edits and deleted items. |
| T37 · Private tools | Pending | Turn Private chat tools off. Check Copy Photo from a private chat and a separate viewer entry. Re-enable and retest. Protected items must stay restricted. |
| T26 · Launch | Owner reports 5–6 seconds from Recents | Repeat dismissal and relaunch under comparable conditions. Record time to first frame and to usable Chats. Check account delivery and a new login when available. |
| T01 · Main Chats swipe | Still fails | Deferred by owner to optimization. No main-list touch changes in this batch. |
| T06, T34–T36 | Passed on Alpha 8 | Spot-check group ID, static photos, search and export. T17 still needs live Stories. |

Keep larger Starred photo previews in the backlog. Report pass, fail or skip by ID without personal data.

## Alpha 8

**Installed in place on OnePlus 12. Device tests pending.** Private ARM64 debug build from f0411a24b. Offline `assembleAfatDebug` passed. All 75 JVM tests passed. The UI check found 23 search destinations and four launcher foreground mappings. Verified signer continuity, ABI, branding, resources, export components, native libraries and all 21 changed build inputs. Android reported 0.1.0-alpha.8 on 17 December 2026 at 17:34 IST. The installed APK SHA-256 matched the verified artifact. First launch left to the owner for T01 and T32.

[Feature guide and release history](../CHANGELOG.md) · [Engineering checks](TESTING.md)

### OnePlus test order for Alpha 8

1. **T01, T32, T03, T04** — Start from the launcher. Before tapping or holding Profile, scroll Chats, partially swipe a row and change folders. Immediately swipe Profile up and down. Repeat from Settings. Watch the avatar and check the section, account and unread counts. Do not sign out to trigger a hint.
2. **T33** — Try Separate Profile and both left shortcuts in Chat Settings. Restart after layout changes. Verify Contacts in the Chats menu and repeat T01. Check long press and Back.
3. **T06, T21, T22** — Verify the group ID is separate from Add Member. Check username first, hidden number on your own profile, temporary reveal and automatic masking. Cancel a call prompt with a consenting test contact.
4. **T34, T16** — Hold an eligible channel photo or link preview, then hold the still image inside the viewer. Paste the copy into a draft, discard it and cancel Edit. Check zoom and Back. Time the five-second sticker fade and touch to restore.
5. **T35** — Search Settings for new switches, check each destination and look for clipped descriptions or launcher icons.
6. **T37, T36** — Use a non-sensitive test chat. Check private tools off and on, then try an export. Inspect the date range, filename, destination, notification, cancellation and ZIP contents. Remove test copies afterwards.
7. **T30, T31** — Check categories, account separation and missing originals. No logout needed on a personal account. T26–T29 issues reported on Alpha 7 are still open. T17 can wait for Stories.

Report once with passed, failed and skipped IDs. For a failure give the step, what happened and whether it repeats. Keep all personal data and exported files out of the report.

| Test | Status | OnePlus retest |
| --- | --- | --- |
| T32 · First boot and hint | Pending | After adding a second account expect a one-time swipe hint. Cold-launch with two accounts and immediately switch without first holding Profile. Check icon flicker, reversal, account order and T01. |
| T33 · Navigation | Pending | Test stock, separate circle and left Saved or Starred shortcuts after restarting. Check the first and last tabs at large font sizes, Chats swipes, long press and back. Verify Contacts remains available in the Chats menu. |
| T34 · Photos | Passed | Hold a channel still photo and a link preview. Check download and transition to viewer. Hold inside the photo for Copy and Edit when available. Check paste, editor cancellation, pinch, pan, exit, video, GIF and protected content. |
| T35 · Discoverability and sizing | Passed | Search for phone, calls, voice, glass, profile, sticker, message menu, photo and private tools. Tap results. Check wrapping at large font sizes, every launcher preview and actual launcher icons. |
| T36 · Background export | Passed | Check the seven local dates, default Downloads/YGram and custom picker, filename, Home, notification progress and cancellation. Cancel early and during copy. Check for zero-byte files in both locations and test the downloaded HTML, JSON and media. |
| T37 · Private content | Pending | In an ordinary private group and channel with saving permitted, test text selection, photo copy and export with Private chat tools on and off. Test protected, secret and expiring items separately. Record where a denial occurs without collecting content. |

## Alpha 7 feedback carried into Alpha 9

- Reproduce T26 after removing the app from Recents. Compare launch timing and scrolling with glass enabled and disabled.
- Complete T27–T28 across the remaining translucent controls. Keep Themes searchable and support cancelling the restart.
- Fix T29 reloading on return, adjust the star and test five pins across categories. Defer larger photo previews.
- Review all additions for privacy and Telegram API compliance before expanding Experimental. Preserve source restrictions.

## Alpha 7 on OnePlus 12

**Installed in place.** On-device SHA-256 matched, Android reported Alpha 7, cold launch took 2154 ms. The process stayed running with no detected startup crash. Foreground focus was unconfirmed. Device acceptance pending. Private ARM64 debug build from 315bdc50a passed offline `assembleAfatDebug` and all 72 JVM tests. Verified package, signing continuity with Alpha 6, branding, DEX markers, resources, native libraries and all 16 changed app inputs.

Priority is startup and frame pacing, followed by Starred Messages. Alpha 6 is the comparison baseline. Record partial feedback without accepting unrelated checks.

| Test | Status | Acceptance |
| --- | --- | --- |
| T26 · Cold launch | Still slow on Alpha 7. Owner reports 5–6 seconds after dismissal from Recents. Measure first frame and time to usable Chats separately. | Compare five cold launches under the same network, battery and thermal conditions. Verify first-launch Chats gestures, active account downloads and login to an unused slot. |
| T27 · Frame pacing and memory | Flat mode helps on Alpha 7. Residual glass on folder strip, bottom bar and profile QR buttons. Leak unconfirmed. | Compare the same navigation and scroll loops, idle recovery and frame times using [the measurement guide](TESTING.md#alpha-7-performance-and-stars). |
| T28 · Flat appearance | Follow-up requested. Move the switch to Themes, fold Classic Night Blue into off and confirm a restart. | In Settings → Chat Settings turn Glass and blur effects off. Inspect tabs, chat header, composer, dialogs, photo viewer and menus. Toggle back, preserving power-saving choices. Apply Classic Night Blue and check restart, contrast, light/dark changes and accessibility. |
| T29 · Star and open | Core flow passes. Loading flash on return. Use a smaller plain star and allow five pinned stars per account. Larger photos deferred. | Long-press eligible text, photos and files. Star once, open Chats menu → Starred Messages and tap to return to the original. Check that nothing is forwarded. Remove a star, toggle the message shortcut and check Saved Messages independently. |
| T30 · Categories | Implemented, device pending | Hold a starred row, move to a new or existing category, filter and return to All. Check Unicode, duplicate names, empty state, removing the last entry, restart and paging past 20 stars. |
| T31 · Privacy and lifecycle | Implemented, device pending | Alternate accounts, edit/delete source messages and test revoked access, restricted content, offline refresh and rapid exit. Check unavailable rows can be removed. Verify logout cleanup on a disposable account. |

## Alpha 6 on OnePlus 12

Use this file as the living tracker. Update it with every implementation, build, installation and test report. Keep test IDs stable across builds and separate from the owner's feature numbers (#). Mark individual results Pending, Pass, Fail, Retest or Skipped. Record the build for each result. A fix moves a failure to Retest until the affected behavior passes on the device. Keep skipped cases open.

| Milestone | Evidence | Status |
| --- | --- | --- |
| Alpha 6 implementation | b8a1f1aad · private ARM64 debug build | Built |
| Automated checks | 67 JVM tests passed. 30,000 synthetic messages verified in HTML and JSON with a 24 MiB writer heap. | Passed |
| OnePlus 12 update | In-place install, APK digest matched, cold launch 1.947 s, foreground, no crash detected at startup | Passed |
| Hands-on acceptance | T01–T25 below, including the six Alpha 5 preferences | Pending |
| Engineering checks | Compare frame times and retained memory with Alpha 5. Test provider errors, low storage, interrupted exports and clean onboarding on a disposable install. | Pending |

### OnePlus checklist

Feature references for this build are T05–07 (#02), T08 (#09), T09–12 (#10, #11, #14), T13 (#54), T14 (#71), T15–16 (#21, #24), T17 (#25), T21–24 (#01, #03, #05, #15, #17, #18).

Start with T01 before touching Profile. Use Saved Messages or a test chat you control. Never clear app data. Skip unavailable cases and note which part you skipped. For deeper checks see [Testing](TESTING.md).

| ID | Steps and expected result | Alpha 6 |
| --- | --- | --- |
| T01 | On first launch scroll Chats, partially swipe a row and return it, change folders, open a chat and swipe back. Force stop, reopen and repeat immediately. No dead swipe or unintended action. | Pending |
| T02 | Tap Profile, then hold it. Expect your profile and the original account menu respectively. A short or diagonal drag, reversal or second finger must not switch accounts. | Pending |
| T03 | With two or more accounts, swipe Profile up for next and down for previous. Check wraparound and repeated switches. Expect one stationary avatar fading smoothly, one switch per swipe. | Retest |
| T04 | Switch from Chats, Contacts, Settings, Calls, News and Profile where present. Keep the equivalent section or fall back to Chats. Check the new account’s identity, chat list and unread state. Repeat T01. | Pass · motion retest |
| T05 | Tap the ID above Username on your own profile and another user. Paste privately and compare. Try a user without a username. | Pending |
| T06 | Check basic group and supergroup IDs in a separate detail row. Tap each separately and back out without adding anyone. Check the standalone ID where adding members is unavailable. | Retest |
| T07 | Copy a public channel ID above Invite Link and a private channel ID above Channel Settings where available. Check the fallback without admin access. | Pending |
| T08 | With voice review on, hold the mic, record and release. Listen, resume or discard. Repeat with locked recording. Only explicit Send should send once. Check swipe cancellation, short recordings, chat changes and scheduling where available. | Pass |
| T09 | In an eligible chat, long-press text, a photo and an album. Save to Saved Messages. Check one copy, album order and the correct account. | Pass |
| T10 | Select text from multiline text and a caption. Paste a substring, then try normal Copy for the full text. Check ordinary private groups and channels too. | Partial · T37 |
| T11 | Copy a downloaded photo and paste into an image-capable composer. Check the image preview and discard. Try an uncached photo and expect a download hint. | Pass |
| T12 | In Chat Settings → Message menu toggle each of the three shortcuts independently. Check the original menu actions and animation remain intact. Restore your preferences. | Pass · T35 pending |
| T13 | Background a playing voice note and a round video without PiP. Expect pause with the switch on. Check music, PiP and casting continue where available. Retest the original stuck media case and note media type. | Pending |
| T14 | Download a document and video. Check percent, pause, retry, scroll away and back. No stale percentage on other rows. | Pass |
| T15 | Preview 60%, 100% and 110% sticker sizes. Check actual stickers, animated emoji and dice. Verify size survives restart. | Pass |
| T16 | Watch a sticker timestamp fade after five seconds in Alpha 8. Touch or hover to restore it. Check taps and long presses still work and ordinary message times stay visible. | Retest |
| T17 | Toggle Hide Stories both ways. Check header spacing, search, archive, folder swipes and T01 with Stories hidden. | Skipped · no Stories |
| T18 | Use ⋮ → Export chat in a private test chat, group, channel and topic where available. Choose a private local folder. Check date endpoints, topic-only scope and more than 100 messages. Unzip and compare messages.html and result.json for newest-first order, Unicode, replies and gaps. | Partial · T36–37 |
| T19 | Check cached photos and audio with the 32 MB default. Try videos, files, a smaller limit and optional missing-media downloads on Wi-Fi. Open linked files, check skipped items and cancel a second export. Check cleanup. | Pending |
| T20 | Check protected chats, secret chats, paid and expiring content where available. Restricted actions should be unavailable and excluded content absent from exports. | Pending |
| T21 | In Settings tap the masked number. Tap again, wait ten seconds and leave the screen in separate attempts. It should remask each time. Check the username remains visible. | Retest |
| T22 | With Ask before calling enabled, use a consenting test contact. Cancel voice and video prompts from profile, chat and Recents. No outgoing call should start. | Pass · layout retest |
| T23 | Enable seconds and check short, edited and album messages for clipping. Chat list times stay unchanged. Enable Disable pull to next channel and pull at the last post. Stay in that channel. Forum navigation should still work. | Pending |
| T24 | With Stop after each voice message on, play the first of two voice notes. The second should stay idle. With greeting taps disabled, tap the visible greeting in an empty test chat. Nothing should send. | Pending |
| T25 | Toggle settings off and on, restart and switch accounts. Check persistence, dark mode, large fonts, TalkBack where available, labels, scrolling and repeated open/close cycles. Note crashes, stutter or unexpected sends. | Pending |

ZIPs are unencrypted. Store test exports privately. Background export starts with Alpha 8. Never attach exports, numbers, IDs, chat content or credentials to reports.

### Report and fixes

Report once using test IDs. State which tests passed, failed or were skipped. Include the step, expected and observed behavior and whether it repeats. Leave unreported checks pending.

| Test | Build | Finding | Fix revision | Retest |
| --- | --- | --- | --- | --- |
| T01 | Alpha 3 | Main Chats swipe unresponsive on first launch. Cause unconfirmed. | Still reproduced on Alpha 8 | Deferred to optimization |
| T03 | Alpha 6 | Smooth once active. First swipe needed a manual switch, icons blinked. | Touch-time eligibility, hint and reduced avatar crossfade | Retest |
| T04 | Alpha 6 | Section retention works. Transition felt static. | Fade over content only | Retest |
| T06 | Alpha 6 | Group ID placement awkward. | Separate native row | Passed on Alpha 8 |
| T10, T18 | Alpha 6 | Private copy and export denied in some chats. General export works. | Check ordinary membership separately from explicit restrictions | T37 pending |
| T12 | Alpha 6 | Menu worked. Oversized launcher previews, truncated settings and missing search. | Inset foreground, supporting text and indexed options | Retest |
| T16 | Alpha 6 | Two seconds too brief. | Final preference is five seconds | Retest |
| T21, T22 | Alpha 6 | Masking incomplete and confirmation too spacious. | Profile masking, username first and compact call alert | Retest |
| T26 | Alpha 6 | Splash stayed visible too long. Recent cold first frames ranged from 1.38 to 1.95 s. | Skip empty secondary slots during contact and download warmup | Pending |
| T27 | Alpha 6 | Jank while navigating. Memory varied between samples, with no controlled retention test yet. | Flat appearance available for comparison | Pending |

## Upcoming batches

Proposed sequence based on the approved backlog. Keep these open until implemented and tested. Prioritize regressions, account isolation and accidental actions before adding features.

### Next · Stabilization

- [ ] Record the OnePlus report above, reproduce failures and link each fix to a test ID and commit.
- [ ] Repeat failed tests and T02–T04 after fixes. Return to T01 during optimization. Complete pending engineering checks.

### Assistant feasibility · backlog only

- [ ] Assess a user-invoked assistant for settings help and summaries of up to 100 messages in an explicitly chosen chat. Explore local inference and user-provided provider keys separately. A cloud API would transmit the selected context off device. Require owner approval for provider, costs, credential storage, consent, retention and review against Telegram terms before enabling any integration. Keep protected and expiring content out. No impersonation, hidden automation or unattended account actions. No keys, provider SDKs or chat indexing in Alpha 10.1.

### Activity

- [x] Alpha 11 adds the bell and an optional third custom left shortcut. Browse 80 recent cached, non-timed messages per chat in batches of 32 chats. Reaction history depends on available recent reactors. Replies require a cached outgoing parent in the same chat. No persistent Activity index or server backfill.
- [ ] Evaluate deeper history, grouped replies and hide/undo after T49. Review privacy, availability and storage cost with the owner before adding any persistent event store.

### Material 3 Expressive · design milestone

- [ ] Brainstorm an opt-in appearance alongside Telegram’s existing themes. Review XGram’s Telegram X approach and Telegram Android’s News screen, components and navigation constraints before selecting patterns.
- [ ] Agree on typography, color, shapes, density and motion. Prototype Chats, chat, Settings and Starred Messages in both light and dark modes. Preserve gestures, RTL, accessibility and reduced motion.
- [ ] Compare startup, frame timing, memory retention and contrast against stock and flat themes. Obtain design approval before implementation.

### Chat management

- [ ] Review XGram [Find and delete](https://github.com/fahadalijaved/XGram/blob/main/app/src/main/java/com/fahadali/xgram/chats/XgramFindDelete.java) for custom deletion with a preview, permission checks and confirmation.
- [ ] Define sections separately. Complete T50 before extending the bot workflow.
- [ ] T52 plan only, multiple bots → one chat. Start in the target group's or channel's Add Members flow. Offer a searchable multi-select for bot accounts. Deduplicate by ID and exclude deleted, restricted or incompatible bots. Load current membership and exclude existing admins. Offer per-bot member/admin choices and review requested rights against the operator's current rights. Confirm one named destination and the complete list of bots and grants. Recheck each grant, send sequentially, stop on cancellation, lost permission or Telegram errors and report each outcome. Do not retry or demote existing members automatically. Test with disposable groups and channels, mixed permissions, duplicate selection, account switches and partial completion.

### Premium and translation

- [ ] Review features available under the signed-in account’s existing Premium entitlement.
- [ ] Scope AI translation, including privacy, provider and cost approval before any external processing.


## Deferred and undecided

- **Plus Messenger.** #68 select all chats within a folder in Telegram's existing menu and #70 a member's messages and media in the group.
- **Productivity.** #43–47 calculator, unit, timezone and currency conversion and comma after mentions. #13 repeat and #16 hide keyboard on scroll remain deferred.
- **Privacy review.** Exclude ghost mode from implementation. Preserve read, typing and online status, content expiry and sponsored messages under [Telegram's API terms](https://core.telegram.org/api/terms).
- **Open decisions.** #49 admin shortcuts undecided, #53 seek duration unselected, #56 already supported. Part 3 exploration is deferred. Other declined options stay out.
