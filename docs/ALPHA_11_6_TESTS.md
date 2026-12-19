# Alpha 11.6.1 · OnePlus checks

[Previous run](ALPHA_11_5_TESTS.md) · [Full navigation matrix](ALPHA_11_4_TESTS.md) · [Release review](ALPHA_11_4_REVIEW.md)

Use disposable messages for taps that can change read status, copy data or modify an account. Do not grant bot rights or send media as part of navigation testing.

| ID | Check | Expected |
| --- | --- | --- |
| N22 | Chat Settings → Message menu → Message menu order. Drag an action, use the single-step controls, close and reopen, then reset. | Order persists. Reset restores Telegram’s context-dependent order. No unsupported actions appear. |
| N23 | Compare two test messages, one with a link and one with an image, before and after reordering Reply, Copy, Save and Star. | Icons, labels and actions stay together. Hidden and restricted actions stay unavailable. Specialized actions can separate reorderable groups. |
| N24 | Star and unstar incoming and outgoing messages, including captions and edited text. Change theme. | Rounded star, correct timestamp color and spacing, no clipping or stale star after recycling. |
| N25 | Check Profile with the joined bar, then with Separate Profile after restart. Switch album or select stories if available. Restore the original layout. | Joined uses centered Add Post. Separated uses the camera over Profile. Album and selection actions retain text. |
| N26 | Open Activity from the bell and shortcut. Check empty and populated unread lists, refresh, Include more chats, switch categories on blank space. | Unread starts enabled. Only a completed local scan can display All caught up. Show all activity exposes read items. Errors offer retry. |
| N27 | Open a permitted static web preview twice, including a cold download. Hold, choose Copy Photo and paste into a private disposable draft without sending. Cancel a second hold. | Loading finishes. The correct full image is pasted. View-only previews omit Edit Photo. Protected, expiring and paid content remain restricted. |
| N28 | Open the restart alert, photo context menu, Activity and Starred menus in light and dark mode. Back out and reopen. | Single haptic if allowed by system settings. No repeated popup, flash, misplaced row or unintended tap on release. |
| N29 | Repeat N18–N21, plus [N01–N17](ALPHA_11_4_TESTS.md) with both tag states. | Tags switch on tap, outer navigation owns content swipes. With tags off, inner swipes follow the category strip. |

## Device evidence

11.6 (6ee75f8f8) installed with a matching checksum. Joined Profile showed centered Add a post. Separate Profile showed the camera aligned above the detached avatar. Reverted to joined after the check. Activity opened with the duck and Show all activity available. Its title was left aligned. Opening Message menu order crashed in BottomSheet.setAllowNestedScroll before the sheet created containerView. Use 11.6.1 for further tests.

The Activity scope is recent locally cached events. All caught up does not certify every server-side message has been read.
