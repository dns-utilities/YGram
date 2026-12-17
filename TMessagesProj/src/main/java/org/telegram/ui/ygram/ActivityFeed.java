package org.telegram.ui.ygram;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;

/** A read-only, account-local window on the existing message cache. */
public class ActivityFeed extends MediaListFragment implements NotificationCenter.NotificationCenterDelegate {
    private static final int MENTION = 1, REPLY = 2, REACTION = 3, MORE = -50, RETRY = -51;
    private static final int[] EVENTS = {NotificationCenter.didReceiveNewMessages, NotificationCenter.messagesRead,
            NotificationCenter.messagesReadContent, NotificationCenter.didUpdateReactions,
            NotificationCenter.messagesDeleted, NotificationCenter.replaceMessagesObjects, NotificationCenter.chatInfoDidLoad};
    private static final class Entry {
        final TLRPC.Message message;
        final long actor;
        final int date, type;
        final boolean unread;
        final String emoji;
        MessageObject preview;
        Entry(TLRPC.Message message, long actor, int date, int type, boolean unread, String emoji) {
            this.message = message;
            this.actor = actor;
            this.date = date;
            this.type = type;
            this.unread = unread;
            this.emoji = emoji;
        }
    }

    private final boolean tab;
    private final ArrayList<Entry> events = new ArrayList<>(), visible = new ArrayList<>();
    private int page, limit = 32, shown = 150;
    private volatile int generation;
    private boolean active, unread, more, loading, failed, refreshQueued;
    private long owner, onlyChat;
    private final Runnable refresh = this::read;

    public ActivityFeed(boolean tab) { this.tab = tab; }
    @Override protected boolean embedded() { return tab; }
    @Override protected CharSequence getTitle() { return label(R.string.YGramActivity); }
    @Override protected String[] tabLabels() {
        return new String[]{label(R.string.YGramFeedAll), label(R.string.YGramFeedMentions),
                label(R.string.YGramFeedReplies), label(R.string.YGramFeedReactions)};
    }
    @Override protected int selectedPage() { return page; }
    @Override protected void selectPage(int id) { page = id; listView.adapter.update(false); }

    @Override public View createView(Context context) {
        View root = super.createView(context);
        ActionBarMenuItem menu = simpleActionBar.createMenu().addItem(-52, R.drawable.ic_ab_other);
        ActionBarMenuSubItem check = menu.addSubItem(1, 0, label(R.string.YGramFeedUnread), true);
        check.setChecked(unread);
        check.setOnClickListener(v -> {
            unread = !unread;
            check.setChecked(unread);
            menu.closeSubMenu();
            selectPage(page);
            listView.scrollToPosition(0);
        });
        menu.addSubItem(2, 0, label(R.string.YGramFeedRefresh)).setOnClickListener(v -> {
            menu.closeSubMenu();
            read();
        });
        return root;
    }

    @Override public boolean onFragmentCreate() {
        if (!super.onFragmentCreate()) return false;
        owner = getUserConfig().getClientUserId();
        return owner != 0;
    }

    @Override public void onResume() {
        super.onResume();
        if (active) return;
        active = true;
        for (int event : EVENTS) getNotificationCenter().addObserver(this, event);
        read();
    }

    private void stop() {
        if (!active) return;
        active = loading = refreshQueued = false;
        generation++;
        AndroidUtilities.cancelRunOnUIThread(refresh);
        for (int event : EVENTS) getNotificationCenter().removeObserver(this, event);
    }
    @Override public void onPause() { stop(); super.onPause(); }
    @Override public void onFragmentDestroy() { stop(); super.onFragmentDestroy(); }
    @Override public void didReceivedNotification(int id, int account, Object... args) {
        if (!active || account != currentAccount || refreshQueued) return;
        refreshQueued = true;
        if (!loading) AndroidUtilities.runOnUIThread(refresh, 500);
    }

    private boolean allowed(long id) {
        if (id == owner || !(DialogObject.isUserDialog(id) || DialogObject.isChatDialog(id))) return false;
        if (id < 0 && ChatObject.isNotInChat(getMessagesController().getChat(-id))) return false;
        return !getMessagesController().isPeerNoForwards(id);
    }

    private void read() {
        if (!active || listView == null || currentAccount != UserConfig.selectedAccount
                || owner != getUserConfig().getClientUserId()) return;
        if (loading) { refreshQueued = true; return; }
        AndroidUtilities.cancelRunOnUIThread(refresh);
        refreshQueued = failed = more = false;
        loading = true;
        int token = ++generation;
        events.removeIf(e -> !allowed(e.message.dialog_id));
        listView.adapter.update(false);
        ArrayList<Long> ids = new ArrayList<>();
        HashSet<Long> seen = new HashSet<>();
        for (TLRPC.Dialog d : getMessagesController().getAllDialogs()) {
            if (!allowed(d.id) || !seen.add(d.id)) continue;
            if (ids.size() == limit) { more = true; break; }
            ids.add(d.id);
        }
        scan(getMessagesStorage(), ids, new ArrayList<>(), 0, token);
    }

    // Yield the storage queue every four chats so normal chat loads never wait for the whole scan.
    private void scan(MessagesStorage storage, ArrayList<Long> ids, ArrayList<Entry> result, int start, int token) {
        storage.getStorageQueue().postRunnable(() -> {
            if (token != generation) return;
            int end = Math.min(ids.size(), start + 4);
            try {
                for (int i = start; i < end; i++) readChat(storage, ids.get(i), result);
                if (end < ids.size()) {
                    scan(storage, ids, result, end, token);
                    return;
                }
                result.sort((a, b) -> Integer.compare(b.date, a.date));
                AndroidUtilities.runOnUIThread(() -> publish(token, result));
            } catch (Exception ex) {
                AndroidUtilities.runOnUIThread(() -> publish(token, null));
            }
        });
    }

    private void publish(int token, ArrayList<Entry> result) {
        if (!active || token != generation || currentAccount != UserConfig.selectedAccount
                || owner != getUserConfig().getClientUserId()) return;
        loading = false;
        failed = result == null;
        events.clear();
        if (!failed) for (Entry e : result) if (allowed(e.message.dialog_id)) events.add(e);
        listView.adapter.update(false);
        if (refreshQueued) AndroidUtilities.runOnUIThread(refresh, 600);
    }

    private void readChat(MessagesStorage storage, long dialog, ArrayList<Entry> result) throws Exception {
        SQLiteCursor rows = storage.getDatabase().queryFinalized(
                "SELECT m.mid,m.data,m.read_state,m.out,m.mention,m.date,m.thread_reply_id " +
                "FROM messages_v2 m WHERE m.uid=? AND m.mid>0 AND m.ttl=0 ORDER BY m.date DESC,m.mid DESC LIMIT 80", dialog);
        try {
            while (rows.next()) {
                boolean out = rows.intValue(3) != 0;
                boolean mention = rows.intValue(4) != 0;
                // thread_reply_id can point to the topic root. The actual parent is in the TL header.
                if (!out && !mention && rows.intValue(6) == 0) continue;
                NativeByteBuffer data = rows.byteBufferValue(1);
                if (data == null) continue;
                TLRPC.Message m;
                try { m = TLRPC.Message.TLdeserialize(data, data.readInt32(false), false); }
                finally { data.reuse(); }
                if (m == null || m.action != null) continue;
                m.id = rows.intValue(0);
                m.dialog_id = dialog;
                m.date = rows.intValue(5);
                MessageObject.setUnreadFlags(m, rows.intValue(2));
                if (!MessageTools.canKeep(m)) continue;
                if (!out) {
                    boolean reply = m.reply_to != null && m.reply_to.reply_to_msg_id > 0
                            && MessageObject.getReplyToDialogId(m) == dialog
                            && storage.getDatabase().executeInt(
                                    "SELECT 1 FROM messages_v2 WHERE uid=? AND mid=? AND out=1",
                                    dialog, m.reply_to.reply_to_msg_id) != null;
                    if (!mention && !reply) continue;
                    long sender = DialogObject.getPeerDialogId(m.from_id);
                    if (sender == 0) sender = dialog;
                    if (sender == owner) continue;
                    result.add(new Entry(m, sender, m.date, reply ? REPLY : MENTION,
                            m.unread || mention && m.media_unread, ""));
                } else if (m.reactions != null && !m.reactions.reactions_as_tags) {
                    for (TLRPC.MessagePeerReaction r : m.reactions.recent_reactions) {
                        long actor = DialogObject.getPeerDialogId(r.peer_id);
                        if (actor == owner || actor == 0) continue;
                        String emoji = r.reaction instanceof TLRPC.TL_reactionEmoji
                                ? ((TLRPC.TL_reactionEmoji) r.reaction).emoticon : "";
                        result.add(new Entry(m, actor, r.date > 0 ? r.date : m.date, REACTION, r.unread, emoji));
                    }
                }
            }
        } finally { rows.dispose(); }
    }

    private String name(long id) {
        String text = DialogObject.getDialogTitle(id < 0 ? getMessagesController().getChat(-id) : getMessagesController().getUser(id));
        return android.text.TextUtils.isEmpty(text) ? label(R.string.YGramFeedUnknown) : text;
    }

    @Override protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        visible.clear();
        if (onlyChat != 0) items.add(UItem.asButton(-53, name(onlyChat), label(R.string.YGramFeedAll)));
        for (Entry e : events) {
            if (page != 0 && e.type != page || unread && !e.unread || onlyChat != 0 && onlyChat != e.message.dialog_id) continue;
            if (visible.size() == shown) {
                items.add(UItem.asButton(-54, label(R.string.YGramFeedMoreEvents)));
                break;
            }
            if (e.preview == null) e.preview = new MessageObject(currentAccount, e.message, false, false);
            if (e.preview.isHiddenSensitive() || e.preview.hasMediaSpoilers() || e.preview.isPaidSuggestedPostProtected()) continue;
            visible.add(e);
            int res = e.type == REACTION ? R.string.YGramFeedReacted : e.type == REPLY ? R.string.YGramFeedReply : R.string.YGramFeedMention;
            items.add(UItem.asHeader((e.unread ? "● " : "") + String.format(label(res), name(e.actor), e.emoji)));
            items.add(UItem.asSearchMessage(visible.size(), e.preview).onBind(view -> {
                if (view instanceof org.telegram.ui.Cells.DialogCell)
                    ((org.telegram.ui.Cells.DialogCell) view).setDialog(e.message.dialog_id, e.preview, e.date, false, false);
            }));
        }
        if (loading && visible.isEmpty()) items.add(UItem.asFlicker(1));
        else if (failed) items.add(UItem.asButton(RETRY, label(R.string.YGramFeedError)));
        else {
            if (visible.isEmpty()) items.add(UItem.asShadow(label(R.string.YGramFeedEmpty)));
            if (more) items.add(UItem.asButton(MORE, label(R.string.YGramFeedMore)));
        }
        items.add(UItem.asShadow(label(R.string.YGramFeedInfo)));
    }

    @Override protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == -54) { shown += 150; selectPage(page); return; }
        if (item.id == MORE) { limit += 32; read(); return; }
        if (item.id == RETRY) { read(); return; }
        if (item.id == -53) { onlyChat = 0; selectPage(page); return; }
        if (item.id <= 0 || item.id > visible.size()) return;
        TLRPC.Message message = visible.get(item.id - 1).message;
        if (!allowed(message.dialog_id)) return;
        Bundle args = new Bundle();
        args.putLong(message.dialog_id > 0 ? "user_id" : "chat_id", Math.abs(message.dialog_id));
        args.putInt("message_id", message.id);
        if (getMessagesController().checkCanOpenChat(args, this)) presentFragment(new ChatActivity(args));
    }

    @Override protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        if (item.id <= 0 || item.id > visible.size()) return false;
        onlyChat = onlyChat == 0 ? visible.get(item.id - 1).message.dialog_id : 0;
        selectPage(page);
        listView.scrollToPosition(0);
        return true;
    }
}
