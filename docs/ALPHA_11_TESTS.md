# Alpha 11 · OnePlus 12 test report

Start with the first row before tapping or holding Profile. Use two signed-in accounts where possible. Mark each line pass, fail or skip. For failures include the test ID, the action and what happened. Omit phone numbers, account names, tokens and chat contents.

## First launch

- [ ] **T26 / T01** Time the splash until Chats accepts input. Immediately scroll, partially swipe a chat row and cancel, switch folders, open a chat and swipe back.
- [ ] **T32 / T03** Before a manual switch, swipe up on Profile once, then down. Expect one switch each way, including wraparound. Dismiss from Recents and repeat. Record three relaunch times separately from the first launch.
- [ ] **T02 / T04 / T39** Tap Profile, then hold and dismiss the account picker. Test short and diagonal drags. Switch from Chats, Settings and the left shortcut. Check the correct account and section, a smooth reveal across the bottom bar and no stuck overlay. Repeat with separate Profile.

## Alpha 11 changes

- [ ] **T44** Long-press a GIF in the keyboard and send it as a sticker in a test chat. Expect one loading indicator and 🎥. Tap the sent sticker once. Expect the menu without selecting the message. Open Add to Sticker Pack, check your packs and emoji choice, then cancel. Check a normal pack sticker and long press too.
- [ ] **T48a / T38** Set Chat Settings → Bottom bar → Left shortcut to Saved. Restart. Check the pencil, header, Chats, Media, Files and Links. The root has no Back arrow or composer. Tap the pencil, type a draft, discard it and return. Verify Saved sidebar swipe off and on.
- [ ] **T48b / T30** Star two messages in one chat and a third elsewhere. Use Starred → hold a row → Move to category. Put the two from the same chat into different categories using View as messages. Reopen the menu after each selection. Only the active choice should be checked. Check the older star, Uncategorized, All and moving a star a second time. View as chats groups by source. View as messages shows individual stars.
- [ ] **T48c / T33a** Compare Saved and Starred with Glass on and off. Open and dismiss search and the menu. Rotate, enlarge text, scroll to the last item and cancel a partial tab swipe. Check strip alignment, title clearance, bottom shadow and no blink or jump to News. Starred media and search work on the current page. Try Older stars.
- [ ] **T49** Open the Chats bell and go Back. Scroll until Search takes its place, reverse, enter search, select a chat and check Archive. Only the visible control should respond. Try Activity as the left shortcut after restarting. Test tap, swipe and Back.
- [ ] **T49b** Check All, Mentions, Replies and Reactions against recent examples. Try Unread only, long-press a row to filter by chat and tap the chat filter to clear. Browsing should leave unread messages alone. Tap a result to open the original. Try Refresh, Include more chats, offline, empty results, deletion and switching accounts. No rows from the previous account should remain.
- [ ] **T50** Open a test bot profile → Add to Group or Channel → Choose multiple chats. Search and select two disposable destinations. Review the bot, names and rights with the checkmark. Try minimum admin and regular member modes. Channels should disappear for member mode. Cancel and verify no changes. Check the original one-chat flow.
- [ ] **T50 live · optional** Only with a trusted bot and disposable chats you control. Confirm the reviewed rights, check actual membership, skip an existing admin, try Stop, a permission failure and partial results. Remove test grants afterwards. Stopping cannot undo accepted requests.
- [ ] **T51** Select several ordinary messages in a chat and then a channel. Tap Forward. Dismiss the quick sheet and check selection remains. Reopen it, choose a private test destination and hold Send. Hide sender should be selected. Try Show sender, verify order and attribution, and try a single forward. In Chat Settings → Message menu toggle each forwarding setting separately. Check the original picker and restricted content.

Activity uses the local cache, initially up to 80 recent non-timed messages in each of 32 chats. Replies need the original outgoing message cached. Telegram may provide only recent reactors. Missing older results are expected.

## Navigation, privacy and appearance

- [ ] **T29 / T31** Tap a star and return without a flash. Pin five, reject a sixth, unpin and retry. Check restart, isolation between accounts, deleted or unavailable sources, offline retry, removal and “Nothing starred” on an empty account.
- [ ] **T33 / T40** Try Default or News where eligible, Saved, Starred and Activity. Test detached Profile, moving the slider and cancelling. Apply changes and check one restart prompt. Try Settings → ⋮ → Restart, cancel, then confirm. Check account and layout persistence.
- [ ] **T27 / T28** Toggle Glass in Themes. Check folders, bottom bar, QR controls, composer, viewer and menus after restart. Compare responsiveness, light and dark modes and repeated tab switches.
- [ ] **T12 / T25 / T35** Search for Activity, quick forward, hide sender, phone, call, voice, Glass, sticker and Message menu. Check destinations and toggle shortcuts independently. Verify large text, icons, TalkBack if available, restart and account changes.
- [ ] **T05–T07** Check user, basic group, supergroup and public/private channel IDs. Copy and compare privately. Group ID and Add Members must be separate.
- [ ] **T21 / T22** Check masked phone numbers in Settings and Profile. Reveal, hide immediately, wait ten seconds and leave the page in separate attempts. Check username alignment. Cancel both call prompts with a test contact. No call should start or show literal formatting marks.
- [ ] **T17** With Stories available, toggle Hide Stories and check spacing, search, Archive and folder gestures. Skip if unavailable.

## Messaging, media and export

- [ ] **T08 / T24** Record, review, resume and discard a voice note. Try locked recording. Check Stop after each voice message and disabled greeting taps. No unintended sends.
- [ ] **T09–T11 / T34** Save text and an album once, check order and account. Select a substring versus full Copy. Copy a downloaded photo, paste and discard. Hold a still preview to expand, then hold inside the viewer for Copy and Edit. Check cancellation, pinch, pan, GIFs and videos.
- [ ] **T13 / T14** Background voice and round video playback with pause enabled. Check music and PiP separately. Download a file and video, pause, retry and scroll away. Check progress stays on the correct row.
- [ ] **T15 / T16 / T23** Test sticker sizes at 60%, 100% and 110%. Check five-second timestamp fade and touch to restore. Verify ordinary timestamps, seconds on edited and album messages, and Disable pull to next channel.
- [ ] **T41 / T42** Open Add to WhatsApp, check app selection and editable pack details. Cancel or use a test pack for sequential imports. Try background removal, tolerance and export on a disposable photo.
- [ ] **T43** In a test group or channel, select a still photo and tap the timer in the preview caption bar. Try cancel, keep, 10s and 30s. Check another photo stays unchanged. Verify deletion from a second account, including after reopening offline or closed YGram. This local timer can run late or fail. Private view-once should remain unchanged.
- [ ] **T45** Hold and reorder folder tags. Check chip boundaries, solid backgrounds and the [two gesture modes](ALPHA_11_4_TESTS.md).
- [ ] **T18–T20 / T36 / T37 / T46** Export permitted test chats, groups, channels and topics. Check seven days, From/To, Downloads/YGram, custom path, ZIP name, HTML, JSON, media and size limits. Try Advanced sender and wildcard filters, then turn them off. Check background progress, cancel and zero-byte cleanup. Check private tools on/off. Protected, secret and expiring material must stay restricted.
- [ ] **T47** In a disposable group, open Removed Users. Long-press, select several, scroll, select all, deselect one and cancel with Back. Only confirm for intended test users. Unbanning should send no invitation.

## Send one report

    First launch and three relaunch times
    Passed IDs
    Failed IDs with steps and actual behavior
    Skipped IDs
    Glass on/off, left shortcut and separate Profile on/off
    Crashes, lag or unexpected account changes
