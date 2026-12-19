# Alpha 11.5 · folder counts and first Saved swipe

[Full navigation matrix](ALPHA_11_4_TESTS.md) · [Public release review](ALPHA_11_4_REVIEW.md)

## Reproduce on the OnePlus

Start with a test account containing several Saved media types and at least three folders with unread counts. Record the original shortcut, theme, Profile layout, tag preference and selected folder. Avoid test actions that mark chats read. Restore the original settings.

| ID | Test | Expected |
| --- | --- | --- |
| N18 | With tags on, select a folder with one unread digit, then two. Check badges during a count change and when returning from the last folder. | Label, gap and badge fit inside one chip. Right inset is comparable to the left, digits are centered and readable in light and dark. All items are reachable. No clipped selected background. |
| N19 | After force-stop, launch into Chats and swipe right to Saved before opening it by any other route. Sample the header during the drag and at rest. Repeat with a slow drag and a quick swipe. | For cached categories the full set arrives together. No lone centered Chats label followed by a row of blank pills or overlapping captions. On cache miss the row reserves its space while waiting, with a 1.2 second fallback for missing callbacks. |
| N20 | Toggle Tab tags off while on a middle Saved category. Repeat N19 with tags off. Test a delayed count response, empty Saved and a second account with different media. | No missing controls or borrowed categories. Native counts replace the preview. A real category change may update the set. |
| N21 | Run N13–N17 in the [previous checklist](ALPHA_11_4_TESTS.md), including Activity from the bell and the shortcut. Verify search, three-dot placement, outside dismiss, Back, reopen, repeated selection and refresh. | No detached rows, stuck menus or unintended page changes. The selected filter persists across a menu reopen. Check actions only in disposable chats. |

## Baseline

On the installed 11.4 build, two cold launches reproduced the interim Chats-only header. The next sample showed the old caption across the new labels. The complete five-category strip settled around two seconds from the start of the capture. On the same light theme the trailing space on three fully visible badges measured about 8 physical pixels at 3× density. Measurements are from cropped header samples, not frame-timing benchmarks. No chat content or account identifiers are needed in reports.

## OnePlus results · installed Alpha 11.5

- N18 · Three fully visible numbered tags now measure 29 px of trailing space in light mode. Live count changes, dark mode and the last folder are pending.
- N19 · After upgrade and again after force-stop, sampled frames showed five categories together on arrival. The isolated Chats caption did not recur. Android reported 354 ms on the force-stop run.
- N20 · Tags off, another force-stop run reported 363 ms. Chats → Media → Files → Media → Chats kept Saved selected. Empty and stale accounts remain open.
- N21 · Opened and dismissed Saved and Starred overflow menus. Starred search handled Back from keyboard and then from search. Activity opened from the bell and exposed Show all activity after toggling Unread only. Refresh returned to the list. Swiping Chat Settings up and down left the three switch rows visible. Restored Saved and tags on.

Timing is Android activity launch time on one device. It excludes network completion. Screenshots sample individual frames.

## Automated checks

Use scripts/test-jvm.ps1, scripts/test-activity-cache.ps1 and scripts/verify-ygram-ui.ps1. The tests cover the account-bound in-memory hint, live count precedence, the actual SQLite query with synthetic data, and the folder layout wiring. Physical checks remain necessary.