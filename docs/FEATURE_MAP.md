# YGram changes to review during sync

| Change | Integration points | Check |
| --- | --- | --- |
| Beta identity and signing | TMessagesProj_App/build.gradle, src/ygram manifest, main/debug resource overlays | Inspect merged label, providers, signing and both app IDs |
| Launcher and status icons | src/ygram manifest, main/res/drawable*, values-anydpi-v23, LauncherIconController | Match the six alias backgrounds to their settings previews. Verify notification silhouette, legacy, adaptive and themed launchers. Preserve premium gating. |
| Client name and artwork | LocaleController.getStringV2, IntroActivity, ygram_branding, app resource overlays | Keep the local app name, intro, chat header, splash and version footer when a language pack is active. Retain service names, license notices and protocol identifiers. |
| Account separation | ContactsController, res/xml/auth.xml, auth_menu.xml, sync_contacts.xml, account_type.xml | Verify sync and coexistence with Telegram |
| Profile account swipe | ui/ygram/AccountSwitch, ProfileAccountSwipe, MainTabsActivity, GlassTabView, values/ygram.xml | Retain menu order, avatar/initials preview, native long press and fresh destination fragments. Recheck tab mapping when upstream changes optional pages or LaunchActivity.switchToAccount. |
| Intent icons | Shared AndroidManifest.xml | Intent filters inherit the installed app's icon |
| Credentials and ABI | gradle/ygram.gradle, TMessagesProj/build.gradle, BuildVars, regular app Firebase placeholder | Reject partial inputs, inspect APK ABI and check token delivery privately |
| Push privacy | BuildVars, GcmPushListenerService, PushListenerController | Logging defaults off. Keep tokens, decryption keys and payloads out of diagnostics even when enabled. |
| Build and QA | scripts, gradlew.bat, .github/workflows/validation.yml | Wrapper checksum, unit tests, signed ARM64 APK and digest |

Keep the upstream protocol version fields separate from the YGram display version. Official-only passkeys and Firebase phone number verification are disabled per upstream's fork guidance. Standard Telegram login and FCM require owner testing. Standalone, Huawei and HockeyApp distributions remain outside the supported YGram target.

YGram preferences belong in the existing settings screens for their features. Phase 1A adds no settings destination or preferences.
