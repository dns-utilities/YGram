# YGram changes to review during sync

| Change | Integration points | Check |
| --- | --- | --- |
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
| Profile swipe | MainTabsActivity, GlassTabView, ProfileAccountSwipe, AccountSwitch | Keep the listener on Profile only. Never forward an old account fragment or dialog to the new account. Compare with the alpha.5 Chats handling. |
| Profile IDs | ProfileActivity, ProfileIds | Use signed Bot API IDs. Keep Add Members clickable and test the fallback when it is unavailable. |
| Draft and playback | ChatActivityEnterView, LaunchActivity, MediaController | Review and explicit send, paid and scheduled flows, background voice pause with music, casting and PiP exceptions. |
| Appearance and progress | ChatMessageCell, DialogsActivity, ChatOptionsSheet, ThemeActivity | Check sticker recycling, timestamps on hover, progress labels, header layout and persistence. |
| Message shortcuts | ChatActivity, MessageTools, ChatOptionsSheet | Preserve Telegram action eligibility. Forward only within the same account. Use provider URIs for photos. |
| Chat export | ChatActivity, ChatExport, ChatArchive | Date and topic scope, selected media, system document picker, account and permission checks, paged history, ZIP integrity and cleanup. |
| Account separation | ContactsController, res/xml/auth.xml, auth_menu.xml, sync_contacts.xml, account_type.xml | Verify sync and coexistence with Telegram |
| Intent icons | Shared AndroidManifest.xml | Intent filters inherit the installed app's icon |
| Credentials and ABI | gradle/ygram.gradle, TMessagesProj/build.gradle, BuildVars, regular app Firebase placeholder | Reject partial inputs, inspect APK ABI and check token delivery privately |
| Push privacy | BuildVars, GcmPushListenerService, PushListenerController | Logging defaults off. Keep tokens, decryption keys and payloads out of diagnostics even when enabled. |
| Build and QA | scripts, gradlew.bat, .github/workflows/validation.yml | Wrapper checksum, unit tests, signed ARM64 APK and digest |

Keep the upstream protocol version fields separate from the YGram display version. Official-only passkeys and Firebase phone number verification are disabled per upstream's fork guidance. Standard Telegram login and FCM require owner testing. Standalone, Huawei and HockeyApp distributions remain outside the supported YGram target.

YGram preferences belong in existing Telegram screens. Alpha.5 stores device switches in mainconfig. These switches never change server-side privacy rules.
