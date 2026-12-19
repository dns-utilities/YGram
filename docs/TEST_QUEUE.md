# OnePlus test queue

**Current** · [Alpha 12.2 and 12.3 evidence](ALPHA_12_2_QA.md). The source snapshot excludes the private APK.

| ID | Release check |
| --- | --- |
| N41 | Passed on 12.3 across 21 restarts. With all experiments enabled, use the bottom bar shortcut picker to alternate Default and Saved. Confirm restart and repeat after visiting Contacts and Settings. Check the visible shortcut, PID and Android crash history each time. Cancel must keep the layout. |
| N42 | Passed on 12.3. Search for YGram in mixed case. Check timed photos applies without restart. Disable the active experimental tab and check fallback, hidden entry points and restoration after re-enabling. |
| N43 | Selected-tab dragging and both tag modes passed. Repeat interrupted edge gestures. Check hold and slide from Saved, Starred and Activity. Test empty space, edge swipes, reversing in flight and both tag modes. Confirm Chats and Profile retain their own menus. |
| N44 | Bright preview passed across four combinations. Group timer, large text, RTL and a second phone remain pending. Verify a bright test photo over Glass and solid backgrounds, light and dark. Inspect caption, timer and editing controls. Test with large fonts, RTL and a second device before signing off. |
| U01–03 | Confirm unread reactions with an independent unread indicator. Recheck topics. Verify timer revocation from a second account after backgrounding and loss of connectivity. |
| U04–15 | Use disposable moderation fixtures with owner approval. Cover Stories, transfer retry, real export integrity, clean install and update on the signed distribution artifact. |

**Alpha 12.1** · [N39–N40](ALPHA_12_TESTS.md#alpha-121). Material controls are absent from this build. On Alpha 12, T12 Saved poll results survived a tab round trip without voting. T16 showed the static caught-up state. T19 opened three times with a misplaced title. T20 drag persisted but Move up jumped. Reset was used. On 12.1 the native title cleared the status bar, Back returned to the same scroll position, drag persisted and Move up stayed in place. Reset completed. N39 shared Show seconds passed both directions and was restored. Search, large fonts, RTL, dark mode and fresh T12/T16 regression checks remain open.

**Continue with [Alpha 12 · N30–N34](ALPHA_12_TESTS.md)** · Check the installed version first. Run menu ordering and Saved polls. Reserve N35–N38 for feat/material-3-expressive.

**Repeat [N22–N29](ALPHA_11_6_TESTS.md)** · Message order, timestamp, Profile camera, Activity, previews and menus. See [N18–N21 results](ALPHA_11_5_TESTS.md).

**Continue with N13–N17** · [Alpha 11.4 navigation checks and remaining tests](ALPHA_11_4_TESTS.md). Navigation blocks release. The owner passed the splash, Profile switcher and app artwork on 11.3. Earlier checks below remain useful for regression testing.

## Alpha 11.3 · icon acceptance

- T12a · Chat Settings → App Icon. Check Default (layered blue), Vintage (solid), Aqua (frosted teal-blue), Nox (starry) and the Premium/Turbo colorways. Compare each preview with the change bulletin and launcher. Verify existing selections survive the update.
- T12b · Switch to Default and relaunch from Home. Check one launcher entry, no clipping, a centered blue splash and a clean solid notification Y. Check monochrome with themed icons enabled on a supported launcher. Recheck T26 first swipe.
- T12c · On a separate fresh installation, check the welcome badge matches the splash. Test a non-Premium account separately. No sign-out is needed on the primary phone.

## Alpha 11 owner report

Passed initial Chats gestures, both directions on Profile, hold-to-switch, section retention, Saved layout, Starred category filtering and quick forwarding. Keep these as regression checks. Alpha 11.2 improved the [cold-start measurement](STARTUP.md). Recheck the first gesture after navigation changes. T44 failed once before an account switch. Activity feedback is pending.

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
| T33 / T49 | Pick Default, Saved, Starred and Activity with the slider. Cancel one restart, then confirm another. Tap and swipe each tab and try cancelling partial swipes. | Only the fill changes. Tags use tap-to-select and bottom navigation swipes. With tags off, swipe through categories before moving to Chats at the last one. |
| T50 | Test bot profile → Add to Group or Channel → Choose multiple chats. Select by tap and hold, search and review. Cancel. | Avatars, subtitles and eligible channel/group sections. Rights and selection agree. No changes on cancel. |

## Awaiting fixtures or feedback

- [ ] T49b Activity correctness and account isolation, including unread and cached-history behavior.
- [ ] T50 live grants, Stop and partial failures, only with trusted bots in disposable chats.
- [ ] T47 Removed Users in a disposable group. T17 Hide Stories when available.
- [ ] T43 closed-app timer and revocation check with a second account.
- [ ] T27 frame pacing and retained memory. No leak diagnosis from launch duration alone.

For full coverage see [T01–T51](ALPHA_11_TESTS.md). Report passed IDs, skipped IDs and failures with the action and observed result. Redact private data.
