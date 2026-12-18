# T26 · OnePlus 12 cold launch

December 18, 2026 · Android 17 · arm64-v8a. A first-frame regression was reproduced on the signed-in test phone. The local benchmark build reduced median cold time from **1,314 ms to 311 ms** (76% lower). Check time to first interaction separately.

## Measurements

In each of three rounds, launch official Telegram, XGram and YGram in that order. For each app, return Home, force-stop only that package, wait 750 ms and start its resolved launcher component with Android's `am start -W`. Record TotalTime and LaunchState. For a hot sample return Home and reopen without stopping. Do not clear data or caches. Avoid active calls, uploads, playback or exports.

| App and series | Cold samples (ms) | Cold median | Hot median |
| --- | --- | ---: | ---: |
| Telegram 13.4.6 before | 397, 364, 349 | 364 | 33 |
| XGram 0.29.3.1838.103 before | 300, 278, 265 | 278 | 41 |
| YGram 11.1 debug | 1,324, 1,314, 1,300 | 1,314 | 55 |
| Telegram after | 404, 371, 341 | 371 | 38 |
| XGram after | 299, 279, 320 | 299 | 40 |
| YGram 11.2 local benchmark | 318, 311, 300 | 311 | 47 |

First launch after the in-place updates took 1,441 ms for 11.1 and 448 ms for 11.2. Three additional YGram-only cold launches on 11.2 took 304, 299 and 288 ms. The original Alpha 11 measured 1,463 ms in a single baseline run.

## Evidence and changes

- On 11.1, the first native loader marker occurred about 458 ms after process start. Loading the library itself took 4–6 ms. A separate method-sampling trace showed roughly 371 ms of main-thread time opening DEX and 322 ms in LocaleController construction, including 131 ms building the localization table. The profiler adds overhead. These inclusive costs are not additive across runs.
- Android reported run-from-apk on 11.1. Asking the package manager to verify only YGram moved the native marker to 50–52 ms. Total times still reached 1,076 and 1,013 ms. A speed compilation request left the package at verify. No such commands are needed for 11.2.
- 11.2 stores beta DEX without compression, replaces repeated comparator hashing with one hash per key and a primitive sort, and supports an [opt-in non-debuggable beta](BUILD.md#local-startup-measurements). The language merge preserves signed hash ordering and last-entry precedence. Android reported verify on installation. Debug settings in the shared library remain. Production signing and release configuration are untouched.
- This comparison tests all three changes together. It cannot isolate the contribution of each. The APK grew from 77.2 MB to 103.7 MB. Recheck the size and timing of a minified release candidate. The ordinary debugger-enabled variant still needs its own comparison.

## Pending

Check first swipe and time until the list is usable after a force-stop, reboot and upgrade on two phones. Check language switching and custom language packs. Inspect rendering separately if scrolling still stutters. The initial report of a 3–5 second wait was not reproduced by Android's first-frame measurement. The samples do not establish a memory leak or rule one out. Keep traces and unfiltered logs private.
