# Phase 3 · features for selection

Research only, December 18, 2026. These are design references. No new SDKs or external services are proposed. Effort is relative to the current Android fork. Keep existing user decisions and check for upstream equivalents before implementing.

## Recommended first pass

| ID | Idea and reference | Where it belongs in YGram | Effort and risk |
| --- | --- | --- | --- |
| P3-01 | [Kotatogram Desktop](https://github.com/kotatogram/kotatogram-desktop/releases) lets a date jump include a time. | Offer “Set time” after selecting a day in chat search. Reuse ChatActivity.jumpToDate. Keep the current day-only default. | Small. Test time zones, daylight saving, topics and sparse history. |
| P3-02 | [Nekogram](https://nekogram.app/) offers folder icons. | Use a folder's configured emoji beside its name on both strip and tag styles. Offer a preview in folder editing. | Small. Preserve unread badges, narrow widths and RTL. Avoid a second icon database. |
| P3-03 | [Cherrygram](https://play.google.com/store/apps/details?id=uz.unnarsx.cherrygram) offers configurable double taps. | Let the existing double-tap action toggle a local star. Keep Telegram's quick reaction as the default. | Medium. Avoid accidental reactions and duplicate star events. Keep the long-press menu accessible. |

## More options

| ID | Reference | Proposed Android adaptation | Trade-off |
| --- | --- | --- | --- |
| P3-04 | [Telegram Desktop](https://github.com/telegramdesktop/tdesktop/wiki/Keyboard-Shortcuts) quick chat switching | Add an optional recent-chat switcher to the existing search surface, with Ctrl+Tab for a connected keyboard. | Medium. Avoid new edge gestures. Respect archived and locked content. |
| P3-05 | [Unigram](https://github.com/TelegramMessenger/Unigram/blob/develop/Documentation/Shortcuts.md) folder and search shortcuts | For tablets, DeX or hardware keyboards, support Ctrl+1…8 for folders and Ctrl+F within a chat. | Small to medium. Do not consume editing shortcuts from an active composer. |
| P3-06 | [Cherrygram lineage](https://github.com/decoder-dev/tg) per-file cache removal | Add “Remove download” for an eligible cached document, retaining the original message. | Medium. Check shared references, offline copies, active uploads and user-owned Downloads before enabling. |
| P3-07 | [Cherrygram lineage](https://github.com/decoder-dev/tg) jump to the start of a chat | Add “First available message” alongside the calendar in chat search. | Medium. Use bounded history queries and keep topic boundaries. |
| P3-08 | [Nekogram](https://nekogram.app/) reduced chat color | Add a previewed option for quieter chat accents within Themes. | Medium. Preserve contrast, sender identification and accessibility. Prototype during Material 3 design. |

My first choice is P3-01. It adds precision without changing any gesture. P3-02 pairs well with the new tab treatment. P3-03 needs gesture testing after T48 and T49.

## Separate decisions

T52 multiple bots, custom deletion, sections, Premium entitlements and translation remain in the [backlog](BACKLOG.md). No read-receipt suppression, hidden account automation, Premium bypass or external chat analysis. Review licensing and attribution at the source revision if importing code or assets.
