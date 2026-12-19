# Public alpha checklist

**Binary distribution on hold** · [Public Alpha 1 source](ALPHA_1_SOURCE.md) · [Current candidate evidence](ALPHA_12_2_QA.md) · [Alpha 11.4 public release review and decisions](ALPHA_11_4_REVIEW.md)

Public Alpha 1 is a source snapshot. No release APK has been approved. The local benchmark uses a development certificate.

## Before handing a candidate to testers

- [ ] Close the [Alpha 11.4 gesture and appearance blocker](ALPHA_11_4_TESTS.md) on a physical phone. Verify navigation with tags both on and off.

- [ ] Check the selected layered Y on devices. Verify the adaptive foreground, monochrome layer, circle and rounded-square masks, notifications and splash at small sizes. Follow [Android icon guidance](https://developer.android.com/develop/ui/views/launch/icon_design_adaptive).
- [ ] Confirm the distribution package, version code increase and update path. Register the matching Firebase app and signing fingerprints. Use the project's own Telegram API credentials. Keep private inputs out of source, CI logs and samples.
- [ ] Review the [Telegram API terms](https://core.telegram.org/api/terms), unofficial-client disclosure, sponsored messages, protected content, component notices, license and corresponding buildable source. Resolve the [privacy checks](PRIVACY_REVIEW.md), including backup exclusions, exported providers, unencrypted archives and administrative actions.
- [ ] Use a dedicated backed-up [release signing key](https://developer.android.com/studio/publish/app-signing) under owner control. Build a non-debuggable release variant. Check manifest, signer, permissions, native ABIs, alignment and installation. Keep debug and benchmark APKs private.
- [ ] Test clean install on a second phone and upgrade from a signed candidate with the same package and key. Cover sign-in, push, calls, account isolation, slow networks, cold launch, locale changes, media, exports, passcode and [pending regressions](TEST_QUEUE.md). Use sandbox chats for administrative tests.
- [ ] Review crashes and responsiveness. Record device, OS, exact revision, test result and open issues without account data.

## Distribution decision

Obtain owner approval for a specific candidate before tagging or uploading. Publish the matching source revision, supported ABIs, SHA-256 checksums, known limitations, privacy information and a feedback route. Label the first build as a prerelease.