package org.telegram.ui.ygram;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.*;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.Components.RecyclerListView;
import java.util.*;

public final class UnbanSelection {
    private final BaseFragment host;
    private final Activity activity;
    private final long chat, owner;
    private final Runnable refresh;
    private final LinkedHashMap<Long,String> names = new LinkedHashMap<>();
    private final LinkedHashSet<Long> selected = new LinkedHashSet<>();
    private AlertDialog progress;
    private boolean cancelled;
    private int offset;

    public UnbanSelection(BaseFragment host, long chat, Runnable refresh) {
        this.host = host;
        this.chat = chat;
        this.refresh = refresh;
        activity = host.getParentActivity();
        owner = host.getUserConfig().getClientUserId();
    }

    private boolean valid() {
        return !cancelled && host.getParentActivity() == activity && activity != null && !activity.isDestroyed()
                && !host.isPaused() && host.getCurrentAccount() == UserConfig.selectedAccount
                && owner != 0 && owner == host.getUserConfig().getClientUserId()
                && ChatObject.canBlockUsers(host.getMessagesController().getChat(chat));
    }

    private void progress() {
        progress = new AlertDialog.Builder(activity, host.getResourceProvider())
                .setTitle(activity.getString(R.string.YGramUnban))
                .setMessage(LocaleController.getString(R.string.Loading))
                .setNegativeButton(LocaleController.getString(R.string.Cancel), (d,w) -> cancelled = true).create();
        progress.setOnCancelListener(d -> cancelled = true);
        host.showDialog(progress);
    }

    public void load() {
        if (!valid()) return;
        if (offset == 0) progress();
        TLRPC.TL_channels_getParticipants req = new TLRPC.TL_channels_getParticipants();
        req.channel = host.getMessagesController().getInputChannel(chat);
        req.filter = new TLRPC.TL_channelParticipantsKicked();
        req.filter.q = "";
        req.offset = offset;
        req.limit = 200;
        host.getConnectionsManager().sendRequest(req, (response,error) -> AndroidUtilities.runOnUIThread(() -> {
            if (!valid()) return;
            if (!(response instanceof TLRPC.TL_channels_channelParticipants)) {
                progress.dismiss();
                Toast.makeText(activity,R.string.YGramUnbanStop,Toast.LENGTH_LONG).show();
                return;
            }
            TLRPC.TL_channels_channelParticipants page = (TLRPC.TL_channels_channelParticipants) response;
            MessagesController mc = host.getMessagesController();
            mc.putUsers(page.users, false);
            mc.putChats(page.chats, false);
            int old = names.size();
            for (TLRPC.ChannelParticipant participant : page.participants) {
                long id = DialogObject.getPeerDialogId(participant.peer);
                if (id > 0 && mc.getUser(id) != null) names.put(id, UserObject.getUserName(mc.getUser(id)));
                if (id < 0 && mc.getChat(-id) != null) names.put(id, mc.getChat(-id).title);
            }
            offset += page.participants.size();
            if (offset < page.count && names.size() > old) { load(); return; }
            progress.dismiss();
            if (names.isEmpty()) Toast.makeText(activity,R.string.YGramUnbanEmpty,Toast.LENGTH_SHORT).show();
            else choose();
        }));
    }

    private void choose() {
        ArrayList<Long> ids = new ArrayList<>(names.keySet());
        LinearLayout box = new LinearLayout(activity);
        box.setOrientation(LinearLayout.VERTICAL);
        CheckBoxCell all = new CheckBoxCell(activity, 4, 21, host.getResourceProvider());
        all.setText(activity.getString(R.string.YGramUnbanAll), "" + ids.size(), false, true);
        box.addView(all,-1,-2);
        RecyclerListView list = new RecyclerListView(activity);
        list.setLayoutManager(new LinearLayoutManager(activity));
        box.addView(list,-1,Math.min(AndroidUtilities.dp(360), AndroidUtilities.displaySize.y / 2));
        list.setAdapter(new RecyclerListView.SelectionAdapter() {
            @Override public boolean isEnabled(RecyclerView.ViewHolder holder) { return true; }
            @Override public int getItemCount() { return ids.size(); }
            @Override public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int type) {
                return new RecyclerListView.Holder(new CheckBoxCell(activity, 4, 21, host.getResourceProvider()));
            }
            @Override public void onBindViewHolder(RecyclerView.ViewHolder holder, int index) {
                long id = ids.get(index);
                ((CheckBoxCell) holder.itemView).setText(names.get(id), "", selected.contains(id), true);
            }
        });
        all.setOnClickListener(v -> {
            if (selected.size() == ids.size()) selected.clear(); else selected.addAll(ids);
            all.setChecked(selected.size() == ids.size(), true);
            list.getAdapter().notifyDataSetChanged();
        });
        list.setOnItemClickListener((v,i) -> {
            long id = ids.get(i);
            if (!selected.add(id)) selected.remove(id);
            ((CheckBoxCell)v).setChecked(selected.contains(id),true);
            all.setChecked(selected.size() == ids.size(), true);
        });
        host.showDialog(new AlertDialog.Builder(activity,host.getResourceProvider())
                .setTitle(LocaleController.getString(R.string.ChannelBlacklist)).setView(box)
                .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                .setPositiveButton(activity.getString(R.string.YGramUnban), (d,w) -> {
                    if (!valid() || selected.isEmpty()) return;
                    host.showDialog(new AlertDialog.Builder(activity,host.getResourceProvider())
                            .setTitle(activity.getString(R.string.YGramUnban))
                            .setMessage(activity.getString(R.string.YGramUnbanInfo,selected.size()))
                            .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                            .setPositiveButton(activity.getString(R.string.YGramUnban), (confirm,button) -> {
                                if (valid()) { progress(); apply(new ArrayList<>(selected),0); }
                            }).create());
                }).create());
    }

    private void apply(ArrayList<Long> ids, int index) {
        if (!valid()) return;
        progress.setMessage(index + " / " + ids.size());
        TLRPC.TL_channels_editBanned req = new TLRPC.TL_channels_editBanned();
        req.participant = host.getMessagesController().getInputPeer(ids.get(index));
        req.channel = host.getMessagesController().getInputChannel(chat);
        req.banned_rights = new TLRPC.TL_chatBannedRights();
        host.getConnectionsManager().sendRequest(req, (response,error) -> {
            boolean ok = response instanceof TLRPC.Updates;
            if (ok) host.getMessagesController().processUpdates((TLRPC.Updates)response,false);
            AndroidUtilities.runOnUIThread(() -> {
                int done = ok ? index + 1 : index;
                if (ok && done < ids.size() && valid()) { apply(ids,done); return; }
                if (host.getParentActivity() != activity || activity.isDestroyed()) return;
                progress.dismiss();
                refresh.run();
                Toast.makeText(activity,activity.getString(R.string.YGramUnbanResult,done,ids.size()),Toast.LENGTH_LONG).show();
            }, 350);
        });
    }
}
