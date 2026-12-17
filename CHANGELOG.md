# Changelog

## 0.1.0-alpha.7 · Unreleased

- Choose Glass and blur effects or apply the flat Classic Night Blue preset in Chat Settings.
- Skip contact and download initialization for empty secondary account slots during startup.
- Star eligible messages and find them beside Saved Messages in the Chats menu. Hold a row to organize it into a category. Stars are local to the signed-in account on this device and previews require connectivity.

## 0.1.0-alpha.6 · Unreleased

- With two or more accounts, swipe up or down on Profile to switch accounts. The avatar fades in place. The new account opens the equivalent main section when available.
- Tap a profile ID to copy it. Review a voice draft before sending. Pause voice and non-floating round video playback when leaving the app.
- Choose which of Save to Saved Messages, Select text and Copy photo appear in the message menu. Copy photo needs a downloaded photo and a destination that supports image paste.
- See download percentages on documents and videos. Change sticker size, fade sticker times and hide the chat list Stories strip in Chat Settings.
- Choose Export chat in a supported chat menu for HTML, JSON and selected media in an unencrypted ZIP. Local media only by default. Protected, secret, disappearing and paid content stays excluded. See [device checks and limitations](docs/TESTING.md#phase-1c--oneplus-12).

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
