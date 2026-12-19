# Changelog

## Public Alpha 1 · source only

- First [source prerelease](docs/ALPHA_1_SOURCE.md) based on private Alpha 12.3. Includes native settings, navigation, message tools, media workflows and experimental controls.
- No installable APK. The Material 3 prototype and Alpha 2 work are separate.

## 0.1.0-alpha.12.3 · Private regression build

- Stop dialog animation updates when restart removes the window.
- Enable hold and drag from custom left shortcuts and match mixed-case Settings queries.
- Improve bright-photo control contrast with Glass, clarify the spoiler warning and apply the timed photo switch immediately. Reserve experiment restart prompts for layout changes.

## 0.1.0-alpha.12.2 · Private candidate

- Gate Activity, Starred and timed group photos under Experimental. Keep Default and Saved available independently.
- Reconcile cached Activity with chat read state. Add local Read all activity and type icons. Skip unchanged list refreshes.
- Restore native profile backgrounds and improve photo controls in flat mode. Reduce background effects in YGram dialogs.
- Add an Android job fallback for timed deletion and automatically mark picker photos as spoilers when the timer applies. Deletion is best effort.
- Bound the Removed Users selection controls and allow deselecting all.
- Reuse complete WhatsApp pack conversions. Request the largest available Telegram photo in exports and separate skip reasons.

## 0.1.0-alpha.12.1 · Unreleased

- Keep the Material 3 prototype on its own feature branch. Restore Telegram controls in the baseline build.
- Find YGram Settings at the top of Chat Settings or through Settings search. The original controls share the same values.
- Open Message menu order as a Telegram settings page. Moving an action within the visible list no longer requests a scroll.

## 0.1.0-alpha.12 · Unreleased

- Keep folder badge digits white in light and dark themes. Darken the background when necessary.
- Refresh Saved polls on delivery and use the correct media type for paging.
- Choose the left shortcut from a checked list. The active shortcut stays visible in Chat Settings.
- Use a static empty Activity label. Include more chats is available from ⋮ when there are more eligible chats.
- Try Material 3 Expressive under Themes. This first pass covers shared switches, settings labels, sliders and filled buttons. Control haptics is separately searchable.

## 0.1.0-alpha.11.6.1 · Unreleased

- Fix a crash opening Message menu order on the OnePlus. Center the All caught up title below the duck.

## 0.1.0-alpha.11.6 · Superseded

- Reorder 26 Telegram and YGram message actions in Chat Settings. Reset restores the original per-message order.
- Match timestamp stars to the rounded navigation star. Show a compact camera above a separate Profile.
- Start Activity with unread events. Show Telegram’s animated duck after a completed empty scan.
- Match preview progress and copying to the full photo in cache. Hide editing on view-only previews.
- Add menu haptics and reduce restart and photo dialog dimming.

## 0.1.0-alpha.11.5 · Unreleased

- Reserve space on both sides of folder unread badges. Choose contrasting digits for the actual badge color.
- Prepare Saved categories from available local media totals before the first swipe. Keep the row in place while waiting for missing totals and remove the initial label cross-fade.

## 0.1.0-alpha.11.4 · Unreleased

- Keep category labels visible after turning off tags. Handle swipes from empty space and keep Activity results visible during a refresh.
- Align the Activity filter and Refresh actions. Use Telegram’s header menu for Starred categories and dismiss open menus when leaving a tab.
- Restore the bottom bar slider and use matching rounded outlines and fills for Starred and Saved.
- Give folder and media tags solid fills and visible outlines. Tap to change categories. Horizontal list swipes in tag mode switch bottom tabs.
- Use Telegram's ViewPagerFixed for Starred and Activity in strip mode. Let Saved and other category pages reach the last category before handing a forward swipe to Chats.

## 0.1.0-alpha.11.3 · Unreleased

- New layered blue Y for the default launcher, account badge, splash and welcome screen. The notification and Android themed icon use the solid silhouette.
- Vintage uses a solid white Y on deep blue. Aqua uses a frosted Y over teal and blue. Nox has a moonlit Y with stars placed around the mark. Existing launcher selections and Premium eligibility stay intact.

## 0.1.0-alpha.11.2 · Unreleased

- Store DEX uncompressed in local beta APKs and hash each translation key once during language setup. Larger beta download, less work at cold start.
- Add an opt-in non-debuggable beta comparison build. It retains the local development signer. See [startup measurements](docs/STARTUP.md).

## 0.1.0-alpha.11.1 · Unreleased

- Switch left shortcuts with a preview wheel. Selected Saved, Starred and Activity icons fill with the theme accent. Settings account changes get a subtle fade.
- Use solid Tab tags for folders and media strips. Swipe between Starred and Activity categories. Restore Saved title contrast after a theme change.
- Show local stars beside message times. Fix missing Starred plural text, compact the menu, debounce search and use inline progress indicators.
- Refresh stale sticker documents once. Offer a named first pack on the emoji confirmation screen.
- Group eligible bot destinations with Telegram avatars and subtitles. Tap or hold a row to select it.
- Record debug startup phase timings for the cold-launch investigation.

## 0.1.0-alpha.11 · Unreleased

- Open Activity from the Chats bell or choose Activity as the left shortcut. Filter recent cached mentions, replies and reactions by type, unread status or chat.
- Choose multiple destinations from a bot profile. Review chats and admin permissions, switch to a basic admin role or invite as a member of eligible groups. Telegram processes one chat at a time.
- Forward multiple eligible messages with the quick share sheet. Hide sender is initially selected. Both defaults can be changed in Chat Settings → Message menu.
- Tap a standalone GIF sticker to open the message menu and choose Add to Sticker Pack. The Saved Messages button now uses a pencil.
- Starred uses the same tab styling as Saved. Filter categories before grouping by chat, move a star with the native choice dialog or switch to View as messages to see older stars in one chat.

## 0.1.0-alpha.10.3 · Unreleased

- Send a GIF as a 🎥 sticker from the keyboard in one action. Tap a standalone sticker to choose one of your packs and edit the emoji before adding it.
- Keep folder selection and press feedback within the tags during reordering.
- Expand Advanced options in Export chat for sender and text filters and ZIP details.
- Reserve room below the Saved header for media tabs, hide Back at the bottom-tab root and restore the Telegram compose button. Filter Starred categories from the three-dot menu.

## 0.1.0-alpha.10.2 · Unreleased

- Choose WhatsApp or Business and edit the pack details in one dialog. Accepted parts advance automatically.
- Request timed photo deletion from group and channel photo previews. The timer starts on send confirmation. Deletion is best effort and recipients can retain copies.
- Hold a GIF in the keyboard to convert and send a single video sticker.
- Hide the folder strip background in tag mode. Keep Export chat visible in regular chat menus and explain blocked exports.
- Select removed users inline, review the count and confirm unbanning.
- Open Saved in Telegram’s View as Chats layout with the bottom bar. The Saved sidebar swipe defaults off. Browse Starred by content type and jump directly to originals.

## 0.1.0-alpha.10.1 · Unreleased

- Send a compatible sticker set to WhatsApp or WhatsApp Business from its pack menu. Choose the name and publisher before conversion.
- Remove a photo background on device, adjust the edge threshold and save a transparent PNG. Hold the editor pencil for a local photo or use the menu on an eligible received photo.
- Convert up to three seconds of a downloaded GIF to a video sticker. Confirm adding it to a shareable account pack and choose whether to send it.
- Request deletion of your own group or channel photo after a delay. The timer starts when confirmed. Deletion may run late or fail. Copies can remain.
- Tap folder tags to filter chats. Change the Saved sidebar swipe independently. Choose News where available, Saved or Starred for the left shortcut.
- Browse Saved and Starred by chat, keep Saved Posts available, and filter Starred by category.
- Filter exports by sender, text or caption. Select several removed users and confirm unbanning them together.

## 0.1.0-alpha.10 · Unreleased

- Read Saved Messages as a feed with the same bottom bar and shadow as Starred. Tap a post to open it in the chat, or use the pencil to write a new message.
- Switching accounts from Profile now reveals the new account in a circle, like Telegram’s day/night animation.
- Restart YGram from the Settings menu. Changes to Glass, Separate Profile and the left shortcut now ask before applying and restarting.

## 0.1.0-alpha.9.2 · Unreleased

- Restore the native shadow behind the Starred bottom bar. The list now fills the screen beneath the tabs, with enough room to scroll the last message above them.

## 0.1.0-alpha.9.1 · Unreleased

- Profile handles account swipes directly so opening or dismissing its account menu cannot remove the swipe handler.
- Keep the bottom bar visible when tapping or swiping to Starred and Saved. Reserve space for the final row and the message composer.
- Show “Nothing starred” once the local index is empty. An empty category offers guidance for returning to all stars.

## 0.1.0-alpha.9 · Unreleased

- Choose Default, Saved or Starred on the Bottom bar slider in Chat Settings. After restarting, tapping and swiping use the same page. The shortcut opens full-screen and Back returns to Chats.
- Account switching covers the bottom bar. With Separate Profile on, the selection shrinks and arcs between Settings and Profile as you drag. The standard layout keeps its original selection animation.
- Use Hide number now on your own profile after revealing the number. Call confirmation renders the name in bold.
- Sticker timestamps use a five-second inactivity deadline. A redraw or rebind of the same message no longer starts a fresh timer.
- Find Glass and blur effects in Browse Themes. Confirm a restart to turn it off and apply Dark Blue, or turn it back on. The separate preset is gone. Power-saving preferences remain independent.
- Starred Messages retains the current page during refresh. Hold a row to pin or unpin it. Up to five stars per account stay above other messages across all categories. A small ordinary star replaces the Premium animation.
- Startup skips unnecessary controller initialization for empty secondary slots. Actual launch-time improvement still needs measurement.
- Copy Photo now checks the private tools preference even when the viewer opens outside a chat. See the [privacy review](docs/PRIVACY_REVIEW.md).

## 0.1.0-alpha.8 · Unreleased

- Profile swipe eligibility is checked at touch time. A one-time hint explains switching with multiple accounts. A short fade covers the content while the account changes.
- Choose a separate circular Profile control and a left shortcut for Saved Messages or Starred Messages. Restart to apply these layout choices. The default keeps Telegram’s original layout.
- Group IDs use Telegram’s standard detail row. Your masked number follows the username in Settings and also hides on your profile. Call confirmation uses a compact alert.
- Hold an eligible still photo in the viewer to copy or open the existing editor when offered. Hold an eligible channel photo or link preview to open it through the viewer. Video, GIF and live photo controls stay unchanged.
- The Experimental section in Chat Settings controls private chat tools and photo expansion. Protected content remains excluded.
- Search Settings for YGram options. Shorter labels and supporting descriptions fit Telegram’s native cells. Sticker times fade after five seconds. Launcher previews use the inset Y foreground.
- Export defaults to the last seven local dates. On Android 10 and later the default destination is Downloads/YGram. A foreground notification offers progress and cancellation. Custom destinations remain available.

### What YGram adds to Telegram Android

The following guide covers the changes in this fork relative to its pinned Android base. Some features reuse Telegram controls that were previously reached through a different workflow.

| Area | What changes | Where to find it |
| --- | --- | --- |
| Accounts | Swipe up or down on Profile to cycle accounts in menu order. Keep the equivalent main section when possible. Tap and hold still opens Telegram’s account menu. | Bottom bar |
| Navigation | Choose a separate Profile circle and replace the left slot with a shortcut. Contacts remains in the Chats menu. | Chat Settings → Bottom bar |
| Appearance | Disable glass and switch to Dark Blue with a confirmed restart. | Browse Themes → Glass and blur effects |
| Profile privacy | Reveal your number for ten seconds on your device. Server privacy rules stay unchanged. | Privacy and Security → Hide my phone number |
| Identity | Copy a user, group or channel ID. Supergroups and channels use the signed Bot API form. | Profile details |
| Calls | Ask for confirmation before an outgoing voice or video call. | Privacy and Security → Ask before calling |
| Voice recording | Release the microphone into Telegram’s playable draft, then resume, discard or send. | Chat Settings → Review voice messages |
| Playback | Pause voice notes and non-floating round videos on leaving the app. Stop sequential voice playback separately. | Chat Settings → Pause in background and Stop voice autoplay |
| Message shortcuts | Send an eligible message or album to your own Saved Messages, select text, copy a downloaded photo or star the original. Choose which actions appear. | Chat Settings → Message menu |
| Personal organization | Keep references on this device, grouped by account. Hold a starred row to categorize it or pin it. Each account can pin five. Live previews require access to the original. Logout clears local stars. | Chats → ⋮ → Starred Messages |
| Photos | Expand still photo previews with a hold. Copy a downloaded image or use the viewer’s existing pencil action when the chat permits it. | Photo viewer and Chat Settings → Experimental |
| Message appearance | Show seconds in message times, change sticker size from 60% to 110%, reveal fading sticker times by touch and prevent accidental greeting sends. | Chat Settings |
| Downloads | See a percentage alongside transferred bytes where space allows. | Document and video message rows |
| Chat navigation | Hide the Stories strip or disable pull to the next unread channel independently. | Chat Settings |
| Export | Save accessible history as HTML and JSON in one ZIP with selectable media, size caps, date range and topic scope. The archive is unencrypted. | Chat → ⋮ → Export chat |
| Settings search | Find the new options by name. Nested actions lead to their parent settings row. | Settings → Search |
| App identity | Independent launcher, intro, version and notification branding. The separate beta package can coexist with Telegram. | Launcher and Settings |

## 0.1.0-alpha.7 · Unreleased

- Choose Glass and blur effects or apply the flat Classic Night Blue preset in Chat Settings.
- Skip contact and download initialization for empty secondary account slots during startup.
- Star eligible messages and find them beside Saved Messages in the Chats menu. Hold a row to organize it into a category. Stars are local to the signed-in account on this device and previews require connectivity.

## 0.1.0-alpha.6 · Unreleased

- With two or more accounts, swipe up or down on Profile to switch accounts. The avatar fades in place. The new account opens the equivalent main section when available.
- Tap a profile ID to copy it. Review a voice draft before sending. Pause voice and non-floating round video playback when leaving the app.
- Choose which of Save to Saved Messages, Select text and Copy photo appear in the message menu. Copy photo needs a downloaded photo and a destination that supports image paste.
- See download percentages on documents and videos. Change sticker size, fade sticker times and hide the chat list Stories strip in Chat Settings.
- Choose Export chat in a supported chat menu for HTML, JSON and selected media in an unencrypted ZIP. Local media only by default. Protected, secret, disappearing and paid content stays excluded. See [device checks and limitations](docs/TEST_HISTORY.md#phase-1c--oneplus-12).

## 0.1.0-alpha.5 · Unreleased

- Mask your number in Settings and tap to reveal it briefly. Confirm outgoing voice and video calls in Telegram's own dialog. Both switches are in Privacy and Security.
- Chat Settings now offers seconds in message times, disabling pull to the next channel, stopping after each voice message and disabling greeting sticker taps.
- Phone masking, call confirmation and disabling greeting sticker taps start enabled. Other new switches start off.

## 0.1.0-alpha.4 · Unreleased

- Restore Telegram's original Profile tab and account menu while investigating a reported first-launch swipe issue in the main Chats list. The experimental account switcher stays on its feature branch.

## 0.1.0-alpha.3 · Unreleased

- Render the welcome title with the same native bold font as the other intro pages.
- Match the welcome and Android splash logo proportions by animating the Y and badge together. The app name and beta package are unchanged.

## 0.1.0-alpha.2 · Unreleased

- Keep the splash artwork inside the Android splash mask.

## 0.1.0-alpha.1 · Unreleased

- Adds a two-tone Y mark, adaptive and themed launcher icons, and a matching notification silhouette.
- Updates the splash, welcome screen, chat header, icon previews and version text for the regular Android app.
- Keeps the beta application ID, local signing configuration, upstream protocol version and account storage.

## 0.0.1-dev · Unreleased

- Based on Telegram Android 13.4.6 (7421).
- Introduces YGram Beta identity, account separation, local configuration checks and development signing.
- Adds ARM64 compilation-only validation, checksummed artifacts, Windows launcher and engineering guides.
- The owner reported successful login and emulator smoke checks. Physical-device and extended background testing remain pending.
