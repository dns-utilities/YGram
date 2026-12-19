# Parked work

See [current work](NEXT.md) and [Phase 3 candidates](PHASE_3.md). No automatic implementation.

## Public Alpha 2 · actions and polish

- [ ] Bot profile → Remove from groups or channels. Use the native multi-picker. Verify membership and rights, review destinations, run sequentially, stop on rate limits and show partial results. Never silently demote or ban.
- [ ] Long-press a GIF → Select GIFs → Add to sticker pack. Support an owned pack or a new pack, previews, per-item emoji, duplicates and capacity checks.
- [ ] Sticker long-press → Save as PNG in Pictures/YGram Stickers. Preserve transparency. Define frame selection for animated stickers.
- [ ] Replace verbose bulk progress with Telegram progress controls, Stop and a compact summary. Add optional native completion animations respecting reduced motion.
- [ ] Export progress with processed count and totals only where accurate. Keep file counts and explain skips. No extra history scan just for a percentage.

## Public Alpha 3 · batches and personalization

- [ ] Chat-list multi-select → Export chats. One date range and filters by default, optional per-chat overrides. One archive per eligible chat. Recheck permissions before each chat.
- [ ] Operations page with a compact progress entry, per-account queue, Back navigation, Stop, partial completion and retry. Do not silently resume destructive operations.
- [ ] Default launcher artwork with blue, red, yellow, green, black and purple accent dots. Use declared launcher aliases with matching previews and masks.
- [ ] Review these batches before resuming Material 3 on its own branch.

## Public Alpha 4–5 · distribution

- [ ] Owner-controlled signing and ARM64-only build automation. Check free-tier limits, protect credentials, require approval before publishing and verify signatures, updates and checksums. Stage GitHub prereleases first. Telegram channel delivery is separate and opt-in.

## Assistant feasibility · backlog only

- [ ] Assess a user-invoked assistant for settings help and summaries of up to 100 messages in an explicitly chosen chat. Explore local inference and user-provided provider keys separately. A cloud API would transmit the selected context off device. Require owner approval for provider, costs, credential storage, consent, retention and review against Telegram terms before enabling any integration. Keep protected and expiring content out. No impersonation, hidden automation or unattended account actions. No keys, provider SDKs or chat indexing in Alpha 10.1.

## Activity

- [x] Alpha 11 adds the bell and an optional third custom left shortcut. Browse 80 recent cached, non-timed messages per chat in batches of 32 chats. Reaction history depends on available recent reactors. Replies require a cached outgoing parent in the same chat. No persistent Activity index or server backfill.
- [ ] Evaluate deeper history, grouped replies and hide/undo after T49. Review privacy, availability and storage cost with the owner before adding any persistent event store.

## Material 3 Expressive · design milestone

- [ ] Brainstorm an opt-in appearance alongside Telegram’s existing themes. Review XGram’s Telegram X approach and Telegram Android’s News screen, components and navigation constraints before selecting patterns.
- [ ] Agree on typography, color, shapes, density and motion. Prototype Chats, chat, Settings and Starred Messages in both light and dark modes. Preserve gestures, RTL, accessibility and reduced motion.
- [ ] Compare startup, frame timing, memory retention and contrast against stock and flat themes. Obtain design approval before implementation.

## Chat management

- [ ] Review XGram [Find and delete](https://github.com/fahadalijaved/XGram/blob/main/app/src/main/java/com/fahadali/xgram/chats/XgramFindDelete.java) for custom deletion with a preview, permission checks and confirmation.
- [ ] Define sections separately. Complete T50 before extending the bot workflow.
- [ ] T52 plan only, multiple bots → one chat. Start in the target group's or channel's Add Members flow. Offer a searchable multi-select for bot accounts. Deduplicate by ID and exclude deleted, restricted or incompatible bots. Load current membership and exclude existing admins. Offer per-bot member/admin choices and review requested rights against the operator's current rights. Confirm one named destination and the complete list of bots and grants. Recheck each grant, send sequentially, stop on cancellation, lost permission or Telegram errors and report each outcome. Do not retry or demote existing members automatically. Test with disposable groups and channels, mixed permissions, duplicate selection, account switches and partial completion.

## Premium and translation

- [ ] Review features available under the signed-in account’s existing Premium entitlement.
- [ ] Scope AI translation, including privacy, provider and cost approval before any external processing.


## Deferred and undecided

- **Plus Messenger.** #68 select all chats within a folder in Telegram's existing menu and #70 a member's messages and media in the group.
- **Productivity.** #43–47 calculator, unit, timezone and currency conversion and comma after mentions. #13 repeat and #16 hide keyboard on scroll remain deferred.
- **Privacy review.** Exclude ghost mode from implementation. Preserve read, typing and online status, content expiry and sponsored messages under [Telegram's API terms](https://core.telegram.org/api/terms).
- **Open decisions.** #49 admin shortcuts undecided, #53 seek duration unselected, #56 already supported. Part 3 exploration is deferred. Other declined options stay out.
