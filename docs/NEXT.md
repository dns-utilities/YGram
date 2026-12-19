# Next batch

## Public Alpha 1 · corrections only

Start with the [12.2 and 12.3 QA record](ALPHA_12_2_QA.md). Keep Material 3 separate. Close the light/dark, Activity, timer and navigation regressions, then review signing, backup and clean installation. The public Alpha 2–5 requests live in the [backlog](BACKLOG.md). Older candidate ideas below are secondary.

## Earlier release checks · Alpha 12

Start with [Alpha 12 acceptance](ALPHA_12_TESTS.md). Follow up with [11.6 acceptance](ALPHA_11_6_TESTS.md) and [11.5 results](ALPHA_11_5_TESTS.md). Resume the [OnePlus menu and gesture checks](ALPHA_11_4_TESTS.md) with the newer APK. See the [public release review](ALPHA_11_4_REVIEW.md) for the distribution, backup and privacy decisions.

The owner passed the splash, account switcher and launcher artwork on 11.3. [Verify navigation](ALPHA_11_4_TESTS.md) before considering a public build. Compare both swipe modes, header alignment, rounded icons and the Left shortcut chooser. Keep the [distribution gates](PUBLIC_ALPHA.md) separate.

## Choose the next batch

| Option | Scope | Decision or dependency |
| --- | --- | --- |
| A · Activity | Check bell/search handoff, filters, original-message jumps and cross-account isolation. Repair concrete issues first. | Recommended next. Collect T49 feedback before considering deeper history. |
| B · Photo cutout | Simplify the editor entry, tolerance slider and transparent export. | Focus on native labels, placement and cancel behavior. |
| C · Bot tools | Select several bots for one group or channel with an explicit rights review. | Finish T50 first. [T52 plan](BACKLOG.md). |
| D · Material 3 Expressive | Work only on feat/material-3-expressive after baseline QA. Review the [opt-in controls](MATERIAL.md), haptics and type on-device. | Next consider list shapes and chat surfaces after acceptance. Preserve flat and glass modes. |
| E · Small conveniences | Pick jump to time, folder icons, double-tap to star or a desktop shortcut. | [Phase 3 shortlist](PHASE_3.md). |
| F · Moderation | Plan find-and-delete with a preview and confirmation. | Agree on selection rules and permissions before modifying any messages. |

Keep live bot grants and bulk unban tests in disposable fixtures. No external integrations or publication without approval.

## Later

See the [backlog](BACKLOG.md) for separate work on export, sections and other requests.
