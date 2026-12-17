# Test and verification gates

## Alpha 11 regression checks

Run scripts/test-jvm.ps1, scripts/verify-ygram-ui.ps1 and scripts/test-activity-cache.ps1 (SQLite CLI on PATH). The last script exercises only synthetic data in memory. Keep notifications, account identifiers, chat content and bot tokens out of reports.

| ID | OnePlus 12 check | Pass criteria |
| --- | --- | --- |
| T44 | From the GIF keyboard, long-press and send as sticker in a test chat. Tap the sent sticker once. | Single-message menu opens. Add to Sticker Pack shows owned packs and editable emoji. Cancel before adding. Long-press selection and normal pack stickers still work. |
| T48a | Choose Saved in Left shortcut. Scroll, rotate and press the pencil. | No root Back button. One pencil above the bottom bar opens writable Saved. Back restores the reader. |
| T48b | Star two messages from one chat and one from another. Move the first two to different categories. Switch categories, reopen the menu and change the same star twice. | Current radio choice and filter check agree. A category with an older star still shows it. All shows one row per chat. View as messages shows both stars. Verify Uncategorized, pin, unstar, empty state, search and original-message jumps. |
| T48c | Compare Saved and Starred with Glass on and off. Test large text, rotation, search and menu dismissal. | No header overlap, abrupt flash, clipped strip or bottom bar glitch. Media, Files and Links show matches on the current page. Use Older stars for the next page. |
| T49 | Open Activity from Chats. Scroll until Search replaces the bell, enter search and start message selection. Then choose Activity in Left shortcut and test taps and swipes after restart. | Only the visible action is tappable. No bell in picker or archive. Back returns to Chats. Switching among News, Saved, Starred and Activity preserves the configured destination. |
| T49b | Use existing cached examples of a mention, a reply to your message and a reaction to your message. Filter by type, unread, then long-press a result to isolate a chat. Tap the chat filter to clear. | Correct original on tap. No automatic reads just from opening Activity. Test offline, refresh, include more chats, empty state, deleted messages and account switch. No cross-account rows. Compare scrolling and retained memory after repeated visits. |
| T50 | Open a test bot profile → Add to Group or Channel → Choose multiple chats. Select disposable groups and channels, search, toggle roles, review and cancel. | Review names the bot, chats and grantable rights. Member mode excludes channels. No changes on cancel. The one-chat option still works. Only in authorized disposable chats, confirm, test Stop, existing admin, revoked permission and partial completion. Manually remove test grants afterwards. |
| T51 | Select several ordinary messages in a chat and channel. Tap Forward, dismiss, reopen and hold Send to view sender options. | Quick sheet opens. Dismissal preserves selection. Hide sender is initially selected and can be changed. Check order and attribution in a private test destination. Protected content stays restricted. Disable both switches via Message menu and verify classic behavior. |
| T02–T04 | Cold launch, swipe Chats and switch accounts from Profile. | No first-boot gesture regression. Verify timing and memory against the prior APK. |

## Alpha 10.3 regression checks

Use a disposable test chat and an owned GIF. Adding to an existing sticker pack changes what others using that pack can see. Only use a test pack for that step.

| ID | Steps and expected behavior |
| --- | --- |
| T48a | Cold-open the Saved bottom tab and revisit after swiping from Chats. Title, count, search and menu must clear the Chats/Media/Files/Links strip. No back arrow on this root. Rotate, check both themes, switch accounts and verify the last row remains accessible. Standalone View as Chats keeps Back. |
| T48b | Tap the compose button above the bottom bar. Verify the current account's full Saved Messages chat opens with a typing area and Back returns to Saved. |
| T48c | Open Starred, change content tabs and open ⋮ several times. Check a native anchored menu with no full-screen flash. Switch between All, Uncategorized and a named category. Tap to open the original and return. |
| T44a | In the GIF keyboard hold an owned GIF → Send as sticker. Expect a delayed spinner only when needed, one silent sticker up to 3 seconds, default 🎥 and no pack change. Try cached and uncached GIFs. Cancel or exit during conversion and check no late send. |
| T44b | Tap that standalone sticker → Add to Sticker Pack. Check the list belongs to this account. Select a test pack and edit the emoji. Reject empty, text and over five emoji. Cancel once and check no change. Add explicitly once, check pack and duplicate handling. Recheck an ordinary sticker's original pack preview and protected chat restrictions. |
| T45 | Long-press a tag, move, reorder, release, swipe between folders and switch off tags. Check pressed feedback, selection and background fit both short and long labels. |
| T46 | Export chat with Advanced options closed. Expand it, filter by sender and caption. Switch it off and verify the filters no longer apply. Check size limits, files, ZIP and cancellation. |
| T43 | Optional follow-up in a disposable group. Close the process before expiry, wait, verify from another account and reopen the originating account. A local timer may run late or fail. |
| T47 | Pending. Use the 10.2 checklist in an authorized test group. |

Compare repeated header/menu/drag cycles to the previous build using the same device, theme, refresh rate, orientation and accounts. Record frame timing and retained memory after settling. Avoid logging conversation contents.

## Alpha 10.2 regression checks

Run the JVM suite and scripts/verify-ygram-ui.ps1. Keep owner acceptance separate. Use disposable chats, owned media and consenting test accounts for operations affecting others.

| ID | Steps and expected behavior |
| --- | --- |
| T41 | From a sticker pack, tap ⋮ → Add to WhatsApp. Toggle WhatsApp and Business, edit both fields, cancel and reopen. Try a pack larger than 30. Approve the first import and check the next opens automatically. Cancel and check the queue stops. |
| T42 | Baseline accepted. Defer wording, layout and tolerance control polish. |
| T43 | In a test group and channel, attach a local still photo and open its preview. Hide the keyboard. Tap the timer in the caption bar. Try cancel, keep, 10s and 30s. Check a second photo stays unchanged. Verify deletion from another client and that private-chat view-once still works. Test offline delay and loss of rights. |
| T44 | Open the GIF keyboard in a test chat. Hold a GIF and select Send as sticker. Check cancel, then send a GIF you own. Check silent playback up to 3s, no pack, and no conversion action on a sent GIF. |
| T45 | Toggle folder tags, verify the strip behind the pills is clear, then disable and check the stock background. |
| T46 | Open ⋮ → Export chat in a personal chat, group, topic and channel. Verify filters, ZIP, cancel and private-tools toggle. Check protected content stays blocked and secret chats omit export. |
| T47 | In Removed Users long-press, toggle rows, scroll, Select all, deselect one and cancel. Back exits selection. Only confirm in an authorized test group. Verify no invitation is sent. |
| T48 | Select Saved for the left tab. Compare with View as Chats, including matching media tabs for the account, search, ⋮, row taps, Back and bottom bar. Try the sidebar off and on. Switch to Starred, test empty state, Chats, Media, Files, Links, page search, categories, pins, pagination and jumps to originals. Recheck News, Profile swipe and account isolation. |

## Alpha 10.1 pre-Activity checks

Use [T41–T48 in the tracker](ROADMAP.md#active-batch--alpha-101) as the acceptance checklist. Keep Telegram and WhatsApp account actions on a disposable fixture with owner approval. Avoid using real member lists for destructive testing.

- Compare an export with no filters against a known test fixture. Then use two usernames or numeric IDs separated by commas. Combine them with a case-insensitive substring and try a wildcard such as `release*ready`. Check both message bodies and captions. A question mark covers one UTF-16 unit. An empty sender token must fail closed. Verify excluded attachments are absent. These are local filters over the existing date and topic range. They do not reduce the number of history pages fetched.
- Use 3, 30 and 31 compatible stickers. Check subpack counts, tray icon, transparent edges and cancellation. Verify denied provider reads from an unrelated app. Test missing WhatsApp, Business alone and both installed. Inspect TGS and WebM motion on the target.
- For GIFs, test a clip over 3 seconds, a short clip, a missing file, a revoked pack and cancellation. Verify that rejecting the last send dialog leaves the created sticker in the pack without sending a message.
- For a photo timer check cancellation before the deadline and restart before and after the deadline. Relaunch into the originating account. Check revocation from a second client. A local disappearance is insufficient proof of deletion. Keep the original private chat view-once behavior unchanged.
- Exercise large Removed Users lists and deselect individual rows after Select all. Check cancellation before confirmation, cancellation during execution and permission loss. Requests already accepted by Telegram cannot be undone by cancelling the rest.
- Compare repeated screen opens, memory after closing and dropped frames with Alpha 10. Test device orientation, TalkBack, reduced motion and large text.

## Alpha 10 readers, account reveal and restart

1. **T38** Compare Saved with the same account in Telegram's ordinary Saved Messages chat. Check long text, links, photos, forwarded items and different dates. Scroll past the first page, rotate, then return from a post. The reader should have no keyboard, reply gesture or send control. Use the floating pencil to open the full chat and try a disposable draft. Test offline retry, an empty account and deletion. Compare the bar and last row with Starred in glass and flat modes.
2. **T39** Check both Profile swipe directions and the account picker on Chats, Saved and Settings. Confirm section continuity, a circular transition across the bottom bar, and the correct account after the reveal. Check immediate switching with animations off or a secure window. Background mid-transition and verify no retained overlay. Repeat 20 switches and compare frame times and settled memory with 9.2.
3. **T40** Test the manual Settings overflow action. Try Cancel, outside tap and confirmation. Repeat with Glass, Separate Profile and the shortcut slider. Drag through multiple stops, cancel a drag and try TalkBack. Expect one prompt per completed change, none for the current value. Confirm a single task with the chosen layout and accounts intact. Verify unrelated settings remain immediate.

## Alpha 9.2 Starred backdrop

Alpha 9.1 applied the Saved composer margin to Starred as well, reduced the footer fade to zero at the shortcut and provided no page source to the tab renderer. Check that the embedded Starred page fills the entire pager, the list scrolls beneath the tabs, and the final row can rest above them. Test standard and separate Profile with glass enabled, then flat mode. Compare with Contacts on the same system navigation setting. The standalone screen from the Chats menu should be unchanged.

Source comparison between 86e930266 and 6f7426b6a went from failing to passing all four checks for page height, footer fade, glass sources and list clearance. This does not measure visual quality or frame pacing.

## Alpha 9.1 Profile and shortcuts

On the OnePlus debug build, check only YGram lifecycle and gesture flags. With Chats in front on Alpha 9, the Profile view was enabled, attached and focused but had no touch listener. Multiple accounts were active, source and selection matched and the pager was idle. Telegram's ItemOptions can replace and clear the listener when a menu is dismissed. These observations do not establish which operation removed the listener on the initial launch.

The fix dispatches inside the dedicated Profile tab, keeping normal taps and long presses on the superclass path. No touch listener is installed on Chats or the shared pager. The two shortcut pages reserve the bottom bar height when bound. Standalone destinations retain their original layout.

A temporary JVM simulation extracted the production gesture method, Profile tab dispatch and AccountSwitch rules from each revision. Synthetic view, event, account and animation stand-ins isolated a missing listener. The first swipe failed on e37c4fa10 and passed on 8ce4284f0. The new version also passed simulated menu cleanup, both directions, tap, long hold, horizontal motion, cancellation, short drag, single-account and unavailable host checks and 100 repeated drags. This does not exercise Android event routing or render animations. Use the [OnePlus checks](ROADMAP.md#active-batch--alpha-91) for acceptance.

## Alpha 9 regression gates

Use the [OnePlus order](ROADMAP.md#oneplus-test-order-for-alpha-9). Keep the device signed in. Start with the left shortcut, verify tap and swipe produce the same screen, then repeat with separate Profile off. Save and discard a harmless draft in Saved Messages. Open and close Starred repeatedly. Check that the composer, account identity and current section remain correct on cancellation and Back.

- The fast JVM suite covers timer deadlines, message identity and pin ordering. The UI script checks source wiring, including the gesture destination, overlay, Themes link and removed preset. Matching these checks does not prove touch dispatch or animation quality.
- Before installing Alpha 9, read-only Android counters for the most recent five launcher cold starts were 1907, 1394, 1680, 1387 and 1595 ms. Median 1595 ms. The history can include different builds. This measures first frames only. The owner observed up to six seconds to usable Chats after dismissal from Recents. Compare both measurements on the same build before closing T26.
- Verify glass off from both theme states. Cancel once without changing colors. Confirm and verify task restart, selected account, tabs, folder strip, QR controls, menus and protected previews. Repeat with power saving active. Check contrast in a custom theme and confirm that restoring glass preserves a different theme chosen while flat.
- Check five pins in different categories. Reject a sixth, free a slot by unstarring, and repeat after restart. Delete one source and edit a second while away from the list. Verify other previews stay steady. Check private photo copy from an independently opened viewer with the experimental switch off.
- T01 is deferred to the optimization pass. Measure same-device frame timing and retained memory over repeated tab changes before claiming a performance or leak fix.

## Alpha 8 regression gates

Run `./scripts/verify-ygram-ui.ps1` alongside the JVM tests. The script checks the presence of search destinations and inset launcher aliases. Use T32–T37 in the [tracker](ROADMAP.md) for actual interactions. T17 needs an account with Stories. Keep it open until available.

Use a synthetic group name with punctuation and emoji. Expect a sanitized name followed by the local ISO date and ChatExport-YGram.zip. The default destination on Android 10+ uses pending MediaStore publication. A custom picker can create an empty placeholder immediately. Cancel through the progress dialog and notification separately, then check both folders. Test notification denial, provider refusal, offline mode, account change, chat exit and low space. The export runs in a data-sync foreground service and cannot resume after process death.

## Alpha 7 performance and stars

Run `./scripts/measure-oneplus.ps1` with one authorized OnePlus 12. It reads timing and memory counters without resetting the app, inspecting conversations or taking screenshots. The recent launcher history may cross version boundaries. Collect five fresh cold starts for each build and compare medians. First frame and readiness for input are separate measurements.

On Alpha 6 the five most recent cold starts measured 1376, 1428, 1446, 1512 and 1948 ms. During regular use one sample reported 362 janky frames out of 13,494 and a 57 ms 99th percentile. Later in the same session there were 649 out of 21,326 with a 53 ms 99th percentile. Native heap PSS dropped from 355,540 to 271,824 KiB while activity count rose from one to two. These different workloads cannot establish a leak or attribute frame delays to glass.

For T27 hold theme, refresh rate, power saver, content and thermal conditions constant. Take a baseline on Chats, scroll the same distance, open and close the same chat and Settings ten times, return to Chats and wait one minute. Sample before and after each loop. Use changes in janky and total frame counts within the same stats window. Compare the same process and activity count for memory. Repeat with glass off, then on again. Investigate persistent growth in matched idle samples with an allocation profiler on synthetic data before attributing a leak.

For T29–31 the device stores account-scoped message references, timestamps and category names. Live previews require Telegram connectivity. Empty categories disappear when their last message moves. An unavailable preview may mean deleted, inaccessible or offline. Refresh before removing the reference. Removing a star leaves the original untouched.

## Phase 1C · OnePlus 12

Use the private ARM64 beta. Update in place with the matching signer. Keep the signed-in app and all data. Mark these checks pending until run on the phone.

1. **Test Chats first, immediately after launch.** Before visiting Profile, scroll, start a horizontal swipe on a chat row and release short of committing the action. Swipe folders if configured. Try search, archive and back. Repeat from a cold start and with Hide Stories on and off. Compare with alpha.5. Use a disposable install for fresh onboarding.
2. **Profile.** Check tap and hold with one account. With multiple accounts, swipe up for next and down for previous and check wraparound. Verify the single fixed avatar, cancellation on reversal, diagonal drags, multitouch, interruptions, TalkBack actions and long press. Try each main section, including differing optional tabs. Expect Chats when a section is unavailable. Verify account isolation. Compare frame timing and retained memory after repeated switches with the baseline.
3. **IDs.** Compare a user, basic group, supergroup, public channel and private channel with known Bot API IDs. Tap to copy and check the adjacent Add Members action. Check missing username, limited admin rights, large text and RTL.
4. **Voice.** In Saved Messages, release a recording and try a locked one. Check replay, explicit send, resume and discard. Check short recordings, swipe to cancel, schedule, chat changes and disabled review. Confirm background pause for voice and non-floating round video. Keep intentional music, casting, calls and PiP running.
5. **Message menu.** Toggle each added action separately in Settings → Chat Settings → Message menu. Try a message with multiple lines, a caption, a downloaded photo and an album. Verify selection and copy, image paste in a supporting app and a single save to the same account. Verify restrictions with protected and disappearing examples.
6. **Appearance.** Try 60%, 100% and 110% stickers. Restart, recycle rows and check timestamps reappear on touch and hover. Verify the Stories header collapses and restores. Download, pause and retry a document and a video. Check narrow layouts and large fonts.
7. **Export.** Use an authorized test conversation with synthetic data spanning more than 100 messages. In ⋮ → Export chat choose a private local destination. Test both date endpoints, a topic, cache-only and missing media downloads, over-limit files and cancellation. Unzip first. Open messages.html offline and parse result.json. Compare message IDs, Unicode, replies and linked files. Test interruption, low space and account changes. Check no partial document remains where the provider supports cleanup.

Exports are unencrypted and newest first. The default selects photos and audio already on disk up to 32 MB each. Videos, other files and network downloads are opt-in. Temporary space for the archive is needed on the device. Keep the chat open. The archive contains accessible history for the selected peer or topic. It does not reconstruct pre-migration history, deleted messages, every service event or interactive media. Files with unrecognized formats use a .bin extension. Protected, secret, paid, ephemeral and expiring content is excluded.

## Common gates

Record the commit, configuration mode, ABI, Android version, result and first relevant failure for each gate. Mark unexecuted steps pending. Public CI uses placeholders and no user accounts.

1. Run `bash scripts/doctor.sh`. Check wrapper integrity and pinned submodules.
2. Run `./gradlew --max-workers=3 -PygramAbi=arm64-v8a :TMessagesProj:testDebugUnitTest`. On Windows use `.\gradlew.bat`. The library includes broadcast and gallery tests. For a focused check append `--tests '*GalleryDiffTest'`.
3. Build the selected ABI per [BUILD.md](BUILD.md). Verify APK existence separately from compilation. For Linux ARM64 run `bash scripts/verify-apk.sh` to inspect identity, SDKs, signing and packaged native libraries.
4. On an authorized target, verify installation, cold launch, correct launcher label/icon, account isolation, and coexistence with official Telegram. Confirm the screen remains responsive. Inspect crash output locally.
5. Only the owner should authenticate, using an authorized functional beta. Record regression outcomes without sharing private content.

## Windows JVM fallback

From PowerShell, run `.\scripts\test-jvm.ps1`. Optionally pass `-Studio 'D:\Android Studio'`. This compiles tracked pure Java tests and their dependencies with the IDE's javac targeting Java 17, then uses its bundled JUnit 4 and Hamcrest. The default Windows installation passed all 50 tests during Phase 0. This shortcut depends on the IDE jar layout and covers neither Android resource processing nor packaging. Use the Gradle task in CI.

## Device checks

In Android Studio Device Manager, create a phone AVD using an accelerated Google Play x86_64 image on x64 hosts. API 34 is already available on the owner's machine. API 36 is the next target. Match the APK ABI to the image. Save a clean snapshot before login. For a real ARM64 phone, enable USB debugging, authorize the host and select the serial locally via ANDROID_SERIAL if multiple devices are attached.

```sh
adb devices
adb shell getprop ro.product.cpu.abilist
bash scripts/smoke-test.sh
adb shell pm list packages com.abhatia1435.ygram
adb shell pm list packages org.telegram.messenger
adb logcat -b crash -d
```

The smoke script installs with `adb install -r`, stops only the beta, launches LaunchActivity and checks process survival after five seconds. A surviving process alone does not prove correct rendering. Inspect logs privately and redact identifiers, message content and tokens.

TMessagesProj_AppTests contains separate Android instrumentation and generated schema/native tests (minimum API 26). Inspect `:TMessagesProj_AppTests:tasks --all` before selecting the connected test task. Run isolated tests on a disposable emulator after reviewing any network and data dependencies. Its upstream .web test app is distinct from the regular beta.

## Owner regression checklist

- Fresh install, login, two-factor authentication, logout, account switching and contact sync. Verify Telegram's existing accounts remain intact.
- Send and receive messages with an official client. Exercise groups, channels, forum topics, search, uploads, downloads and calls.
- Confirm Firebase package match, token acquisition and Telegram device registration separately. Grant notification permission, background the app normally, lock the screen and send from a second account. Verify delivery and tap routing over Wi-Fi and mobile data. Repeat after a network interruption. Avoid force-stop for delivery tests.
- Check light/dark themes, large text, screen reader labels, rotation and settings persistence after restart.
- Install a newer beta signed by the same key over an existing one. Verify sessions, settings and notification channels. Record incompatible-signature failures before considering a fresh install.

## Alpha.5 native preferences

Run the pure Java suite including `YGramOptionTest`. The switches are per installation. They apply across accounts on this device and leave Telegram server settings unchanged. For hands-on checks use an owner-controlled test chat. Keep private information off recordings. Do not clear app data.

| Screen and switch | Initial value | Acceptance check |
| --- | --- | --- |
| Privacy & Security → Hide my number in Settings | On | The original username remains. Tap the masked line, then tap again, wait 10 seconds or leave Settings. Each should mask the number again. Check the phone reminder and TalkBack while masked. |
| Privacy & Security → Ask before calling | On | Use a test contact. Cancel from Profile, Chats and Recents. No outgoing call should start. On a dedicated pair of test accounts, confirm once and exercise the permission prompt. Check account switch and group voice chat separately. |
| Chat Settings → Other Settings → Show seconds in message times | Off | Compare 12/24-hour formats, short and edited messages, albums, Saved Messages and large fonts. Check bubble widths. Check the chat list keeps its usual times. |
| Chat Settings → Other Settings → Disable pull to next channel | Off | With two unread channels, enable and pull beyond the last post. The channel should stay open. Check forum topic navigation remains available. |
| Chat Settings → Other Settings → Disable greeting sticker taps | On | In an empty eligible chat, verify a sticker is visible. Tap it and confirm nothing is sent. Regular stickers should remain usable. |
| Chat Settings → Media and Sound → Stop after each voice message | Off | Play consecutive test notes with the switch enabled. The next note should wait for a tap. Check switching off, mixed voice/video queues, round-video-only queues and music. |

Verify each label on the actual device, including accessibility descriptions. A packaged resource alone does not prove Telegram can resolve it. The Telegram strings task reads files named `strings.xml`. Use Android context resources for labels in `ygram.xml`. Both settings lists must display normal labels without `LOC_ERR` and remain usable with a Telegram language pack.

Change one switch at a time. Verify the others stay unchanged, restart the app and check persistence. Repeat using another account where available. Restore the original preferences. Check phone masking during backgrounding and repeated navigation. Compare first-launch scrolling, frame timing and retained views with the alpha.4 baseline before accepting the build.

### Local verification for alpha.5

On the OnePlus 12 running Android 17, the first APK showed localization errors on the device despite passing resource checks. After the fix in `ad092e7c1`, the offline ARM64 debug build passed. The signature matched the previous beta and the in-place install matched the APK checksum. All 55 JVM tests passed. The app launched and stayed in the foreground without a detected crash. Android accessibility checks found all six switch labels and their initial values, the masked Settings subtitle and its reveal hint.

The device check did not reveal the number, place calls, send messages or exercise live channel and voice queues. Toggle persistence after process restart, first-launch chat swipes, accessibility interaction, animation smoothness and memory retention remain open.

## First-launch Chats regression

The owner reported an unresponsive swipe in the main Chats list on the first launch of alpha.3. The cause is unknown. Use the signed-in OnePlus 12 and keep app data intact. Record the build, launch type and pass or fail for each gesture. Do not capture private chats.

1. Install alpha.4 in place. On the first visit to Chats, before touching Profile or changing tabs, scroll the list vertically if it has enough rows. Verify the list follows the finger.
2. Partially drag a non-pinned test row sideways and release before the action threshold. Confirm the row tracks the drag and returns without changing state. With multiple folders, also check switching folders. Record unavailable cases separately.
3. Tap Profile, return to Chats and repeat. Check the standard long-press account menu. Repeat after a cold relaunch and after backgrounding the app.
4. If the failure only occurs immediately after signing in, repeat that case on a disposable test installation. Do not sign out of the primary phone or clear its data. A clean in-place update alone cannot establish the original cause.

## Phase 1A identity checks

The owner reported the Phase 0 smoke checklist passed on Android 14 x86_64 with a private beta based on d0d16bf00. This covers the initial login and recovery from a connectivity interruption. Individual notification transport and physical-device checks remain separate.

1. Upgrade the existing beta in place. Check that the account stays signed in, chat folders and preferences survive, and the launcher still says YGram Beta.
2. Check the YGram header with and without stories, in light and dark mode. Switch language and inspect the client name and version footer. References to the Telegram service should remain.
3. Compare icon previews with launcher aliases. Check circular and rounded-square launchers, themed icons on API 33+, and the small icon of an incoming notification. Restore the original selection.
4. On a disposable installation, check cold launch, the welcome animation, accessibility labels and page transitions. Preserve the signed-in beta on the primary phone.

### Local result for 0.1.0-alpha.1

The private Android 14 x86_64 build used the Phase 1A changes on top of d0d16bf00 and reused the two matching native libraries from Phase 0. The offline `assembleAfatDebug` build passed. The check `bash scripts/verify-branding.sh <apk>` rejected the previous APK and passed the updated one.

- The disposable emulator showed the YGram Beta launcher icon and the welcome screen in both themes. Android System UI briefly stopped responding during initial setup. A repeat cold launch and page navigation completed without a YGram crash or ANR.
- The signer matched the installed beta. An in-place update with `adb install -r` preserved the session and resumed the chat list. Android resolved the header, welcome, launcher, notification and version resources to the YGram overrides.
- Pending checks include physical ARM64 hardware, older Android versions, themed and alternate launcher icons, live notification appearance, screen readers, language packs and the full CI run. The new welcome and version copy is currently in English.
