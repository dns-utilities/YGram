# Test and verification gates

Record the commit, configuration mode, ABI, Android version, result and first relevant failure for each gate. Mark unexecuted steps pending. Public CI uses placeholders and no user accounts.

1. Run `bash scripts/doctor.sh`. Check wrapper integrity and pinned submodules.
2. Run `./gradlew --max-workers=3 -PygramAbi=arm64-v8a :TMessagesProj:testDebugUnitTest`. On Windows use `.\gradlew.bat`. The library includes broadcast and gallery tests. For a focused check append `--tests '*GalleryDiffTest'`.
3. Build the selected ABI per [BUILD.md](BUILD.md). Verify APK existence separately from compilation. For Linux ARM64 run `bash scripts/verify-apk.sh` to inspect identity, SDKs, signing and packaged native libraries.
4. On an authorized target, verify installation, cold launch, correct launcher label/icon, account isolation, and coexistence with official Telegram. Confirm the screen remains responsive. Inspect crash output locally.
5. Only the owner should authenticate, using an authorized functional beta. Record regression outcomes without sharing private content.

## Windows JVM fallback

From PowerShell, run `.\scripts\test-jvm.ps1`. Optionally pass `-Studio 'D:\Android Studio'`. This compiles tracked pure Java tests and their dependencies with the IDE's javac targeting Java 17, then uses its bundled JUnit 4 and Hamcrest. The default Windows installation passed all 50 tests during Phase 0. This shortcut depends on the IDE jar layout and covers neither Android resource processing nor packaging. Use the Gradle task in CI.

## Device checks (deferred)

In Android Studio Device Manager, create a phone AVD using an accelerated Google Play x86_64 image on x64 hosts. API 34 is already available on the owner's machine. API 36 is the next target. Match the APK ABI to the image. Save a clean snapshot before login. For a real ARM64 phone, enable USB debugging, authorize the host and select the serial locally via ANDROID_SERIAL if multiple devices are attached.

```sh
adb devices
adb shell getprop ro.product.cpu.abilist
bash scripts/smoke-test.sh
adb shell pm list packages com.abhatia1435.ygram
adb shell pm list packages org.telegram.messenger
adb logcat -b crash -d
```

The smoke script installs with `adb install -r`, stops only the beta, launches LaunchActivity and checks process survival after five seconds. A surviving process alone does not prove correct rendering. Inspect logs privately and redact identifiers, message content and tokens.

TMessagesProj_AppTests contains separate Android instrumentation and generated schema/native tests (minimum API 26). Inspect `:TMessagesProj_AppTests:tasks --all` before selecting the connected test task. Run isolated tests on a disposable emulator after reviewing any network and data dependencies. Its upstream .web test app is distinct from the regular beta.

## Owner regression checklist

- Fresh install, login, two-factor authentication, logout, account switching and contact sync. Verify Telegram's existing accounts remain intact.
- Send and receive messages with an official client. Exercise groups, channels, forum topics, search, uploads, downloads and calls.
- Confirm Firebase package match, token acquisition and Telegram device registration separately. Grant notification permission, background the app normally, lock the screen and send from a second account. Verify delivery and tap routing over Wi-Fi and mobile data. Repeat after a network interruption. Avoid force-stop for delivery tests.
- Check light/dark themes, large text, screen reader labels, rotation and settings persistence after restart.
- Install a newer beta signed by the same key over an existing one. Verify sessions, settings and notification channels. Record incompatible-signature failures before considering a fresh install.

## Profile account swipe

Run `AccountSwitchTest` for ordering, optional tabs, gesture thresholds and reversal. Use an owner-controlled device for real session checks. Keep the original client signed in and record only pass or fail.

1. With one account, tap Profile to open it. Hold it to open the account menu. A vertical drag must never add an account.
2. With two accounts, open Contacts and swipe up on the Profile avatar. Confirm the second account's Contacts open directly. Swipe down to return. Back from Contacts must still lead to Chats.
3. With three accounts, compare both directions and wraparound with the long-press menu order. Check initials for an account without a photo, then select an account from the menu itself.
4. Check Chats, Profile, Settings, Calls and News where available. A missing section should lead to the destination's Chats. Verify the previous account's chats, filters and profile are absent.
5. Try a short drag, a reversal, a diagonal drag, a second pointer and leaving the app during a gesture. Expect no accidental or double switch. Verify the TalkBack actions on Profile.

### Local result for 0.1.0-alpha.2

The private Android 14 x86_64 build passed the offline `assembleAfatDebug` task, signing and branding checks. All 56 JVM tests passed. An offline, disposable Android emulator exercised the actual Profile tab with synthetic profiles and a test callback. Up, down, tap, hold, single-account behavior, short and sideways drags, reversal, cancellation, pause and target replacement passed. The in-place update preserved the signed-in chat list and loaded the gesture view.

The test callback recorded the selected account instead of signing in or switching a real session. Live account isolation, tab retention across real accounts, TalkBack output and animation feel still need owner verification.

## Phase 1A identity checks

The owner reported the Phase 0 smoke checklist passed on Android 14 x86_64 with a private beta based on d0d16bf00. This covers the initial login and recovery from a connectivity interruption. Individual notification transport and physical-device checks remain separate.

1. Upgrade the existing beta in place. Check that the account stays signed in, chat folders and preferences survive, and the launcher still says YGram Beta.
2. Check the YGram header with and without stories, in light and dark mode. Switch language and inspect the client name and version footer. References to the Telegram service should remain.
3. Compare icon previews with launcher aliases. Check circular and rounded-square launchers, themed icons on API 33+, and the small icon of an incoming notification. Restore the original selection.
4. On a disposable installation, check cold launch, the welcome animation, accessibility labels and page transitions. Preserve the signed-in beta on the primary emulator.

### Local result for 0.1.0-alpha.1

The private Android 14 x86_64 build used the Phase 1A changes on top of d0d16bf00 and reused the two matching native libraries from Phase 0. The offline `assembleAfatDebug` build passed. The check `bash scripts/verify-branding.sh <apk>` rejected the previous APK and passed the updated one.

- The disposable emulator showed the YGram Beta launcher icon and the welcome screen in both themes. Android System UI briefly stopped responding during initial setup. A repeat cold launch and page navigation completed without a YGram crash or ANR.
- The signer matched the installed beta. An in-place update with `adb install -r` preserved the session and resumed the chat list. Android resolved the header, welcome, launcher, notification and version resources to the YGram overrides.
- Pending checks include physical ARM64 hardware, older Android versions, themed and alternate launcher icons, live notification appearance, screen readers, language packs and the full CI run. The new welcome and version copy is currently in English.
