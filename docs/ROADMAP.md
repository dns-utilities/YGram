# YGram roadmap

Keep Telegram's native navigation, account boundaries and familiar controls. Each UI change needs a regression check on the OnePlus before acceptance.

| Horizon | Outcome | Status |
| --- | --- | --- |
| Engineering and identity | Repeatable local build, distinct client, private credentials | Established |
| Alpha 11.1 | Improve stickers, shared tabs, bot selection and cold-launch diagnostics | Device checks pending |
| Alpha 11.2 | Reduce cold start time and check the result against two clients | [Measurements and open checks](STARTUP.md) |
| Alpha 11.3 | Apply the new Y icon family throughout the app | [Launcher checks](TEST_QUEUE.md) pending |
| Alpha 11.4 | Repair navigation in both tag modes, restore slider and match glyphs | [Release blocker until phone acceptance](ALPHA_11_4_TESTS.md) |
| Next design milestone | Material 3 Expressive prototype with stock and flat modes preserved | Design review first |
| Phase 3 | Desktop conveniences and client ideas selected by the owner | Research only |
| Release | Verify terms, account isolation, privacy, reliability and signing | Pending |

## Find the right list

- [Public alpha checklist](PUBLIC_ALPHA.md) tracks distribution decisions separately from source pushes.
- [Milestones](MILESTONES.md) records versions and build results.
- [Next batch](NEXT.md) lists active work. [Backlog](BACKLOG.md) keeps deferred items.
- [Test queue](TEST_QUEUE.md) collects open checks. [Engineering gates](TESTING.md) covers verification.
- [What YGram adds](DIFFERENCES.md) explains the changes. [Feature map](FEATURE_MAP.md) identifies code to review at each sync.
- [Privacy review](PRIVACY_REVIEW.md) tracks data handling and unresolved risks.
- [Phase 3 shortlist](PHASE_3.md) is for selection before implementation.
