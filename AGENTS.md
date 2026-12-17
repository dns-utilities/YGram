# YGram engineering guide

YGram is Aashish Bhatia's unofficial Telegram Android client. Prioritize reliability, interoperability, privacy and accessibility. Phase 0 is engineering only. Read [the build guide](docs/BUILD.md) and the relevant section of [the code map](docs/ARCHITECTURE.md) before editing.

## Work in small increments

- Start with a short plan. Implement one change at a time. Search targeted classes with rg, excluding generated, binary, native vendor and cache trees. Inspect the first relevant failure in saved logs. Diagnose before retrying.
- Use short-lived branches from master, scoped commits and PRs against dns-utilities/YGram. Keep TelegramMessenger/Telegram-Android read-only. Follow [upstream sync](docs/UPSTREAM.md). No force pushes, automatic merges, publishing or production signing. Obtain owner approval before merging Phase 0 or releasing.
- Preserve Telegram namespaces, JNI bindings, existing Java/Kotlin patterns, lifecycle and account boundaries. Isolate future features under org.telegram.messenger.ygram where practical. Keep hooks small and update [the feature map](docs/FEATURE_MAP.md).
- Preserve GPL notices, component licenses and Telegram API behavior. Avoid new telemetry, network services and dependencies. Never send private content to AI services. Require explicit approval before any expense. Standard public runners and Firebase Spark only.

## Preserve Telegram's look and behavior

- When asked to remove an official Telegram feature or gesture, keep its stock path and provide a searchable on/off control in the relevant settings screen. Preserve the upstream default and isolate customization so future updates remain straightforward.

- Integrate approved options into the relevant Telegram settings screen or menu. Keep the existing layout, typography, actions, accessibility, haptics and motion. Reuse Telegram's own glass effects where present. Do not create a separate YGram settings hub or add unrelated options.
- Preserve stock behavior with optional features off. Scope gestures to their intended control. Before changing shared navigation, gestures or a complex settings flow, flag likely conflicts and propose the smallest alternative for owner review.
- Use the original Telegram asset canvas, safe area, foreground inset and density variants. Change the glyph and palette in place. Match the surrounding font, baseline, padding and tint. Check the launcher aliases, previews, splash and notification separately.
- Give every new preference a short title and a native supporting description where needed. Register it in Settings search with a unique ID and the real destination row, including shortcuts inside sheets. Use Android resources for YGram labels. Run `./scripts/verify-ygram-ui.ps1` from the root, then test search, navigation and larger fonts on the phone.
- Compare the affected flow with the stock behavior on the same device. Check cold start, scrolling, taps, long presses, swipes and cancellation where relevant. Exercise backgrounding, account changes and repeated open/close cycles. Verify callbacks, observers and animations are released when their owner goes away.
- For changes to animation, navigation or frequently drawn views, compare frame timing and retained memory with the baseline. Keep expensive work off the UI thread. Treat new leaks, persistent stutter and broken interactions as blockers. Isolate or defer the feature if necessary. Record any unverified device checks explicitly.

## Maintain the tracker

Update [the roadmap and test tracker](docs/ROADMAP.md) with each implementation, build, install and owner report. Keep stable test IDs, link regressions to fix revisions and leave device acceptance pending until verified. Carry open and skipped checks into the next batch. Keep private data out of reports.

## Build and check

The regular app is TMessagesProj_App. TMessagesProj holds shared code, JNI and JVM tests. buildSrc controls variants and generated resources. Use JDK 17 and the wrapper. Run from the repository root in Bash (Windows native commands in BUILD.md).

```sh
bash scripts/doctor.sh
./gradlew --max-workers=3 -PygramAbi=arm64-v8a :TMessagesProj:testDebugUnitTest
bash scripts/build-debug.sh arm64-v8a
bash scripts/verify-apk.sh
```

On Windows, `.\scripts\test-jvm.ps1` runs the pure Java suite without an SDK (50 passing at initialization). Run only relevant checks first. Reuse incremental outputs. See [testing](docs/TESTING.md) for device gates. Only run smoke tests on an authorized target. Report build mode, revision, commands, results, artifact path and pending gates. The validation workflow records actual outcomes. Update this guide when commands or conventions change.

Never commit owner configuration, signing assets, local SDK paths, logs or artifacts. Use dummy inputs for PRs. Avoid printing secret-bearing diffs or generated configuration. See [security](SECURITY.md).
