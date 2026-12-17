package org.telegram.ui.ygram;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.FrameLayout;

import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.ygram.StarRef;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.MainTabsActivity;
import org.telegram.utils.glass.BaseFragmentSimpleGlass;
import org.telegram.utils.glass.source.GlassSourceRenderNode;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeSet;

/** Only the visible page is resolved. Fetching originals never marks a dialog read. */
public class StarredMessagesActivity extends UniversalFragment implements NotificationCenter.NotificationCenterDelegate {
    /** Only the embedded page shares its scrolling backdrop with the main tabs. */
    public static class Tab extends StarredMessagesActivity implements MainTabsActivity.TabFragmentDelegate {
        @Override protected boolean useSimpleActionBar() { return true; }
        @Override public boolean isSupportEdgeToEdge() { return true; }
        @Override public boolean drawEdgeNavigationBar() { return false; }
        @Override protected RecyclerListView getListViewForSimpleGlass() { return listView; }

        @Override public View createView(Context context) {
            setHasOwnBackground(true);
            View root = super.createView(context);
            listView.setSections();
            listView.setSectionsDrawBackground(true);
            return root;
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
            // Keep the page full-height. Only the last row needs clearance for the floating tabs.
            int top = simpleActionBar.getOccupyStatusBar() ? Math.max(mSystemInsets.top, AndroidUtilities.statusBarHeight) : mSystemInsets.top;
            tabs.setTranslationY(org.telegram.ui.Components.SharedMediaLayout.getPagesTabsTop(
                    top + ActionBar.getCurrentActionBarHeight()));
            BaseFragmentSimpleGlass.setListViewParams(listView, top + AndroidUtilities.dp(48), mSystemInsets.bottom,
                    ActionBar.getCurrentActionBarHeight(), AndroidUtilities.dp(DialogsActivity.MAIN_TABS_HEIGHT_WITH_MARGINS));
        }

        @Override public GlassSourceRenderNode getGlassSource() {
            return getBaseSimpleGlass().getGlassSource();
        }

        @Override public GlassSourceRenderNode getFrostedGlassSource() {
            return getBaseSimpleGlass().getFrostedGlassSource();
        }
    }

    private static final int PAGE = 20, FILTER = -10, NEXT = -11, BACK = -12, RETRY = -13;
    private final ArrayList<StarRef> page = new ArrayList<>();
    private final TreeSet<String> categories = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
    private final Map<StarRef, MessageObject> previews = new LinkedHashMap<>();
    private final ArrayList<Integer> requests = new ArrayList<>();
    private String filter;
    private int mediaTab;
    private String query = "";
    private org.telegram.ui.ActionBar.ActionBarMenuItem categoryMenu;
    protected org.telegram.ui.Components.ScrollSlidingTextTabStrip tabs;

    @Override public View createView(Context context) {
        View root = super.createView(context);
        tabs = new org.telegram.ui.Components.ScrollSlidingTextTabStrip(context, getResourceProvider());
        tabs.setColors(Theme.key_profile_tabSelectedLine, Theme.key_profile_tabSelectedText,
                Theme.key_profile_tabText, Theme.key_profile_tabSelector);
        tabs.setUseMinimalWidth(true);
        tabs.setInitialTabId(mediaTab);
        tabs.setDelegate(new org.telegram.ui.Components.ScrollSlidingTextTabStrip.ScrollSlidingTabStripDelegate() {
            @Override public void onPageSelected(int id, boolean forward) {
                mediaTab = id;
                listView.adapter.update(false);
                listView.scrollToPosition(0);
            }
            @Override public void onPageScrolled(float progress) {}
        });
        int[] labels = {R.string.SavedDialogsTab, R.string.SharedMediaTab2, R.string.SharedFilesTab2, R.string.SharedLinksTab2};
        for (int i = 0; i < labels.length; i++) tabs.addTextTab(i, org.telegram.messenger.LocaleController.getString(labels[i]));
        tabs.finishAddingTabs();
        tabs.animationDuration = 320;
        tabs.setPadding(0, AndroidUtilities.dp(7), 0, AndroidUtilities.dp(7));
        tabs.setClipToPadding(false);
        if (simpleActionBar != null) {
            org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable glass = getBaseSimpleGlass().factory.create(tabs,
                    org.telegram.ui.Components.blur3.drawable.color.impl.BlurredBackgroundProviderImpl.simpleActionBar(getResourceProvider()));
            glass.setRadius(AndroidUtilities.dp(18));
            glass.setPadding(AndroidUtilities.dp(6.666f));
            tabs.setBlurredBackground(glass);
            tabs.setOpen(true);
            org.telegram.ui.ActionBar.ActionBarMenuItem search = simpleActionBar.createMenu()
                    .addItem(-14, R.drawable.outline_header_search).setIsSearchField(true);
            search.setSearchFieldHint(label(R.string.YGramStarPageSearch));
            search.setActionBarMenuItemSearchListener(new org.telegram.ui.ActionBar.ActionBarMenuItem.ActionBarMenuItemSearchListener() {
                @Override public void onTextChanged(android.widget.EditText text) { searchPage(text.getText().toString()); }
                @Override public void onSearchCollapse() { searchPage(""); }
            });
        }
        ((FrameLayout) root).addView(tabs, LayoutHelper.createFrame(LayoutHelper.WRAP_CONTENT, 50,
                android.view.Gravity.TOP | android.view.Gravity.CENTER_HORIZONTAL));
        if (simpleActionBar == null) listView.setPadding(0, AndroidUtilities.dp(48), 0, 0);
        categoryMenu = simpleActionBar != null ? simpleActionBar.createMenu().addItem(FILTER, R.drawable.ic_ab_other)
                : actionBar.createMenu().addItem(FILTER, R.drawable.ic_ab_other);
        categoryMenu.setContentDescription(label(R.string.YGramStarCategory));
        updateCategories();
        return root;
    }

    private void updateCategories() {
        if (categoryMenu == null || categoryMenu.isSubMenuShowing()) return;
        categoryMenu.removeAllSubItems();
        addCategory(null);
        addCategory("");
        for (String name : categories) addCategory(name);
    }

    private void addCategory(String name) {
        org.telegram.ui.ActionBar.ActionBarMenuSubItem row = categoryMenu.addSubItem(0, 0, category(name), true);
        row.setChecked(java.util.Objects.equals(name, filter));
        row.setOnClickListener(v -> {
            categoryMenu.closeSubMenu();
            if (!valid() || java.util.Objects.equals(name, filter)) return;
            filter = name;
            offset = 0;
            reload();
            listView.scrollToPosition(0);
        });
    }

    private void searchPage(String value) {
        query = value.trim().toLowerCase(java.util.Locale.ROOT);
        if (listView != null) listView.adapter.update(false);
    }

    private boolean matchesTab(MessageObject message) {
        if (!query.isEmpty()) {
            if (message == null) return false;
            long id = message.getDialogId();
            TLObject peer = id > 0 ? getMessagesController().getUser(id) : getMessagesController().getChat(-id);
            String title = peer == null ? "" : org.telegram.messenger.DialogObject.getDialogTitle(peer);
            String text = title + " " + message.messageOwner.message;
            if (!text.toLowerCase(java.util.Locale.ROOT).contains(query)) return false;
        }
        if (mediaTab == 0) return true;
        if (message == null) return false;
        if (mediaTab == 1) return message.isPhoto() || message.isVideo();
        if (mediaTab == 2) return message.getDocument() != null && !message.isVideo() && !message.isSticker();
        if (message.messageOwner.media instanceof TLRPC.TL_messageMediaWebPage) return true;
        for (TLRPC.MessageEntity entity : message.messageOwner.entities) {
            if (entity instanceof TLRPC.TL_messageEntityUrl || entity instanceof TLRPC.TL_messageEntityTextUrl) return true;
        }
        return false;
    }
    private int offset, generation, pending;
    private boolean more, active, indexLoaded;
    private long owner;

    private String label(int id) {
        return ApplicationLoader.applicationContext.getString(id);
    }

    @Override protected CharSequence getTitle() {
        return label(R.string.YGramStars);
    }

    @Override public boolean onFragmentCreate() {
        if (!super.onFragmentCreate()) return false;
        owner = getUserConfig().getClientUserId();
        getNotificationCenter().addObserver(this, NotificationCenter.messagesDeleted);
        getNotificationCenter().addObserver(this, NotificationCenter.replaceMessagesObjects);
        getNotificationCenter().addObserver(this, NotificationCenter.chatInfoDidLoad);
        getNotificationCenter().addObserver(this, NotificationCenter.userInfoDidLoad);
        return true;
    }

    @Override public void onResume() {
        super.onResume();
        active = true;
        if (!valid()) {
            page.clear();
            previews.clear();
            return;
        }
        // Recheck permissions before the previous rows can be drawn again.
        if (previews.keySet().removeAll(revokedPreviews())) listView.adapter.update(false);
        reload();
    }

    private ArrayList<StarRef> revokedPreviews() {
        ArrayList<StarRef> stale = new ArrayList<>();
        for (StarRef ref : previews.keySet()) {
            TLRPC.Chat chat = ref.dialog < 0 ? getMessagesController().getChat(-ref.dialog) : null;
            if (getMessagesController().isPeerNoForwards(ref.dialog)
                    || ref.dialog < 0 && ChatObject.isNotInChat(chat) && (chat == null || !ChatObject.isPublic(chat))
                    || !MessageTools.canKeep(previews.get(ref).messageOwner)) stale.add(ref);
        }
        return stale;
    }

    private void cancelRequests() {
        generation++;
        for (int token : requests) getConnectionsManager().cancelRequest(token, true);
        requests.clear();
        pending = 0;
    }

    @Override public void onPause() {
        active = false;
        cancelRequests();
        super.onPause();
    }

    @Override public void onFragmentDestroy() {
        active = false;
        cancelRequests();
        previews.clear();
        page.clear();
        getNotificationCenter().removeObserver(this, NotificationCenter.messagesDeleted);
        getNotificationCenter().removeObserver(this, NotificationCenter.replaceMessagesObjects);
        getNotificationCenter().removeObserver(this, NotificationCenter.chatInfoDidLoad);
        getNotificationCenter().removeObserver(this, NotificationCenter.userInfoDidLoad);
        super.onFragmentDestroy();
    }

    @Override public void didReceivedNotification(int id, int account, Object... args) {
        if (account != currentAccount || page.isEmpty() || owner != getUserConfig().getClientUserId()) return;
        boolean affected = false;
        if (id == NotificationCenter.messagesDeleted && args[0] instanceof ArrayList) {
            long channel = args.length > 1 && args[1] instanceof Number ? ((Number) args[1]).longValue() : 0;
            for (StarRef ref : page) {
                if (channel != 0 && ref.dialog != -channel) continue;
                if (channel == 0 && ref.dialog < 0 && ChatObject.isChannel(getMessagesController().getChat(-ref.dialog))) continue;
                if (((ArrayList<?>) args[0]).contains(ref.message)) {
                    previews.remove(ref);
                    affected = true;
                }
            }
        } else if (id == NotificationCenter.replaceMessagesObjects && args.length > 1
                && args[0] instanceof Long && args[1] instanceof ArrayList) {
            for (Object changed : (ArrayList<?>) args[1]) {
                if (!(changed instanceof MessageObject)) continue;
                for (StarRef ref : page) {
                    if (ref.dialog == (Long) args[0] && ref.message == ((MessageObject) changed).getId()) {
                        previews.remove(ref);
                        affected = true;
                    }
                }
            }
        } else if (id == NotificationCenter.chatInfoDidLoad || id == NotificationCenter.userInfoDidLoad) {
            affected = previews.keySet().removeAll(revokedPreviews());
        }
        if (affected) {
            if (listView != null) listView.adapter.update(false);
            if (valid()) reload();
        }
    }

    private boolean valid() {
        return active && owner != 0 && currentAccount == UserConfig.selectedAccount
                && getUserConfig().getClientUserId() == owner && listView != null;
    }

    private void reload() {
        if (!valid()) return;
        cancelRequests();
        int load = generation;
        UserConfig config = getUserConfig();
        org.telegram.messenger.Utilities.searchQueue.postRunnable(() -> {
            ArrayList<StarRef> refs = Stars.list(config, owner);
            AndroidUtilities.runOnUIThread(() -> {
                if (valid() && load == generation) display(refs);
            });
        });
    }

    private void display(ArrayList<StarRef> refs) {
        indexLoaded = true;
        categories.clear();
        for (StarRef ref : refs) {
            if (!ref.category.isEmpty()) categories.add(ref.category);
        }
        if (filter != null && !filter.isEmpty() && !categories.contains(filter)) filter = null;
        updateCategories();
        ArrayList<StarRef> matching = new ArrayList<>();
        for (StarRef ref : refs) {
            if (filter != null && !filter.equalsIgnoreCase(ref.category)) continue;
            matching.add(ref);
        }
        if (offset >= matching.size()) offset = 0;
        more = matching.size() > offset + PAGE;
        page.clear();
        page.addAll(matching.subList(offset, Math.min(matching.size(), offset + PAGE)));
        previews.keySet().retainAll(page);
        previews.keySet().removeAll(revokedPreviews());
        ArrayList<Long> missing = new ArrayList<>();
        for (StarRef ref : page) {
            if (ref.dialog < 0 && getMessagesController().getChat(-ref.dialog) == null
                    && !missing.contains(-ref.dialog)) missing.add(-ref.dialog);
        }
        if (missing.isEmpty()) {
            resolvePage();
            return;
        }
        pending = 1;
        listView.adapter.update(false);
        int version = generation;
        org.telegram.messenger.MessagesStorage storage = getMessagesStorage();
        storage.getStorageQueue().postRunnable(() -> {
            ArrayList<TLRPC.Chat> chats = new ArrayList<>();
            for (long id : missing) {
                TLRPC.Chat chat = storage.getChat(id);
                if (chat != null) chats.add(chat);
            }
            AndroidUtilities.runOnUIThread(() -> {
                if (!valid() || version != generation) return;
                getMessagesController().putChats(chats, true);
                resolvePage();
            });
        });
    }

    private void resolvePage() {
        Map<Long, ArrayList<StarRef>> groups = new LinkedHashMap<>();
        for (StarRef ref : page) {
            if (getMessagesController().isPeerNoForwards(ref.dialog)) continue;
            TLRPC.Chat chat = ref.dialog < 0 ? getMessagesController().getChat(-ref.dialog) : null;
            if (ref.dialog < 0 && ChatObject.isNotInChat(chat) && (chat == null || !ChatObject.isPublic(chat))) continue;
            long channel = ChatObject.isChannel(chat) ? -ref.dialog : 0;
            groups.computeIfAbsent(channel, key -> new ArrayList<>()).add(ref);
        }
        pending = groups.size();
        listView.adapter.update(false);
        for (Map.Entry<Long, ArrayList<StarRef>> group : groups.entrySet()) {
            fetch(group.getKey(), group.getValue(), generation);
        }
    }

    private void fetch(long channel, ArrayList<StarRef> refs, int version) {
        TLObject request;
        if (channel != 0) {
            TLRPC.TL_channels_getMessages req = new TLRPC.TL_channels_getMessages();
            req.channel = getMessagesController().getInputChannel(channel);
            for (StarRef ref : refs) req.id.add(ref.message);
            request = req;
        } else {
            TLRPC.TL_messages_getMessages req = new TLRPC.TL_messages_getMessages();
            for (StarRef ref : refs) req.id.add(ref.message);
            request = req;
        }
        int token = getConnectionsManager().sendRequest(request, (result, error) -> AndroidUtilities.runOnUIThread(() -> {
            if (!valid() || version != generation) return;
            for (StarRef ref : refs) previews.remove(ref);
            if (error == null && result instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages data = (TLRPC.messages_Messages) result;
                getMessagesController().putUsers(data.users, false);
                getMessagesController().putChats(data.chats, false);
                for (TLRPC.Message message : data.messages) {
                    if (!MessageTools.canKeep(message)) continue;
                    long dialog = MessageObject.getDialogId(message);
                    if (getMessagesController().isPeerNoForwards(dialog)) continue;
                    for (StarRef ref : refs) {
                        if (ref.dialog != dialog || ref.message != message.id) continue;
                        MessageObject object = new MessageObject(currentAccount, message, false, false);
                        if (!object.isHiddenSensitive() && !object.hasMediaSpoilers() && !object.isPaidSuggestedPostProtected()) {
                            previews.put(ref, object);
                        }
                    }
                }
            }
            previews.keySet().removeAll(revokedPreviews());
            if (--pending == 0) requests.clear();
            listView.adapter.update(false);
        }));
        requests.add(token);
        getConnectionsManager().bindRequestToGuid(token, classGuid);
    }

    private String category(String name) {
        return name == null ? label(R.string.YGramStarAll) : name.isEmpty() ? label(R.string.YGramStarLoose) : name;
    }

    @Override protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        if (page.isEmpty()) {
            if (indexLoaded) {
                String title = label(filter == null ? R.string.YGramNothingStarred : R.string.YGramEmptyCategory);
                items.add(UItem.asCenterShadow(AndroidUtilities.replaceTags("**" + title + "**\n\n"
                        + label(filter == null ? R.string.YGramStarEmpty : R.string.YGramChooseAll))));
            }
            return;
        }
        if (filter != null) items.add(UItem.asButton(FILTER, category(filter)));
        int shown = 0;
        if (offset > 0) items.add(UItem.asButton(BACK, label(R.string.YGramStarPrev)));
        for (int i = 0; i < page.size(); i++) {
            MessageObject message = previews.get(page.get(i));
            if (!matchesTab(message)) continue;
            if (shown++ == 0 && page.get(i).pinned != 0) items.add(UItem.asHeader(label(R.string.PinnedMessages)));
            if (i > 0 && page.get(i - 1).pinned != 0 && page.get(i).pinned == 0 && shown > 1) {
                items.add(UItem.asHeader(label(R.string.YGramOtherStars)));
            }
            if (message != null) items.add(UItem.asSearchMessage(i + 1, message));
            else items.add(UItem.asButton(i + 1, label(pending > 0 ? R.string.Loading : R.string.YGramStarUnavailable)));
        }
        if (shown == 0) items.add(UItem.asCenterShadow(label(pending > 0 ? R.string.Loading : R.string.YGramStarPageEmpty)));
        if (more) items.add(UItem.asButton(NEXT, label(R.string.YGramStarNext)));
        if (pending == 0 && previews.size() < page.size()) items.add(UItem.asButton(RETRY, label(R.string.YGramStarRetry)));
    }

    @Override protected void onClick(UItem item, View view, int position, float x, float y) {
        if (!valid()) return;
        if (item.id == FILTER) categoryMenu.toggleSubMenu();
        else if (item.id == NEXT || item.id == BACK || item.id == RETRY) {
            if (item.id != RETRY) offset = Math.max(0, offset + (item.id == NEXT ? PAGE : -PAGE));
            reload();
            listView.scrollToPosition(0);
        } else if (item.id > 0 && item.id <= page.size()) {
            StarRef ref = page.get(item.id - 1);
            if (!previews.containsKey(ref) || getMessagesController().isPeerNoForwards(ref.dialog)) {
                if (pending == 0) actions(ref);
                return;
            }
            Bundle args = new Bundle();
            args.putLong(ref.dialog > 0 ? "user_id" : "chat_id", Math.abs(ref.dialog));
            args.putInt("message_id", ref.message);
            if (getMessagesController().checkCanOpenChat(args, this)) presentFragment(new ChatActivity(args));
        }
    }

    @Override protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        if (!valid() || item.id <= 0 || item.id > page.size()) return false;
        actions(page.get(item.id - 1));
        return true;
    }

    private void actions(StarRef ref) {
        showDialog(new AlertDialog.Builder(getParentActivity(), getResourceProvider()).setTitle(category(ref.category))
                .setItems(new String[]{ label(ref.pinned == 0 ? R.string.PinMessage : R.string.UnpinMessage),
                        label(R.string.YGramStarMove), label(R.string.YGramUnstar) }, (d, index) -> {
                    if (index == 0) togglePin(ref);
                    else if (index == 1) choose(ref);
                    else change(ref, null);
                }).create());
    }

    private void choose(StarRef ref) {
        ArrayList<String> names = new ArrayList<>();
        names.add("");
        names.addAll(categories);
        ArrayList<String> labels = new ArrayList<>();
        for (String name : names) labels.add(category(name));
        labels.add(label(R.string.YGramStarNew));
        showDialog(new AlertDialog.Builder(getParentActivity(), getResourceProvider())
                .setTitle(label(R.string.YGramStarMove))
                .setItems(labels.toArray(new String[0]), (d, index) -> {
                    if (!valid()) return;
                    if (index == names.size()) newCategory(ref);
                    else change(ref, names.get(index));
                }).create());
    }

    private void newCategory(StarRef ref) {
        Context context = getParentActivity();
        EditTextBoldCursor edit = new EditTextBoldCursor(context);
        edit.setSingleLine(true);
        edit.setTextSize(18);
        edit.setFilters(new InputFilter[]{new InputFilter.LengthFilter(36)});
        edit.setHintText(label(R.string.YGramStarHint));
        edit.setHintColor(Theme.getColor(Theme.key_dialogTextGray));
        edit.setTextColor(Theme.getColor(Theme.key_dialogTextBlack));
        FrameLayout box = new FrameLayout(context);
        box.addView(edit, LayoutHelper.createFrame(-1, 48, android.view.Gravity.CENTER, 22, 0, 22, 8));
        showDialog(new AlertDialog.Builder(context, getResourceProvider()).setTitle(label(R.string.YGramStarNew))
                .setView(box).setNegativeButton(label(R.string.Cancel), null)
                .setPositiveButton(label(R.string.Done), (d, i) -> {
                    String name = edit.getText().toString().trim();
                    if (!name.isEmpty()) change(ref, name);
                }).create());
        edit.requestFocus();
        AndroidUtilities.showKeyboard(edit);
    }

    private void togglePin(StarRef ref) {
        if (!valid()) return;
        SharedPreferences prefs = getUserConfig().getStarPreferences();
        String key = StarRef.key(owner, ref.dialog, ref.message);
        if (!prefs.contains(key)) return;
        String index = StarRef.pinsKey(owner);
        java.util.Set<String> pins = new java.util.HashSet<>(prefs.getStringSet(index, java.util.Collections.emptySet()));
        if (!pins.remove(key)) {
            if (pins.size() >= StarRef.MAX_PINS) {
                showDialog(new AlertDialog.Builder(getParentActivity(), getResourceProvider())
                        .setTitle(label(R.string.YGramStars)).setMessage(label(R.string.YGramPinLimit))
                        .setPositiveButton(label(R.string.OK), null).create());
                return;
            }
            pins.add(key);
            offset = 0;
            listView.scrollToPosition(0);
        }
        prefs.edit().putStringSet(index, pins).apply();
        reload();
    }

    private void change(StarRef ref, String category) {
        if (!valid()) return;
        String key = StarRef.key(owner, ref.dialog, ref.message);
        SharedPreferences prefs = getUserConfig().getStarPreferences();
        if (!ref.value().equals(prefs.getString(key, null))) return;
        SharedPreferences.Editor editor = prefs.edit();
        if (category == null) {
            editor.remove(key);
            Stars.removePin(prefs, editor, owner, key);
        }
        else editor.putString(key, new StarRef(ref.dialog, ref.message, ref.added, category).value());
        editor.apply();
        reload();
    }
}
