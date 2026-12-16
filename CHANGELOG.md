# Changelog

## 0.1.0-alpha.3 · Unreleased

- Render the welcome title with the same native bold font as the other intro pages.
- Match the welcome and Android splash logo proportions by animating the Y and badge together. The app name and beta package are unchanged.

## 0.1.0-alpha.2 · Unreleased

- Swipe up on the bottom Profile tab for the next signed-in account, or down for the previous one. Tap and hold still opens the account menu.
- Preserve the active main section on account changes from Profile. If the destination lacks that section, open Chats.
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
