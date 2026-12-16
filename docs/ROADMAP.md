# Roadmap

| Milestone | Scope |
| --- | --- |
| 0 · 0.0.1-dev | Independent beta identity, repeatable build, CI, QA and upstream maintenance |
| 1A · 0.1.0-alpha.1–3 | YGram client identity, launcher icons, splash, onboarding and in-app branding |
| 1A · 0.1.0-alpha.4 | Verify first-launch Chats gestures and in-place updates on ARM64 with standard Telegram tabs |
| 1B · 0.1.0-alpha.5 | Six device preferences inside Privacy and Security and Chat Settings. Validate against the OnePlus baseline. |
| 1C · 0.1.0-alpha.6 | Combined test build for Profile swipes, IDs, voice and media behavior, menu actions, chat appearance and export. Device acceptance pending. |
| 2 · 0.2.0-beta | Optional customization and everyday quality-of-life changes |
| 3 | Original workflows for power users, utility bots and productivity |
| 4 · 1.0.0 | Owner-approved public stable release after release and regression gates |

## First wave

Keep the owner's feature numbers stable. Check off work only after the relevant [tests](TESTING.md) pass. Keep each change independently reversible and use existing Telegram surfaces.

- [ ] **Device acceptance for alpha.5** — #01 tap to reveal the masked phone number, #03 confirm calls, #05 message seconds, #15 stop next-channel pulls, #17 stop voice autoplay and #18 disable greeting sticker taps. These are implemented and awaiting device checks.
The alpha.6 implementation covers the following items. Keep the boxes open until the [OnePlus checks](TESTING.md#phase-1c--oneplus-12) pass.

- [ ] **First major feature — Profile account switcher.** Compare cold-start Chats gestures with the parked `feat/profile-account-swipe` experiment. Restrict vertical swipes to the avatar, preserve tap and hold, handle cancellation and keep the equivalent section on the destination account without carrying over any previous account data. Test one, two and three accounts, both directions and interrupted gestures. Keep this separate from changes to Stories.
- [ ] **#02 Profile IDs.** Copyable IDs above Username for users, alongside Add Members for groups, above Invite Link for channels, and above Channel Settings for private channels. Check permissions, missing rows, narrow screens and large fonts before choosing a fallback.
- [ ] **#09 Voice send confirmation.** Keep a playable draft until confirmed. Cover locked recording, cancellation, scheduling and chat changes.
- [ ] **#54 Media left playing.** Reproduce the reported close/background case by media type. Apply a narrow fix that preserves deliberate music playback, calls and picture-in-picture. Avoid a blanket stop on pause.
- [ ] **#71 Download progress.** Use Telegram's existing progress indicators and download observers. Verify cancellation, retries, recycled rows and account changes.
- [ ] **#14 Native message menu.** Offer #10 Save to Saved Messages, #11 Copy Photo and Select text for eligible content. Preserve existing actions, animations, glass styling and protected-content checks. Add the Bookmark shortcut when Bookmarks ships.
- [ ] **Sticker controls.** Check #21 size with preview and #24 timestamps that fade while idle and return on touch, hover or accessibility focus without stealing taps.
- [ ] **#25 Hide Stories.** A reversible button or switch. Compare search, header height, folders, archived chats and scrolling with the original layout.
- [ ] **Final first-wave item — Export chat.** Put Export chat at the bottom of the chat overflow menu. Follow [XGram's flow](https://github.com/fahadalijaved/XGram/blob/main/app/src/main/java/com/fahadali/xgram/export/XgramExport.java) and [Telegram Desktop](https://telegram.org/blog/export-and-more). Offer date range, chat or topic scope, media types and size limits. Produce local HTML and JSON in a ZIP using bounded memory, progress and cancellation. Require explicit user selection and destination. Exclude restricted, secret, disappearing and view-once content. Clean up incomplete files on cancellation or account change. Test with synthetic data. Review licensing before reusing source.

## Later backlog

- **Required Activity inbox.** A bell beside the three-dot menu opens mentions, replies and reactions for the current account. No navigation tab. Scope filters, storage and sync separately.
- **Bookmarks.** Local references to accessible messages with a native message-menu shortcut. Respect deletion and access changes.
- **XGram follow-ups.** Review [Find and delete](https://github.com/fahadalijaved/XGram/blob/main/app/src/main/java/com/fahadali/xgram/chats/XgramFindDelete.java), sections and bot bulk actions soon. Confirm what sections and bot operations should cover before implementation. Preview scope and counts, enforce permissions and confirm destructive actions.
- **Plus Messenger.** #68 select all chats within a folder in Telegram's existing menu and #70 a member's messages and media in the group.
- **Productivity.** #43–47 calculator, unit, timezone and currency conversion and comma after mentions. #13 repeat and #16 hide keyboard on scroll remain deferred.
- **Premium and translation.** Use existing account entitlements now. Review remaining native capabilities later. No access bypasses.
- **Privacy review.** Ghost mode remains a research topic only. Preserve read, typing and online status, content expiry and sponsored messages under [Telegram's API terms](https://core.telegram.org/api/terms).
- **Open decisions.** #49 admin shortcuts undecided, #53 seek duration unselected, #56 already supported. Part 3 exploration is deferred. Other declined options stay out.
