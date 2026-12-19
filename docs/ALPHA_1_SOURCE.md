# YGram · Public Alpha 1

This is a **source-only Android prerelease**. It contains the application sources tested in private Alpha 12.3. No signed installer, account data or production credentials are included. Private beta version numbers are separate from public milestones.

## Highlights

- Swipe up or down on Profile to switch accounts while keeping the current section. Choose a Saved Messages shortcut and optional folder tags.
- Find YGram Settings in Chat Settings. Reorder message actions, review voice messages and customize sticker size.
- Export eligible chats as HTML and JSON with optional media. Check which files you share. Export archives are unencrypted.
- Use the optional Starred Messages and Activity views. Activity works with recent cached data. Read all activity clears local indicators only.

## Known limitations

- Group photo deletion is a best-effort request. Recipients can keep copies. A closed app, lost permissions or network delays can prevent deletion. Use non-sensitive test photos.
- Unread reaction synchronization, moderation in disposable groups, larger text, RTL and second-device tests are still open. Review bot permissions before confirming any batch.
- OnePlus 12 testing covered the private build. Public signing, backup behavior, fresh install and update checks remain open before APK distribution.

## Build and feedback

Clone the tagged repository with the required submodules and follow the [build guide](BUILD.md). Use your own client configuration. The default compilation-only build cannot sign in.

Read the [change list](DIFFERENCES.md), [device evidence](ALPHA_12_2_QA.md), [privacy review](PRIVACY_REVIEW.md) and [license](../LICENSE). See [Contributing](../CONTRIBUTING.md) for review guidelines. Include Android version, device, theme and reproduction steps with fixes. Omit chat content and credentials. Follow [SECURITY.md](../SECURITY.md) for sensitive reports.
