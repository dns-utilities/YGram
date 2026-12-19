# Material 3 Expressive · first pass

**Settings → Themes → Material 3 Expressive** changes control styling on restart. The switch starts off. The separate **Control haptics** setting applies immediately. Read [N30–N38](ALPHA_12_TESTS.md) before extending the design.

## Decisions

| Element | Alpha 12 behavior |
| --- | --- |
| Color and typography | Use the current Telegram theme for light, dark and custom colors. Keep the system bold-font preference and Telegram’s bundled Roboto Medium via AndroidUtilities.bold(). No font download or new library. |
| Switches | Larger setting switches with outlined off tracks and growing thumbs. Preserve stock rendering for icon and overlay transitions. Keep text clear in both layout directions. |
| Sliders | Use wider tracks and vertical handles on message text size, bubble radius and stepped choices. Reuse existing drag math, accessibility actions and release callbacks. Keep playback timelines on their existing path. |
| Buttons | Give shared filled ButtonWithCounterView actions a pill shape. Keep explicit per-button radius overrides. |
| Feedback | Respect system feedback settings. Reuse click, toggle and step feedback with older Android fallbacks. Keep feedback out of drawing and binding. Control haptics covers the YGram menu, Profile swipe and opted-in controls. |
| Navigation | A checkmark identifies the active left shortcut. A selection takes effect on confirmed restart. The list uses Telegram’s bottom sheet, with no horizontal slider. |

## References

- [XGram Expressive](https://github.com/fahadalijaved/XGram/blob/bfa5941195fb956d616e69ae20e9d8e51c9df7a9/app/src/main/java/com/fahadali/xgram/appearance/XgramExpressive.java) and [XGram haptics](https://github.com/fahadalijaved/XGram/blob/bfa5941195fb956d616e69ae20e9d8e51c9df7a9/app/src/main/java/com/fahadali/xgram/XgramHaptics.java) informed the opt-in shared control design. YGram uses Telegram Android’s own Views.
- [Android haptic feedback](https://developer.android.com/develop/ui/views/haptics/haptic-feedback) and [Material sliders](https://m3.material.io/components/sliders/overview) guide the interaction choices.

## Next review

Check contrast and thumb travel at actual size on the OnePlus. Compare large text, RTL and TalkBack. Measure frame times and retained views when leaving Settings. Check the special switch renderers, transitions and one feedback pulse per committed action. Then decide whether to extend the style to dialog lists, chat composer, menus and navigation. This pass leaves screen layouts and message typography intact.
