# YGram changes to review during sync

Alpha 11 references the [XGram Activity implementation](https://github.com/fahadalijaved/XGram/tree/bfa5941195fb956d616e69ae20e9d8e51c9df7a9/app/src/main/java/com/fahadali/xgram/activity) and [bot picker](https://github.com/fahadalijaved/XGram/blob/bfa5941195fb956d616e69ae20e9d8e51c9df7a9/app/src/main/java/com/fahadali/xgram/chats/XgramAddBotController.java). YGram uses Telegram Android's storage queue, native message cells, rights objects and existing Telegram requests. Activity has no separate retention period or server backfill.

| Change | Integration points | Check |
| --- | --- | --- |
| Activity | DialogsActivity, MainTabsActivity, glass/GlassTabView, ThemeActivity, ProfileActivity, ui/ygram/ActivityFeed and MediaListFragment | Coordinate the bell with the collapsed search button. Check the native messages_v2 storage schema and message headers on each rebase. No secondary message store. |
| Starred and Saved | SharedMediaLayout, StarredMessagesActivity, MediaListFragment, SavedMessagesTab, StarRef | Share the pill factory, geometry and DialogCell binding. Filter before grouping. Keep ownership and protected-message checks when resolving originals. |
| Multi-chat bot review | ProfileActivity, ui/ygram/BotDestinations, MessagesController | Compare grantable rights with ChatRightsEditActivity. Restrict to eligible groups and channels. Existing channel admins and banned participants are skipped. Recheck each grant after confirmation. |
| Quick forwarding | ChatActivity.openForward and showFieldPanel, ShareAlert, ChatOptionsSheet, YGramOption, ProfileActivity | Keep normal forwarding protections, migrated dialog order and the single-message menu. Check selected sender visibility when reopening forward options. |
| Beta identity and signing | TMessagesProj_App/build.gradle, src/ygram manifest, main/debug resource overlays | Inspect merged label, providers, signing and both app IDs |
| Launcher and status icons | src/ygram manifest, main/res/drawable*, values-anydpi-v23, LauncherIconController | Match the six alias backgrounds to their settings previews. Verify notification silhouette, legacy, adaptive and themed launchers. Preserve premium gating. |
| Client name and artwork | LocaleController.getStringV2, IntroActivity, ygram_branding, app resource overlays | Keep the local app name, intro, chat header, splash and version footer when a language pack is active. Retain service names, license notices and protocol identifiers. |
| Device preferences | SharedConfig, YGramOption, ThemeActivity, PrivacySettingsActivity | Persist across restarts, keep out of non-YGram builds and map each row to one independent switch. Resolve ygram.xml labels via Android resources because Telegram indexes strings.xml only. |
| Phone visibility | SettingsActivity header and phone validation suggestion | Hide on pause and timeout. Check accessibility and username spacing. |
| Direct call confirmation | VoIPHelper, AlertsCreator, permission callbacks in ChatActivity, ProfileActivity and CallLogActivity | One confirmation before a new outgoing call. Check permission denial and account changes. |
| Chat behavior | ChatMessageCell.timeString, LocaleController, ChatActivity, MediaController | Check time widths, forum navigation, greeting sticker taps and mixed voice queues. |
| Flat appearance | ThemeActivity, YGramOption, LiteMode, AlertDialog, ItemOptions and PhotoViewer | Prefer native static sources. Preserve stored power preferences, accessibility and media redactions. |
| Account startup | ApplicationLoader | Warm contacts and downloads for the selected login and activated accounts. Keep authentication and push initialization intact. |
| Starred Messages | ChatActivity, DialogsActivity, Stars, StarRef, StarredMessagesActivity, UserConfig | Account-local references, live paged Telegram previews, logout clearing, cancellation and independent Saved Messages. |
| Profile swipe | MainTabsActivity, GlassTabView, ProfileAccountSwipe, AccountSwitch | Route swipes in the dedicated Profile tab. Test first launch and dismissal of the long-press menu. Never forward an old account fragment or dialog to the new account. Compare with the alpha.5 Chats handling. |
| Profile IDs | ProfileActivity, ProfileIds | Use signed Bot API IDs and a native detail row. Keep Add Members separate. |
| Draft and playback | ChatActivityEnterView, LaunchActivity, MediaController | Review and explicit send, paid and scheduled flows, background voice pause with music, casting and PiP exceptions. |
| Appearance and progress | ChatMessageCell, DialogsActivity, ChatOptionsSheet, ThemeActivity | Check sticker recycling, timestamps on hover, progress labels, header layout and persistence. |
| Message shortcuts | ChatActivity, MessageTools, ChatOptionsSheet | Preserve Telegram action eligibility. Forward only within the same account. Use provider URIs for photos. |
| Chat export | ChatActivity, ChatExport, ExportService, ExportDefaults, ChatArchive | Validate dates, MediaStore pending publication, SAF cleanup, foreground cancellation, notifications, current account and permission checks. |
| Settings discovery | ProfileActivity.SearchAdapter, ThemeActivity, PrivacySettingsActivity | Verify unique result IDs and destination fields with scripts/verify-ygram-ui.ps1. Check nested actions and large text. |
| Navigation options | MainTabsLayout, GlassTabView, MainTabsActivity, ThemeActivity | Test taps, swipes, Back and the composer after changing the slider. Check circular Profile separately with Settings and Calls. Keep the bar visible. Saved and Starred use TabFragmentDelegate with the native footer fade and scrollable list padding. |
| Sticker transfer | StickersAlert, LaunchActivity, ui/ygram/wa, AndroidManifest | Adapted XGram WebP, storage and provider code. Check the WhatsApp read permission, target package, bounded pack index, cancellation and file validation. |
| Cutout | PhotoViewer, Cutout | Telegram's existing ML Kit subject model. Local threshold preview and separate PNG. Preserve protected content gates and pencil tap. |
| GIF sticker | ContentPreviewViewer, EmojiView, ChatActivityEnterView, WebmEncoder, GifSticker | Convert directly from the GIF keyboard with file callbacks and cancel on chat pause. Upload a video sticker and deliver through the current composer. Do not create a pack. |
| Add to Sticker Pack | ChatMessageCell, ChatActivity, ContentPreviewViewer, StickerPackPicker | Keep packless sticker taps scoped to eligible messages. Load the current account’s own packs. Validate emoji and require the explicit Add action before changing a pack. |
| Photo deletion | PhotoViewer, CaptionPhotoViewer, ChatActivity, MediaController, SendMessagesHelper, PhotoTimer, UserConfig, MainTabsActivity | Explicit owner-only timer keyed by account, dialog and message. On resume restore timers for that account. Request deletion using Telegram's normal message controller. |
| Removed Users | ChatEditActivity, ChatUsersActivity, ManageChatUserCell, UnbanSelection | TYPE_BANNED maps to kicked peers. Keep TYPE_KICKED permission exceptions separate. Recheck rights and stop on failure. |
| Filters and categories | DialogsActivity, FilterTabsView, ScrollSlidingTextTabStrip, ThemeActivity, ProfileActivity, ExportFilter | Optional folder tags, Saved sidebar gesture and Settings search. Export criteria run before attachment work. Advanced options starts collapsed and ignores hidden values. Keep drag, selection and press feedback inside the tag. |
| Saved reader | SavedMessagesTab, MediaActivity, SharedMediaLayout, ChatActivity | Open the current account’s native Saved dialogs tab. Check search, dynamic media tabs, menu, pager insets, root-only back button suppression, compose button, sidebar preference and preloader cleanup. Starred categories use the action bar submenu. |
| Account transition | MainTabsActivity, AccountReveal, ThemeRevealView | Profile menu and swipes preserve section only. Check window coverage, cancellation, secure-window fallback and removal of the temporary image. |
| Layout restarts | SettingsActivity, ThemeActivity, SlideChooseView, RestartPrompt | Manual restart in Settings overflow. Only confirmation commits Glass, Separate Profile or left shortcut changes. Preserve other sliders' live callbacks. |
| Flat theme | ThemeActivity, GlassEngine, BlurredBackgroundDrawable, StrokeDrawable, QrGlass, QrShareView, RimPainter | Confirm restart, opaque folder strip and tab bar, QR controls, power saving and unchanged spoiler protection. |
| Sticker fade | ChatMessageCell, StickerTimer | Check the monotonic deadline on rebind, recycling, touch, hover and send completion. |
| Pins and previews | StarRef, Stars, StarredMessagesActivity | Five per owner across categories. Keep page-scoped previews in memory only, remove stale rows and check access on refresh. |
| Cold launch | ApplicationLoader, ConnectionsManager, YGramOption | Initialize all active accounts, the selected slot and slot zero for push. Test fresh login and network handoff. |
| Static photo holds | PhotoViewer, ChatActivity, MessageTools | Check eligibility, zoom and pan cancellation, native editor and content URI paste. Preserve moving media controls. |
| Account separation | ContactsController, res/xml/auth.xml, auth_menu.xml, sync_contacts.xml, account_type.xml | Verify sync and coexistence with Telegram |
| Intent icons | Shared AndroidManifest.xml | Intent filters inherit the installed app's icon |
| Credentials and ABI | gradle/ygram.gradle, TMessagesProj/build.gradle, BuildVars, regular app Firebase placeholder | Reject partial inputs, inspect APK ABI and check token delivery privately |
| Push privacy | BuildVars, GcmPushListenerService, PushListenerController | Logging defaults off. Keep tokens, decryption keys and payloads out of diagnostics even when enabled. |
| Build and QA | scripts, gradlew.bat, .github/workflows/validation.yml | Wrapper checksum, unit tests, signed ARM64 APK and digest |

## Sticker transfer source and boundaries

The four XgramWa files in ui/ygram/wa are adapted from [XGram at bfa5941195](https://github.com/fahadalijaved/XGram/tree/bfa5941195fb956d616e69ae20e9d8e51c9df7a9/app/src/main/java/com/fahadali/xgram/wastickers), retaining the GPL notices. PackExport uses Telegram's FileLoader, RLottieNative and AnimatedFileDrawable. The provider exposes a bounded, device-wide index of explicitly exported sticker packs to apps holding the WhatsApp sticker read permission. The target chooser controls the launch intent. Pack files remain available after account changes so WhatsApp can read them. No chats or contact lists are exported through this provider.

See the [WhatsApp Android sticker contract](https://github.com/WhatsApp/stickers/blob/main/Android/README.md) and [Telegram video sticker specifications](https://core.telegram.org/api/stickers). WhatsApp handles import consent for each part. Resume the queue only after acceptance or a positive whitelist check. GIF conversion is a separate Telegram action.

Keep the upstream protocol version fields separate from the YGram display version. Official-only passkeys and Firebase phone number verification are disabled per upstream's fork guidance. Standard Telegram login and FCM require owner testing. Standalone, Huawei and HockeyApp distributions remain outside the supported YGram target.

YGram preferences belong in existing Telegram screens. Alpha.5 stores device switches in mainconfig. These switches never change server-side privacy rules.
