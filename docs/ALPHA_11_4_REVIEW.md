# Alpha 11.4 · public release review

**Hold distribution.** Keep the development APK private. The first public binary should be a prerelease built separately after the checks below. This review covers the YGram additions, release configuration and targeted device checks. It does not certify the whole upstream client, dependency chain, Telegram account standing or store approval.

[OnePlus results](ALPHA_11_4_TESTS.md) · [Privacy review](PRIVACY_REVIEW.md) · [Release checklist](PUBLIC_ALPHA.md) · [Next options](NEXT.md)

## Before inviting testers

| Priority | Evidence | Exit condition |
| --- | --- | --- |
| Blocker · distribution | The local arm64 build uses the debug certificate and a beta package even with debugging disabled. CI uploads a short-lived, compilation-only APK. The tracked upstream keystore is unsuitable for distribution. | Decide the package and supported ABIs. Use a separate owner-controlled key, secure backup, increasing version code, matching Firebase client, own Telegram API registration and a trusted release build. Check the exact release manifest, signer and checksum. Test clean install and same-key upgrade on a second device. Leave the signed-in beta intact. |
| Blocker · privacy | The merged beta enables backup. The inherited [BackupAgent](../TMessagesProj/src/main/java/org/telegram/messenger/BackupAgent.java) registers saved_tokens and saved_tokens_login. This establishes eligibility for backup, not proof that a transfer occurred. | Decide whether to retain token recovery. Review the payload and device-transfer behavior on a test account. Verify that logout or revocation cannot restore unintended access. Document externally stored data. |
| Blocker · navigation | The OnePlus reproduced drawing corruption, a collapsed tab strip and dead horizontal drags. The first fixes passed the [targeted device paths](ALPHA_11_4_TESTS.md). The last gesture and menu changes have no on-device acceptance yet. | Run N13–N17 first, then the remaining [navigation checks](ALPHA_11_4_TESTS.md). Collect frame timings during interrupted transitions and large Activity feeds. Get owner sign-off. |
| High · permissions and exports | [BotDestinations](../TMessagesProj/src/main/java/org/telegram/ui/ygram/BotDestinations.java) initializes admin and full rights to true. Private chat tools also default on. Exported ZIPs remain readable in Downloads or the chosen provider after logout. | Recommend minimum rights and explicit opt-in for sensitive actions on new public installs. Review defaults with the owner. Test cancellation, permission loss, partial success, limits, logout and archive cleanup using disposable groups. |
| High · interoperability | The intro identifies an independent client for Telegram. The manifest permits cleartext traffic for browser use. The WhatsApp provider is exported with a read permission, indexed assets and read-only file access. | Explicitly disclose Telegram API use in onboarding and the listing. Check sponsored messages, protected content, expiry, presence, read status, browser boundaries, provider access and logout cleanup. Review all exported components in the final merged manifest. |
| High · reproducibility | The local tree includes changes after the public source checkpoint. The repository contains GPL and third-party notices. | Verify buildable corresponding source, applicable notices including reused XGram code, private-input exclusions, repeatable setup, privacy notice, feedback route and known issues. Check the exact release commit before publishing. |

The Android references cover [signing](https://developer.android.com/studio/publish/app-signing), [key-value backup](https://developer.android.com/identity/data/keyvaluebackup) and [16 KB compatibility](https://developer.android.com/guide/practices/page-sizes). Check [Telegram API terms](https://core.telegram.org/api/terms) before each public release. Never publish a local benchmark or represent a passed UI test as a policy review.

## Standards

Review baseline b7dd0543f through 36fc5a0c2. Follow-up changes are in 39eb821ee and d5bd98115.

| Severity | Finding | Follow-up |
| --- | --- | --- |
| High | A tap during an animated transition could resolve a preview index against the outgoing list. | Suppress new touch sequences while the pager is settling. Confirm with two distinct test chats. |
| High | Saved ignored the player offset when routing touches. | Share the measured strip bottom between the inner and outer checks. Test with the player visible. |
| High | An aborted reverse drag could leave the animation lock held. | Release on the reversal path where no settling animation starts. Regression-test stock pagers too. |
| Medium | Starred could reuse grouped or older rows under a different heading. | Invalidate incompatible pages and show native progress while resolving the first page. |
| Medium | Activity constructs preview rows on the UI thread and reconstructs them after selection. | Profile a populated feed before adding caching. Any reuse must preserve row identity, access checks and account separation. |

## Spec

| Severity | Finding | Follow-up |
| --- | --- | --- |
| High | N05, “Adjacent pages follow the finger” · Saved had a dead band below the strip. | Start inner tracking at the measured bottom of the embedded strip. |
| High | N11, “never shows another filter's row” · Starred could show incompatible preview rows. | Invalidate the preview when grouping or offset changes. Test older results. |
| Medium | N07, “dead taps” · Include more chats could silently drop an expansion while scanning. | Queue one expansion during a scan. Cancel the pending expansion when leaving. |
| Medium | N07, “empty flash” · scan failure discarded results. | Keep eligible rows and show retry. Test failure, permission changes and account switching on fixtures. |

The review identified five standards findings and four spec findings. Both include high-severity navigation defects. Source changes still need the follow-up device tests.
