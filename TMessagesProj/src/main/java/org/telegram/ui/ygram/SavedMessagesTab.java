package org.telegram.ui.ygram;

import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.ui.Cells.DialogCell;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.FragmentFloatingButton;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.MainTabsActivity;
import org.telegram.utils.glass.BaseFragmentSimpleGlass;
import org.telegram.utils.glass.source.GlassSourceRenderNode;

import java.util.ArrayList;
import java.util.List;

import static org.telegram.messenger.AndroidUtilities.dp;

/** A read-only projection of this account's self dialog. ChatActivity owns all editing and drafts. */
public final class SavedMessagesTab extends BaseFragment implements MainTabsActivity.TabFragmentDelegate,
        NotificationCenter.NotificationCenterDelegate {
    private static final int PAGE = 30;
    private boolean byChat = true;
    private final ArrayList<SavedMessagesController.SavedDialog> chats = new ArrayList<>();

    private SavedMessagesController sources() { return getMessagesController().getSavedMessagesController(); }

    private void refreshChats() {
        chats.clear();
        chats.addAll(sources().allDialogs);
        if (byChat) render();
    }

    private void switchMode(boolean grouped) {
        if (!valid() || byChat == grouped) return;
        byChat = grouped;
        listView.setAdapter(new FeedAdapter());
        render();
        loadMore();
        onParentScrollToTop();
    }
    private static final int[] EVENTS = {
            NotificationCenter.savedMessagesDialogsUpdate,
            NotificationCenter.messagesDidLoad, NotificationCenter.loadingMessagesFailed,
            NotificationCenter.messagesDeleted, NotificationCenter.removeAllMessagesFromDialog,
            NotificationCenter.messageReceivedByServer, NotificationCenter.didReceiveNewMessages,
            NotificationCenter.replaceMessagesObjects
    };
    private final SavedHistory<MessageObject> history = new SavedHistory<>();
    private final ArrayList<MessageObject> posts = new ArrayList<>();
    private RecyclerListView listView;
    private LinearLayoutManager layout;
    private FragmentFloatingButton compose;
    private TextView status;
    private long owner;
    private int request;
    private boolean loading, failed, disposed;

    @Override protected boolean useSimpleActionBar() { return true; }
    @Override public boolean isSupportEdgeToEdge() { return true; }
    @Override public boolean drawEdgeNavigationBar() { return false; }
    @Override protected RecyclerListView getListViewForSimpleGlass() { return listView; }
    @Override public GlassSourceRenderNode getGlassSource() { return getBaseSimpleGlass().getGlassSource(); }
    @Override public GlassSourceRenderNode getFrostedGlassSource() { return getBaseSimpleGlass().getFrostedGlassSource(); }

    @Override public boolean onFragmentCreate() {
        if (!super.onFragmentCreate()) return false;
        owner = getUserConfig().getClientUserId();
        for (int event : EVENTS) getNotificationCenter().addObserver(this, event);
        return true;
    }

    @Override public void onFragmentDestroy() {
        disposed = true;
        for (int event : EVENTS) getNotificationCenter().removeObserver(this, event);
        history.clear();
        chats.clear();
        posts.clear();
        super.onFragmentDestroy();
    }

    private boolean valid() {
        return !disposed && currentAccount == UserConfig.selectedAccount && owner != 0
                && owner == getUserConfig().getClientUserId();
    }

    @Override public View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout content = new FrameLayout(context);
        fragmentView = content;
        content.setBackgroundColor(getThemedColor(Theme.key_windowBackgroundGray));
        simpleActionBar.setTitle(LocaleController.getString(R.string.SavedMessages));
        listView = new RecyclerListView(context, getResourceProvider());
        listView.setLayoutManager(layout = new LinearLayoutManager(context));
        listView.setItemAnimator(null);
        listView.setAdapter(new FeedAdapter());
        listView.setOnItemClickListener((view, position) -> {
            if (!valid() || isPaused() || position <= 0) return;
            int index = position - 1;
            if (byChat && index < chats.size()) {
                Bundle args = new Bundle();
                args.putLong("user_id", owner);
                args.putInt("chatMode", ChatActivity.MODE_SAVED);
                ChatActivity chat = new ChatActivity(args);
                chat.setSavedDialog(chats.get(index).dialogId);
                presentFragment(chat);
            } else if (!byChat && index < posts.size()) openChat(posts.get(index).getId());
        });
        listView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override public void onScrolled(RecyclerView view, int dx, int dy) {
                if (dy >= 0 && !failed && layout.findLastVisibleItemPosition() >= (byChat ? chats : posts).size() - 5) loadMore();
            }
        });
        content.addView(listView, LayoutHelper.createFrame(-1, -1));
        status = new TextView(context);
        status.setGravity(Gravity.CENTER);
        status.setTextSize(16);
        status.setPadding(dp(16), dp(16), dp(16), dp(16));
        status.setTextColor(getThemedColor(Theme.key_windowBackgroundWhiteGrayText));
        status.setOnClickListener(v -> { if (byChat || failed) loadMore(); });
        content.addView(status, LayoutHelper.createFrame(-2, -2, Gravity.CENTER));
        compose = new FragmentFloatingButton(context, getResourceProvider());
        compose.setImageResource(R.drawable.msg_edit);
        compose.setContentDescription(context.getString(R.string.YGramComposeSaved));
        compose.setOnClickListener(v -> openChat(0));
        compose.setButtonVisible(true, false);
        content.addView(compose, FragmentFloatingButton.createDefaultLayoutParamsBig());
        updateStatus();
        return content;
    }

    @Override protected void onViewCreated(View view) {
        super.onViewCreated(view);
        applyListInsets();
        ViewCompat.setOnApplyWindowInsetsListener(view, (v, insets) -> {
            mSystemInsets = AndroidUtilities.getDefaultWindowInsets(insets, false);
            applyListInsets();
            return WindowInsetsCompat.CONSUMED;
        });
    }

    private void applyListInsets() {
        int tabs = dp(DialogsActivity.MAIN_TABS_HEIGHT_WITH_MARGINS);
        compose.setTranslationY(-mSystemInsets.bottom - tabs);
        BaseFragmentSimpleGlass.setListViewParams(listView, mSystemInsets.top, mSystemInsets.bottom,
                ActionBar.getCurrentActionBarHeight(), tabs + dp(84));
    }

    @Override public void onParentScrollToTop() {
        layout.scrollToPositionWithOffset(0, 0);
    }

    private void openChat(int messageId) {
        if (!valid() || isPaused()) return;
        Bundle args = new Bundle();
        args.putLong("user_id", owner);
        if (messageId > 0) args.putInt("message_id", messageId);
        presentFragment(new ChatActivity(args));
    }

    @Override public void onResume() {
        super.onResume();
        if (byChat && valid()) {
            refreshChats();
            if (chats.isEmpty() || layout.findLastVisibleItemPosition() >= chats.size() - 5) loadMore();
            return;
        }
        if (posts.isEmpty() || failed || layout.findLastVisibleItemPosition() >= posts.size() - 6) loadMore();
    }

    private void loadMore() {
        if (!valid() || isPaused()) return;
        if (byChat) {
            if (!sources().dialogsEndReached && !sources().isLoading()) sources().loadDialogs(false);
            updateStatus();
            return;
        }
        if (loading || history.atEnd()) return;
        loading = true;
        failed = false;
        updateStatus();
        getMessagesController().loadMessages(owner, 0, false, PAGE, history.offset(), 0, history.fromCache(), 0, classGuid,
                0, 0, ChatActivity.MODE_DEFAULT, 0L, 0, ++request, false);
    }

    private void updateStatus() {
        if (status == null) return;
        if (byChat) {
            status.setVisibility(chats.isEmpty() ? View.VISIBLE : View.GONE);
            status.setClickable(!sources().dialogsEndReached);
            status.setText(sources().dialogsEndReached ? status.getContext().getString(R.string.YGramNoSaved)
                    : LocaleController.getString(sources().isLoading() ? R.string.Loading : R.string.Retry));
            return;
        }
        status.setVisibility(posts.isEmpty() || failed ? View.VISIBLE : View.GONE);
        status.setClickable(failed);
        status.setText(failed ? LocaleController.getString(R.string.Retry) : history.atEnd()
                ? status.getContext().getString(R.string.YGramNoSaved) : LocaleController.getString(R.string.Loading));
    }

    private void render() {
        posts.clear();
        posts.addAll(history.newestFirst());
        if (listView != null) listView.getAdapter().notifyDataSetChanged();
        updateStatus();
    }

    private void put(MessageObject item) {
        if (item != null && item.currentAccount == currentAccount && item.getDialogId() == owner && item.getId() > 0 && !item.deleted && item.contentType == 0) {
            history.put(item.getId(), item);
        }
    }

    @SuppressWarnings("unchecked")
    @Override public void didReceivedNotification(int id, int account, Object... args) {
        if (account != currentAccount || !valid()) return;
        if (id == NotificationCenter.savedMessagesDialogsUpdate) {
            refreshChats();
        } else if (id == NotificationCenter.messagesDidLoad) {
            if ((long) args[0] != owner || (int) args[10] != classGuid || (int) args[11] != request || !loading) return;
            List<MessageObject> batch = (List<MessageObject>) args[2];
            int oldest = 0;
            for (MessageObject item : batch) {
                if (item.getDialogId() != owner || item.getId() <= 0) continue;
                if (oldest == 0 || item.getId() < oldest) oldest = item.getId();
                put(item);
            }
            loading = false;
            boolean cached = (boolean) args[3];
            history.finishPage(oldest, cached, (boolean) args[9] || (!cached && batch.size() < PAGE));
            render();
            if (posts.isEmpty() || !history.fromCache()) loadMore();
        } else if (id == NotificationCenter.loadingMessagesFailed) {
            if ((int) args[0] != classGuid || !loading) return;
            loading = false;
            failed = true;
            updateStatus();
        } else if (id == NotificationCenter.messagesDeleted) {
            if ((long) args[1] != 0 || (boolean) args[2]) return;
            boolean changed = false;
            for (int key : (List<Integer>) args[0]) changed |= history.remove(key);
            if (changed) {
                render();
                if (posts.isEmpty()) loadMore();
            }
        } else if (id == NotificationCenter.removeAllMessagesFromDialog) {
            if ((long) args[0] != owner) return;
            request++;
            loading = failed = false;
            history.clear();
            render();
        } else if (id == NotificationCenter.messageReceivedByServer) {
            if ((long) args[3] != owner || (boolean) args[6] || args[2] == null) return;
            put(new MessageObject(currentAccount, (org.telegram.tgnet.TLRPC.Message) args[2], true, true));
            render();
        } else if ((long) args[0] == owner) {
            if (id == NotificationCenter.didReceiveNewMessages && ((boolean) args[2] || (int) args[3] != ChatActivity.MODE_DEFAULT)) return;
            for (MessageObject item : (List<MessageObject>) args[1]) {
                if (id == NotificationCenter.didReceiveNewMessages || history.contains(item.getId())) put(item);
            }
            render();
        }
    }

    private final class FeedAdapter extends RecyclerListView.SelectionAdapter {
        @Override public boolean isEnabled(RecyclerView.ViewHolder holder) { return true; }
        @Override public int getItemCount() { return 1 + (byChat ? chats.size() : posts.size()); }
        @Override public int getItemViewType(int position) { return position == 0 ? 2 : byChat ? 1 : 0; }

        @Override public RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup parent, int type) {
            Context context = parent.getContext();
            if (type == 2) {
                CategoryStrip strip = new CategoryStrip(context);
                strip.add(context.getString(R.string.YGramByChat), byChat, () -> switchMode(true));
                strip.add(context.getString(R.string.YGramPosts), !byChat, () -> switchMode(false));
                return new RecyclerListView.Holder(strip);
            }
            if (type == 1) {
                DialogCell cell = new DialogCell(null, context, false, true, currentAccount, getResourceProvider()) {
                    @Override public boolean isForumCell() { return false; }
                };
                cell.isSavedDialog = true;
                cell.setBackgroundColor(getThemedColor(Theme.key_windowBackgroundWhite));
                return new RecyclerListView.Holder(cell);
            }
            android.widget.LinearLayout row = new android.widget.LinearLayout(context);
            row.setOrientation(android.widget.LinearLayout.VERTICAL);
            row.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            row.addView(new ChatActionCell(context, false, getResourceProvider()), LayoutHelper.createLinear(-1, -2));
            ChatMessageCell cell = new ChatMessageCell(context, currentAccount, false, null, getResourceProvider());
            cell.isChat = true;
            cell.setDelegate(new ChatMessageCell.ChatMessageCellDelegate() {
                @Override public boolean canPerformActions() { return false; }
            });
            row.addView(cell, LayoutHelper.createLinear(-1, -2));
            return new RecyclerListView.Holder(row);
        }

        @Override public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            if (position == 0) return;
            position--;
            if (byChat) {
                DialogCell cell = (DialogCell) holder.itemView;
                SavedMessagesController.SavedDialog chat = chats.get(position);
                cell.setDialog(chat.dialogId, chat.message, chat.getDate(), false, false);
                cell.isSavedDialogCell = true;
                cell.useSeparator = position + 1 < chats.size();
                return;
            }
            MessageObject post = posts.get(position);
            android.widget.LinearLayout row = (android.widget.LinearLayout) holder.itemView;
            ChatActionCell date = (ChatActionCell) row.getChildAt(0);
            boolean first = position == 0 || posts.get(position - 1).dateKeyInt != post.dateKeyInt;
            date.setVisibility(first ? View.VISIBLE : View.GONE);
            if (first) date.setCustomDate(post.messageOwner.date, false, false);
            ((ChatMessageCell) row.getChildAt(1)).setMessageObject(post, null, false, false, false);
        }
    }
}
