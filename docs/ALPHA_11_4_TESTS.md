# Alpha 11.4 · OnePlus acceptance

The Alpha 11.3 report passed the launcher artwork, splash, cold start and Profile account switcher. Keep those as quick regression checks. Navigation is a release blocker until the owner signs off.

## Resume here

**Installed on OnePlus 12** · 36fc5a0c2. This is an intermediate Alpha 11.4 build. The later APK (bc2b2bc7c) carries the same version label. Compare hashes before testing. Do not clear app data.

- Reproduced the 11.3 duplicated text and switches. Scrolled up and down past the restored slider on the first 11.4 build. The echo did not recur. Also inspected the area in light mode with Glass enabled.
- Reproduced blank labels after switching tags off on Saved and Starred, and dead swipes from empty Activity content. On 36fc5a0c2, Saved and Starred kept the selected Media tab when changing back to strip mode. Moved across Chats, Media, Files and Links. The tab and counts changed together. Starred search opened, Back dismissed the keyboard then search, and the old overflow opened.
- On 36fc5a0c2, Activity traversed All → Mentions → Replies → Reactions → Chats and back. A short drag stayed on Mentions. A swipe on Include more chats changed pages, and the reverse swipe from blank space returned. A single expansion kept the footer at the same settled position. These are observations at rest, not a frame-by-frame animation test.
- Tags on, list swipes moved between the shortcut and Chats and returned to the selected category for all three shortcuts. The standalone Activity bell, Back, filter and Refresh were also exercised in an earlier build. Default / Contacts layout appeared. A left swipe on Chats in the default layout stayed on Chats with Change Folder selected. Verify that behavior separately with folders available. No folder reorder was performed.
- Across the test builds, changed and restored all 22 YGram boolean preferences. Checked state only. No real calls, messages, exports, bot grants, content copying or account changes were part of this pass. The final layout was Saved, separate Profile, tags off, Saved sidebar off and dark flat mode. Sticker size was inspected at 80%.
- **Pending** · changes after 36fc5a0c2 include menu anchoring, Activity filtering and retry, gesture cancellation and Starred preview safeguards. All require a fresh on-device pass.

## First five checks on the next APK

| ID | Action | Pass condition |
| --- | --- | --- |
| N13 | In Chat Settings, scroll slowly then fling both ways past Bottom bar. Repeat in light Glass and dark flat mode. Turn tags on, visit a middle category, turn them off and return without restarting. | No duplicate text, switches or dividers. Strip, labels and selection are fully visible immediately. |
| N14 | In Activity, use the bell and the bottom shortcut. Open ⋮ by tap and long press. Choose Unread only, reopen, choose Show all activity, then Refresh. Try Back, outside tap and switching bottom tabs with the menu open. | Filter and Refresh share an icon column. The menu stays attached to the header and closes cleanly. No menu survives leaving the screen. |
| N15 | In Starred, open ⋮ in each tab, switch view, select and reselect a category, search then close search. In Saved, check Chats ⋮ and Media ⋮. Try Back and a rapid double tap. | Same anchored Telegram menu. One checked category, no stale checks after long press. Saved offers only its native actions for the active category. No background tab changes while the menu is open. |
| N16 | In Activity, swipe from a blank area and across Include more chats. Refresh then tap Include more chats during loading. Repeat with no matches, with results and with a simulated read failure on a disposable fixture. | One queued expansion. No repeated footer collapse. Existing eligible results survive a failed refresh. Retry works. With tags on only the bottom navigation moves. |
| N17 | Test immediately beneath Saved’s strip, including with an active player. Reverse a slow drag at the first boundary. In Starred, change from grouped Chats or an older page to Media. Tap during movement using disposable fixture chats. | No dead band. The indicator settles. No wrong source opens. Incompatible results never appear under a new heading. Incoming updates continue after reversal. |

## Full navigation pass

In Chat Settings, find **Tab tags** and **Bottom bar**. Pick Saved, Starred and Activity in turn. Each shortcut replaces the left slot, so test one at a time. Use a populated account and note which categories Telegram actually offers. Swipe over list content unless a step mentions the strip.

| ID | Action | Pass condition |
| --- | --- | --- |
| N01 | Move the restored slider through Default or News, Saved, Starred and Activity. Release, cancel, then apply. | No wheel. Cancel preserves the previous choice. Confirm shows one restart prompt and restores the chosen shortcut. |
| N02 | With tags on, tap first → last → middle in Chats folders, Saved, Starred and Activity. Tap the active tag again. | Exactly one selected pill. Rounded outline, solid fill and space on each side. No flash across intervening categories or accidental page changes. |
| N03 | Still on tags, swipe from each left shortcut toward Chats while on the first, middle and last category. Swipe back. Also move Chats → Settings and back. | Only bottom navigation changes. No inner page follows the finger. No unexpected News page. |
| N04 | Scroll the labels in a crowded tag row. Scroll the list vertically under it. Reorder a chat folder by holding it. | A drag on labels reveals more labels without selecting another category. No text shows through buttons or escapes the selection outline. |
| N05 | Turn tags off. In Saved and Starred, swipe through Chats, Media, Files and Links and back, wherever available. In Activity try All, Mentions, Replies and Reactions. Try Chats folders as well. | Adjacent pages follow the finger at full width. The indicator and list agree at rest. One gesture moves one page. |
| N06 | In normal mode, from the final category swipe left toward Chats. Return to the shortcut. Try an outward swipe on the first category. | Only an available outer destination opens. The first category never jumps past the next inner category. No wraparound. |
| N07 | Drag a quarter width slowly, pause and release. Reverse mid-drag. Flick, tap a distant tab, then interrupt. Try a vertical scroll at a slight angle. | Short drags settle back. No stuck highlight, dead taps, empty flash, diagonal jump or double transition. |
| N08 | Try search, the three-dot menu, Saved selection mode, media pinch and Back. Open Activity via the Chats bell. | Controls stay usable. No surprise bottom-tab navigation while searching or selecting. Standalone Activity has no bottom bar. |
| N09 | Inspect Starred and Saved after switching theme, rotating, increasing text size and toggling Glass. Try an empty category and a loaded category. | Title, count, tabs, first row and footer clear each other. Search and menu fit. Last row remains reachable above the bottom bar. |
| N10 | Slowly move between the left slot and Chats. Compare the outline and selected star and bookmark. Repeat in light and dark mode. | Color and fill change without altering corners, size or position. Activity bell and Profile still work. |
| N11 | Return to each category and open a row after a completed and a canceled swipe. Try an older Starred page, category filters and Activity Unread only. | Opens the correct original, preserves account boundaries and never shows another filter's row. |
| N12 | Repeat 10–20 transitions, background and reopen. Check the first Chats swipe and Profile hold/up/down. | No progressive slowdown, stale content, frozen screen or loss of the bottom bar. |

## Still open from earlier batches

- T44 · Test GIF sticker pack addition before any account switch, emoji and the first-pack Create flow with non-private test content.
- T48 · Check timestamp stars, removal, source jumps, five pins, filters and Saved pencil. Verify search and overflow after changing appearance.
- T49 · Validate bell/search handoff, mentions, replies, reactions, read state, chat filtering, offline handling and isolation across two accounts.
- T50 · Inspect multi-chat bot picker, avatars, sections and rights. Cancel before granting anything. Live permissions and T47 bulk unban require disposable fixtures.
- T17, T27, T43 · Stories when available, frame pacing and retained memory, and best-effort photo deletion with a second account. A stopped or offline app may miss the timer.
- Second phone · Fresh install, upgrade, push, notification silhouette, launcher masks and welcome. Keep the signed-in primary installation intact.

[Full T01–T51 checklist](ALPHA_11_TESTS.md) · [Earlier prerequisites](TEST_QUEUE.md) · [Next options](NEXT.md)

Report passed, failed and skipped IDs. For a failure include the shortcut, tag setting, starting category, direction, expected result and observed result. Redact messages and account identifiers from any recording.
