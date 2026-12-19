# YGram

**Telegram, refined.**

YGram is an unofficial open-source Android client built on [Telegram for Android](https://github.com/TelegramMessenger/Telegram-Android). It is independent of Telegram and has no affiliation with or endorsement from Telegram.

## Public Alpha 1 · Source only

This first source snapshot includes account swipes, a Saved Messages shortcut, configurable message actions, chat export and sticker tools. Open **Settings → Chat Settings → YGram Settings** to explore the changes. Starred Messages, Activity and timed photos are experimental. See [what YGram adds](docs/DIFFERENCES.md).

**No installable APK is published with this snapshot.** The [source release](docs/ALPHA_1_SOURCE.md) tracks the private Alpha 12.3 codebase. A functional local build requires your own Telegram and Firebase client configuration. GitHub validation uses placeholders and cannot sign in.

## Development

Start with [Build and local configuration](docs/BUILD.md). Use the regular app target and the repository's Gradle Wrapper. The initial development ID is `com.abhatia1435.ygram.beta`. The production ID is `com.abhatia1435.ygram`.

- [Architecture](docs/ARCHITECTURE.md) and [YGram integration points](docs/FEATURE_MAP.md)
- [Testing and manual regression](docs/TESTING.md)
- [Upstream revision and synchronization](docs/UPSTREAM.md)
- [Roadmap](docs/ROADMAP.md) · [Milestones](docs/MILESTONES.md) · [Next batch](docs/NEXT.md) · [Open OnePlus checks](docs/TEST_QUEUE.md)
- [What YGram adds](docs/DIFFERENCES.md) · [Changelog](CHANGELOG.md) · [Privacy review](docs/PRIVACY_REVIEW.md)
- [Phase 3 feature shortlist](docs/PHASE_3.md) · [Backlog](docs/BACKLOG.md)
- [Contributing](CONTRIBUTING.md), [security](SECURITY.md) and [agent instructions](AGENTS.md)

## Credits and license

Maintained by [Aashish Bhatia](https://github.com/abhatia1435). Thanks to Telegram's Android contributors and to Fahad Ali Javed, whose [XGram](https://github.com/fahadalijaved/XGram) inspired this project.

YGram preserves the [upstream GPL license](LICENSE) and applicable [component notices](docs/THIRD_PARTY.md). See the [original upstream README](https://github.com/TelegramMessenger/Telegram-Android/blob/4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7/README.md) for Telegram's original project guidance and localization resources.
