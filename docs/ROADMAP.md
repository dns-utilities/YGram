# Roadmap

| Milestone | Scope |
| --- | --- |
| 0 · 0.0.1-dev | Independent beta identity, repeatable build, CI, QA and upstream maintenance |
| 1A · 0.1.0-alpha.1–3 | YGram client identity, launcher icons, splash, onboarding and in-app branding |
| 1A · 0.1.0-alpha.4 | Verify first-launch Chats gestures and in-place updates on ARM64 with standard Telegram tabs |
| 1B · Next | Integrate the first approved low-risk preference into its existing Telegram settings screen. Check defaults, persistence and accessibility. |
| 2 · 0.2.0-beta | Optional customization and everyday quality-of-life changes |
| 3 | Original workflows for power users, utility bots and productivity |
| 4 · 1.0.0 | Owner-approved public stable release after release and regression gates |

The Profile account swipe experiment is parked on `feat/profile-account-swipe`. Before resuming it, compare the first-launch checks in [TESTING.md](TESTING.md) with and without the gesture on the same device.

Integrate preferences into the relevant existing Telegram settings screens from day one. Keep YGram implementation code modular. The owner will prioritize features before preferences or enhancements are implemented. Preserve interoperability, sponsored messages, status behavior and protected content throughout.
