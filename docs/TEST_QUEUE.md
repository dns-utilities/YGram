# OnePlus test queue

## Alpha 11 owner report

Passed initial Chats gestures, both directions on Profile, hold-to-switch, section retention, Saved layout, Starred category filtering and quick forwarding. Keep these as regression checks. Alpha 11.2 improved the [cold-start measurement](STARTUP.md). Confirm how soon Chats accepts the first gesture. T44 failed once before an account switch. Activity feedback is pending.

## Alpha 11.1 and 11.2 · retest

| ID | Check | Expected |
| --- | --- | --- |
| T26 | Record the first frame and when Chats responds after a force-stop. Repeat a normal relaunch separately. | No long blank screen. Compare with [timings](STARTUP.md). |
| T39 | Switch from Settings and Chats, then interrupt a switch. | Subtle fade on Settings. Chats keeps the original reveal. No stuck overlay. |
| T44 | Before switching accounts, send a GIF sticker to a test chat, tap it and add it to an owned pack. Try a test account without regular packs. | Emoji prompt. The empty account offers Create with a readable pack name. Cancel changes nothing. Never use private content for this test. |
| T45 | Toggle Tab tags in Chat Settings. Scroll a busy folder list. Inspect Saved, Starred, Activity and shared media. | Solid buttons with readable text. No tinted bar between tags. Off restores Telegram's strip. |
| T48a | Switch light/dark while Saved is selected. Leave and return. | Title stays readable without restarting. Check pencil and loading feedback. |
| T48b | Star, unstar, then remove from Starred and return to the original. Check edited, long, album and media messages. | Small timestamp star with no overlap or leftover marker. |
| T48c | Select Media, Files, Links and View as messages. Open and close search and the category menu rapidly. | No LOC_ERR, overwide menu or flashing results. Only the active category is checked. |
| T33 / T49 | Pick Default, Saved, Starred and Activity with the wheel. Cancel one restart, then confirm another. Tap and swipe each tab and try cancelling partial swipes. | Correct preview, accent fill on selection, correct account and destination. Swipes inside categories stay there. From the first page the outer pager can return to Chats. |
| T50 | Test bot profile → Add to Group or Channel → Choose multiple chats. Select by tap and hold, search and review. Cancel. | Avatars, subtitles and eligible channel/group sections. Rights and selection agree. No changes on cancel. |

## Awaiting fixtures or feedback

- [ ] T49b Activity correctness and account isolation, including unread and cached-history behavior.
- [ ] T50 live grants, Stop and partial failures, only with trusted bots in disposable chats.
- [ ] T47 Removed Users in a disposable group. T17 Hide Stories when available.
- [ ] T43 closed-app timer and revocation check with a second account.
- [ ] T27 frame pacing and retained memory. No leak diagnosis from launch duration alone.

For full coverage see [T01–T51](ALPHA_11_TESTS.md). Report passed IDs, skipped IDs and failures with the action and observed result. Redact private data.
