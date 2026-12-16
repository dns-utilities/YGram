# YGram

**Telegram, refined.**

YGram is an unofficial open-source Android client built on [Telegram for Android](https://github.com/TelegramMessenger/Telegram-Android). It is independent of Telegram and has no affiliation with or endorsement from Telegram.

In 0.1.0-alpha.2, swipe up or down on the bottom Profile tab to cycle through signed-in accounts in menu order. YGram reopens the current section when available. Hold Profile for the account menu. The debug app keeps its YGram Beta package and label. Public CI artifacts use placeholders and cannot sign in. There is no public release.

## Development

Start with [Build and local configuration](docs/BUILD.md). Use the regular app target and the repository's Gradle Wrapper. The initial development ID is `com.abhatia1435.ygram.beta`. The production ID is `com.abhatia1435.ygram`.

- [Architecture](docs/ARCHITECTURE.md) and [YGram integration points](docs/FEATURE_MAP.md)
- [Testing and manual regression](docs/TESTING.md)
- [Upstream revision and synchronization](docs/UPSTREAM.md)
- [Roadmap](docs/ROADMAP.md) and [changelog](CHANGELOG.md)
- [Contributing](CONTRIBUTING.md), [security](SECURITY.md) and [agent instructions](AGENTS.md)

## Credits and license

Maintained by [Aashish Bhatia](https://github.com/abhatia1435). Thanks to Telegram's Android contributors and to Fahad Ali Javed, whose [XGram](https://github.com/fahadalijaved/XGram) inspired this project.

YGram preserves the [upstream GPL license](LICENSE) and applicable [component notices](docs/THIRD_PARTY.md). See the [original upstream README](https://github.com/TelegramMessenger/Telegram-Android/blob/4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7/README.md) for Telegram's original project guidance and localization resources.
