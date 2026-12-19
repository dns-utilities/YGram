# Alpha 12.2 and 12.3 · Public Alpha 1 readiness

**Hold binary distribution.** The local beta is a private benchmark build. This run excludes the Material branch. Verify the exact distribution artifact separately under [Public alpha](PUBLIC_ALPHA.md).

## December 19 · engineering evidence

Private ARM64 AfatDebug with ygramLocalBenchmark. Source 9b3a2f7a7, test revision 28115bf22. Version 0.1.0-alpha.12.2, beta code 74219. SHA-256 `5A96F9DCCA57516CD3E8BAB70FDCF69E95515E9EEBD5A36BE4E87F7611F1BB65`.

| Check | Result |
| --- | --- |
| scripts/doctor.sh | Toolchain and submodule checks passed. Main workspace uses compilation-only inputs. Owner inputs stayed in the private build workspace. |
| scripts/test-jvm.ps1 | 107 passed, including experimental defaults and a synthetic 10,000-message archive with 20 attachments. |
| scripts/test-activity-cache.ps1 | Activity, reaction read-state collisions and Saved cache fixtures passed. |
| scripts/verify-ygram-ui.ps1 | Static checks passed for 26 message actions, 34 search entries and six launcher mappings. |
| Isolated probes | Nine read-state checks with a stub controller and ten cache checks with 50 synthetic stickers passed. A separate ZIP readback matched 10,000 JSON records, HTML escaping and 20 byte-identical payloads. No live Telegram or WhatsApp round trip. |
| Package | 31 build inputs matched. Signer matched 12.1. Branding, ARM64, non-debuggable manifest, ZIP integrity, 16 KB package alignment and all four native ELF alignments passed. No Material prototype hooks across nine DEX files. |
| Phone | OnePlus 12 on Android 17. In-place update verified against the exact 12.2 APK. One restart crash observed. |

### OnePlus run on 12.2

- **Blocker.** Changing Default back to Saved via Restart YGram crashed the main process. AlertDialog.animateDim attempted a window update after decor removal. Saved persisted on relaunch. The same two changes passed on the next attempt, so one clean run is insufficient. Repeat after the detach fix and check process continuity and exit history.
- **Startup and navigation.** Three force-stop cold launches reported 704, 380 and 326 ms to Android's first displayed activity. These exclude network readiness. After resetting frame counters, 15 tab taps produced 19 janky frames of 513, 21 ms p95. Twenty more taps produced 27 of 674, 22 ms p95. PSS went from 141,114 to 218,176 KB, settled at 188,492 KB and reached 228,021 KB after the second set. One activity during these loops. No leak conclusion.
- **Navigation.** Default reached Contacts. Saved, Starred and Activity each selected the expected left icon. Untagged category swipes worked including on empty space. With tags, taps changed categories and horizontal content swipes changed sections. Saved reached Polls without voting, the pencil opened the composer, and the title survived a theme change. Tested normal and separated Profile, the camera position, hold and vertical account switching. A drag starting on Saved did not act like one starting on Settings.
- **Appearance and settings.** Profile actions and photo controls visible in light and dark with Glass on and off. Glass over a bright photo needs stronger contrast. Checked timer selection without sending, message order title and menu switches, sticker sizes, timestamp and media toggles. Reordered Reply and Copy, reopened to confirm persistence and restored with Move up. Day and Night showed white folder badge digits for one and two digits. Saved search dismissed back to Chats within Saved. Stock Chat Settings and YGram Settings both allow faint content behind the scrolled header. No repeated switch trails seen. Lowercase settings search worked, mixed case missed. Experiment restart wording was misleading.
- **Activity.** Live mention cleared after the source chat was read. Opening Activity alone preserved the source unread count. Local Read all cleared a reply across refresh while preserving the source unread count. A reaction appeared under Show all only. No independent unread indicator was observed for it. Unread reactions remain unverified. Use a dedicated two-account fixture and verify each recipient before any live mention.
- **Other checks.** Starred a test reply and removed the star. Opened multi-forward and export options including advanced filters, then cancelled. No moderation, calls, live timed deletion, external transfers or real archive generation in this run.

### Alpha 12.3

Private ARM64 AfatDebug benchmark, code 74219. Source 47a232cfe including 6648b77ad. SHA-256 `9435DA13F8F15187569F6A59989850F6EF3E22D2E66391E4EEF2BD62B5B75BCA`. All seven changed inputs matched the build workspace. Signature matched 12.2. Branding, non-debuggable manifest and 16 KB ZIP alignment passed. Archive CRCs, all four native ELF alignments and absence of MaterialControls in nine DEX files also passed. The JVM, SQL and static UI checks passed again.

The native positive click starts a new task before dialog dismissal. The last dim frame can run after WindowManager removes the view. Cancel window animations and scheduled callbacks on detach, and check the decor before applying dim updates. The source guard failed on the previous implementation. The OnePlus 12 update preserved the original install date. The installed APK hash matched. The private source IDs above refer to local test history. The public snapshot consolidates the changes.

| OnePlus 12 · Android 17 | Observed on Alpha 12.3 |
| --- | --- |
| Restart race | 21 confirmed task restarts with one continuous main process. Five cycles repeated Default → Contacts → Settings → Contacts → Saved, varying prompt timing, theme and Glass. No new app crash or ANR in exit history. No fatal entry for the test process. Cancelling retained Saved. This is regression evidence, not proof that all timing variations are covered. |
| Experimental controls | Disabled and re-enabled Starred and Activity while each was the active shortcut. Both fell back to Default and disappeared from the chooser. The Activity bell followed its switch. Re-enabling restored the shortcut and the same Starred chat count. Timed photos changed without restart. |
| Navigation | Tested category swipes, blank space in Activity, tab tags, section retention and dragging from each selected custom shortcut. Activity Refresh and Include more chats returned to All caught up. Checked separated Profile, account swipes both ways and account menu. Returned to original account, Night, Glass off, tags off, combined Profile and Saved left shortcut. |
| Other | Mixed-case YGram search reached the correct settings row. Menu reorder persisted across reopening and Move up restored the original order. The same bright photo had visible controls in Day and Night with Glass on and off. Used a preview only. |
| Timing | Three force-stop launches reported 643, 331 and 340 ms. Three five-tap loops yielded 17 janky frames of 513 and 18 ms p95. Four more yielded 29 of 682 and 21 ms p95. No clear frame-rate win over 12.2. |
| Memory | PSS went from 142,682 to 219,946 KB and settled to 186,033 KB before reaching 226,151 KB in the second run. One activity in those loops. Four activities were reported after the earlier restart stress run. Check retention on a longer isolated run before drawing conclusions. |

See the [test queue](TEST_QUEUE.md) for release gaps.

### Open release gates

- Track follow-up builds separately. Repeat the restart race, experiment gates and navigation on the exact candidate.
- The private build uses a development certificate. Set the distribution identity, signing key, increased code, Firebase registration and update path before public distribution.
- Backup is enabled and the inherited agent includes saved login preferences. Review recovery and logout behavior. Full bot permissions still default on. Review safer public defaults.
- The job service requires BIND_JOB_SERVICE. Both export components are private. The sticker provider requires the WhatsApp read permission. Review retained pack data and test runtime behavior.
- A force-stop can delay timer work until relaunch. A spoiler hides a preview and does not ensure deletion. The fallback does not prove successful revocation. Keep this optional and never describe it as view-once.
- Read all operates on the scanned account snapshot. Local acknowledgements are bounded and cleared on logout. No server read request is sent. Repeat with live topics, edits and reactions.
- The earlier skipped export item cannot be identified retroactively. New reports distinguish excluded messages, unsupported types, unavailable files and size limits. Verify actual photo dimensions against Telegram's largest accessible size.

## Owner observations on Alpha 12.1

| IDs | Result and follow-up |
| --- | --- |
| U01–02 | Events appeared but stayed unread after opening the chat. Refresh flashed. Verify mentions, replies and reactions independently. Opening the feed alone must leave Telegram receipts untouched. |
| U03 | Closed-app deletion waited for reopening. White controls disappeared over the photo. Verify active, background, process death, offline, cancellation, loss of rights and reopened states against a second account. Never promise view-once. |
| U04 | Bulk addition worked with a reported exception for edit-members rights. Review actual rights and server rejection separately. No live admin actions by the agent. |
| U05 | Partial unban worked. Checkbox hit area, count, ripple and deselection need validation in a disposable group. No agent unban. |
| U06–07 | Calls worked. Light profile contrast failed. Stories deferred. Locked-device notification delivery remains a separate check. |
| U08–09 | Static and animated transfers succeeded. Check Back and repeat, changed pack, missing assets, different account and no owned packs. |
| U10–11 | 2,679 messages exported. A media run skipped one item for an unknown reason. Verify HTML, JSON and ZIP integrity, resolution, background and cancellation on synthetic data. |
| U12–14 | Owner accepted delivery, icons and haptics. Check dialog transitions in both themes. |
| U15 | Clean distribution install and same-key upgrade pending. Use a second device before broad distribution. |

## Candidate regression matrix

- Light and dark with Glass on and off. Inspect profile actions and header, photo caption, spoiler, timer, send controls and button contrast. Capture transitions, check rapid open/dismiss, larger text and RTL.
- Toggle each experiment and restart. Disabled shortcuts must fall back safely. Existing stars must return intact. Verify search destinations, original settings and account boundaries.
- Read all in Activity marks the current account’s scanned snapshot only. Verify new events on old messages, refresh, unread filtering, reopening, cached history, logout, topics and unavailable chats.
- [Navigation](ALPHA_11_4_TESTS.md) and [baseline tests](ALPHA_12_TESTS.md) with both tag modes, empty space, interrupted gestures, cold launches and every left shortcut. Repeat Saved polls, menu reorder and settings search.
- Run [feature regressions](ALPHA_11_TESTS.md), including media, forwarding and privacy checks. Use private fixtures. Record cold timings, frame pacing, retained memory, ANRs and crashes.
- Review signer, backup, sensitive data, permission boundaries and source correspondence. Keep logs, account data and APKs out of Git.
