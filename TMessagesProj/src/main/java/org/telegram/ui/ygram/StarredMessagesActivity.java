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
public class StarredMessagesActivity extends MediaListFragment implements NotificationCenter.NotificationCenterDelegate {
    public static class Tab extends StarredMessagesActivity {
        @Override protected boolean embedded() { return true; }
    }

    @Override protected boolean embedded() { return false; }
    @Override protected int selectedPage() { return mediaTab; }
    @Override protected String[] tabLabels() {
        return new String[]{ label(R.string.SavedDialogsTab), label(R.string.SharedMediaTab2),
                label(R.string.SharedFilesTab2), label(R.string.SharedLinksTab2) };
    }
    @Override protected void selectPage(int id) {
        mediaTab = id;
        offset = 0;
        reload();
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
    private boolean byChat = true;
    private final Map<String, org.telegram.ui.ActionBar.ActionBarMenuSubItem> checks = new LinkedHashMap<>();
    private org.telegram.ui.ActionBar.ActionBarMenuSubItem modeRow;

    @Override public View createView(Context context) {
        View root = super.createView(context);
        org.telegram.ui.ActionBar.ActionBarMenuItem search = simpleActionBar.createMenu()
                .addItem(-14, R.drawable.outline_header_search).setIsSearchField(true);
        search.setSearchFieldHint(label(R.string.YGramStarPageSearch));
        search.setActionBarMenuItemSearchListener(new org.telegram.ui.ActionBar.ActionBarMenuItem.ActionBarMenuItemSearchListener() {
            @Override public void onTextChanged(android.widget.EditText text) { searchPage(text.getText().toString()); }
            @Override public void onSearchCollapse() { searchPage(""); }
        });
        categoryMenu = simpleActionBar.createMenu().addItem(FILTER, R.drawable.ic_ab_other);
        categoryMenu.setContentDescription(label(R.string.YGramStarCategory));
        categoryMenu.setSubMenuDelegate(new org.telegram.ui.ActionBar.ActionBarMenuItem.ActionBarSubMenuItemDelegate() {
            @Override public void onShowSubMenu() { syncChecks(); }
            @Override public void onHideSubMenu() {}
        });
        updateCategories();
        return root;
    }

    private void updateCategories() {
        if (categoryMenu == null) return;
        if (categoryMenu.isSubMenuShowing()) { syncChecks(); return; }
        categoryMenu.removeAllSubItems();
        checks.clear();
        modeRow = categoryMenu.addSubItem(1, R.drawable.msg_discussion, label(byChat ? R.string.YGramStarViewAll : R.string.YGramStarViewChats));
        modeRow.setOnClickListener(v -> {
            categoryMenu.closeSubMenu();
            byChat = !byChat;
            offset = 0;
            reload();
            listView.scrollToPosition(0);
        });
        categoryMenu.addGap(2);
        addCategory(null);
        addCategory("");
        for (String name : categories) addCategory(name);
        syncChecks();
    }

    private void syncChecks() {
        if (modeRow != null) modeRow.setText(label(byChat ? R.string.YGramStarViewAll : R.string.YGramStarViewChats));
        for (Map.Entry<String, org.telegram.ui.ActionBar.ActionBarMenuSubItem> e : checks.entrySet())
            e.getValue().setChecked(filter == null ? e.getKey() == null : filter.equalsIgnoreCase(e.getKey()));
    }

    private void addCategory(String name) {
        org.telegram.ui.ActionBar.ActionBarMenuSubItem row = categoryMenu.addSubItem(3 + checks.size(), 0, category(name), true);
        checks.put(name, row);
        row.setOnClickListener(v -> {
            if (!valid()) return;
            filter = name;
            syncChecks();
            categoryMenu.closeSubMenu();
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
        ArrayList<StarRef> matching = StarRef.filter(refs, filter, byChat && mediaTab == 0);
        if (simpleActionBar != null) {
            String subtitle = filter != null ? category(filter) : byChat && mediaTab == 0
                    ? org.telegram.messenger.LocaleController.formatPluralString("SavedDialogsTabCount", matching.size())
                    : org.telegram.messenger.LocaleController.formatPluralString("Messages", matching.size());
            simpleActionBar.setSubtitle(subtitle);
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
        int shown = 0;
        if (offset > 0) items.add(UItem.asButton(BACK, label(R.string.YGramStarPrev)));
        for (int i = 0; i < page.size(); i++) {
            MessageObject message = previews.get(page.get(i));
            if (!matchesTab(message)) continue;
            shown++;
            if (message != null) {
                int index = i;
                items.add(UItem.asSearchMessage(i + 1, message).onBind(view -> {
                    if (!(view instanceof org.telegram.ui.Cells.DialogCell)) return;
                    org.telegram.ui.Cells.DialogCell cell = (org.telegram.ui.Cells.DialogCell) view;
                    cell.isSavedDialog = true;
                    cell.isSavedDialogCell = true;
                    cell.setDialog(message.getDialogId(), message, message.messageOwner.date, false, false);
                    cell.useSeparator = index + 1 < page.size();
                }));
            }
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
        int selected = 0;
        for (String name : names) {
            if (name.equalsIgnoreCase(ref.category)) selected = labels.size();
            labels.add(category(name));
        }
        labels.add(label(R.string.YGramStarNew));
        showDialog(org.telegram.ui.Components.AlertsCreator.createSingleChoiceDialog(getParentActivity(),
                labels.toArray(new String[0]), label(R.string.YGramStarMove), selected, (d, index) -> {
                    if (!valid()) return;
                    if (index == names.size()) newCategory(ref);
                    else change(ref, names.get(index));
                }));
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
        else {
            editor.putString(key, new StarRef(ref.dialog, ref.message, ref.added, category).value());
            filter = category;
            offset = 0;
        }
        editor.apply();
        reload();
    }
}
