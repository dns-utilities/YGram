# Credits and component provenance

YGram builds on [Telegram for Android](https://github.com/TelegramMessenger/Telegram-Android). Preserve [the upstream license](../LICENSE), copyright headers, applicable GPL terms, third-party notices and corresponding source availability when distributing builds. The baseline and exact dependency pins are in [UPSTREAM.md](UPSTREAM.md).

Thanks to Fahad Ali Javed and [XGram](https://github.com/fahadalijaved/XGram) for the original inspiration and engineering ideas around agent guidance, incremental validation, upstream review and artifact verification. YGram uses the official Telegram Android architecture. Phase 0 imports no XGram implementation.

The Profile gesture follows XGram’s [account swipe](https://github.com/fahadalijaved/XGram/commit/1a2b07f2118874beee7de664c07e706cbf435108), [tab preservation and initials](https://github.com/fahadalijaved/XGram/commit/b8b92aa9182178ec0f5c016b72e6f2d5419d32d3) and [fade-through](https://github.com/fahadalijaved/XGram/commit/11876ff86259d77e1067b5f78e58554680139fd2) by Fahad Ali Javed. YGram implements the interaction with Telegram Android’s image receiver, tab pager and account lifecycle. No Telegram X or TDLib dependency was added.

| Inherited component | Origin and licensing reference |
| --- | --- |
| Media3 | [Telegram's included fork](https://github.com/Arseny271/media), Apache 2.0 and module notices |
| WebRTC | [Pinned fork](https://github.com/ali-fareed/webrtc), BSD-style license and third-party notices |
| FFmpeg | [FFmpeg](https://github.com/FFmpeg/FFmpeg), configuration-dependent LGPL/GPL terms |
| SQLite | [SQLite](https://github.com/sqlite/sqlite), public domain dedication |
| Other native and Java dependencies | [.gitmodules](../.gitmodules), Gradle declarations and component-local LICENSE/COPYING/NOTICE files |

Before distribution audit the actual bundled binaries, build flags, notices, artwork and source obligations. Before importing another fork's code record the source revision, changed files, license compatibility and credit here. Preserve [Telegram API terms](https://core.telegram.org/api/terms) and the unofficial-client disclosure.
