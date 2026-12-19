# Alpha 12 · morning checks

Use the verified Alpha 12 APK. **11.6 on the OnePlus still has the known order-sheet crash.** Check the version first. Record your shortcut, selected folder, tag setting and current theme. Restore them afterward.

## Alpha 12.1

- N39 · Open the first row in Chat Settings and find YGram Settings via search. Check grouping, status bar, Back, scrolling and large fonts. Change Show seconds and check the original row. Restore it there and verify both agree. Compare privacy and theme values without changing them.
- N40 · From either Message menu entry, open Message menu order. Verify the native title clears the status bar. Drag and reopen, move a visible action without jumping, restore the original order and return to the page that launched it.

## First pass

| ID | Steps | Expected |
| --- | --- | --- |
| N30 | Chat Settings → Message menu → Message menu order. Open twice. Drag Reply below Copy, close and reopen. Tap a middle row, move it up, then reset. | No crash or flash. The order persists until reset. On a test message the selected action corresponds to its icon and label. |
| N31 | Saved → Polls. Try a poll already in Saved, switch away and back, then repeat after search and cold launch. Try both strip styles. | Results arrive without switching accounts. No endless spinner, wrong chat or misplaced search action. Do not vote. |
| N32 | Check folder counts on light and dark themes. Tap between 1, 2 and 3 digit folders and scroll to the end. | White digits on both neutral and accent badges, including during transitions. No clipping. |
| N33 | Chat Settings → Bottom bar → Left shortcut. Tap the current row. Choose another, cancel the restart, then repeat and confirm. | Four choices and one checkmark. Cancel leaves the setting alone. Default follows Telegram. Saved, Starred and Activity each open the correct page. |
| N34 | Open Activity with no unread events and then with a pending mention. Open ⋮, Show all activity, Refresh and Include more chats when available. | Static All caught up only for an empty completed local scan. No duck or expansion button in the feed. Errors show retry. An explicit expansion checks another 32 chats. Blank-area swipes still work. |

## Material controls · feat/material-3-expressive only

| ID | Steps | Expected |
| --- | --- | --- |
| N35 | Find Material 3 Expressive in Settings search or Themes. Cancel once, then turn it on and confirm the restart. | Off by default. Colors, Glass, chat text size and wallpaper survive. New settings labels, switches, sliders and filled action buttons are visible. |
| N36 | Scroll slowly and fling past the new controls. Adjust text size and bubble radius. In Sticker size, try tap and drag. Restore previous values. | Thumb follows the finger, values persist, scrolling leaves no trails. No vibration on binding or reopening a page. |
| N37 | Turn Control haptics off and on. Compare a menu open, a toggle and slider steps. Test with Android touch feedback disabled when convenient. | No extra YGram haptics when either control is off. Telegram’s unrelated feedback may still apply. |
| N38 | Check light, dark, flat, Glass, large text and RTL. Disable Material and restart. | Text stays clear of controls. No clipped switch or button. Original controls return. |

## Before distribution

- Use a test account for empty Polls, more than 50 polls, older pages, revoked access and account isolation.
- Repeat [N22–N29](ALPHA_11_6_TESTS.md), especially full-resolution photo copying, timestamp stars, Profile, and dialog feedback.
- Run the [navigation matrix](ALPHA_11_4_TESTS.md) with the new selector. Include first Saved entry, nested scroll, three-dot positioning and rapid interrupted gestures.
- Keep [public release gates](ALPHA_11_4_REVIEW.md) open. This is a local ARM64 beta.
