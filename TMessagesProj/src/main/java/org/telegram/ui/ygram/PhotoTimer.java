package org.telegram.ui.ygram;

import android.content.SharedPreferences;
import android.widget.Toast;
import org.telegram.messenger.*;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChatActivity;
import java.util.*;

public final class PhotoTimer {
    private static final Map<String, Runnable> jobs = new HashMap<>();

    private static String key(MessageObject item) {
        return "photo:" + UserConfig.getInstance(item.currentAccount).getClientUserId() + ":" + item.getDialogId() + ":" + item.getId();
    }

    public static boolean pending(MessageObject item) {
        return UserConfig.getInstance(item.currentAccount).getToolPreferences().contains(key(item));
    }

    public static void choose(ChatActivity chat, MessageObject item) {
        String key = key(item);
        SharedPreferences prefs = chat.getUserConfig().getToolPreferences();
        if (pending(item)) {
            prefs.edit().remove(key).apply();
            Runnable old = jobs.remove(key);
            if (old != null) AndroidUtilities.cancelRunOnUIThread(old);
            return;
        }
        android.app.Activity a = chat.getParentActivity();
        int[] seconds = {10,30,60,300};
        CharSequence[] labels = new CharSequence[seconds.length];
        for (int i=0; i<labels.length; i++) labels[i] = LocaleController.formatTTLString(seconds[i]);
        chat.showDialog(new AlertDialog.Builder(a,chat.getResourceProvider()).setTitle(a.getString(R.string.YGramDeleteTimer))
                .setItems(labels, (d,i) -> chat.showDialog(new AlertDialog.Builder(a,chat.getResourceProvider())
                        .setTitle(a.getString(R.string.YGramDeleteTimer)).setMessage(a.getString(R.string.YGramTimerInfo,seconds[i]))
                        .setNegativeButton(LocaleController.getString(R.string.Cancel),null)
                        .setPositiveButton(a.getString(R.string.YGramTimerStart),(dialog,w) -> {
                            if (!key.equals(key(item)) || item.deleted || chat.isPaused()) return;
                            long time = System.currentTimeMillis() + seconds[i]*1000L;
                            prefs.edit().putLong(key,time).apply();
                            schedule(item.currentAccount,key,time);
                            Toast.makeText(a,R.string.YGramTimerStarted,Toast.LENGTH_SHORT).show();
                        }).create())).create());
    }

    public static void pick(ChatActivity chat, Utilities.Callback<Integer> picked) {
        android.app.Activity a = chat.getParentActivity();
        if (a == null || a.isFinishing()) return;
        int[] seconds = {0, 10, 30, 60, 300};
        CharSequence[] labels = new CharSequence[seconds.length];
        labels[0] = LocaleController.getString(R.string.TimerPeriodPhotoKeep);
        for (int i = 1; i < labels.length; i++) labels[i] = LocaleController.formatTTLString(seconds[i]);
        new AlertDialog.Builder(a, chat.getResourceProvider()).setTitle(a.getString(R.string.YGramDeleteTimer))
                .setItems(labels, (d, i) -> {
                    if (i == 0) {
                        picked.run(0);
                        return;
                    }
                    new AlertDialog.Builder(a, chat.getResourceProvider())
                            .setTitle(a.getString(R.string.YGramDeleteTimer))
                            .setMessage(a.getString(R.string.YGramTimerBefore, seconds[i]))
                            .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                            .setPositiveButton(LocaleController.getString(R.string.OK), (dialog, w) -> picked.run(seconds[i])).show();
                }).show();
    }

    // Only a server acknowledgement gives us an ID that can be revoked.
    public static void sent(int account, TLRPC.Message message) {
        if (message.params == null || message.id <= 0 || message.dialog_id >= 0 || !message.out) return;
        String value = message.params.remove("yg_delete_after");
        if (value == null || !value.matches("10|30|60|300")) return;
        UserConfig config = UserConfig.getInstance(account);
        String key = "photo:" + config.getClientUserId() + ":" + message.dialog_id + ":" + message.id;
        long time = System.currentTimeMillis() + Integer.parseInt(value) * 1000L;
        config.getToolPreferences().edit().putLong(key, time).apply();
        schedule(account, key, time);
    }

    public static void restore(int account) {
        UserConfig config = UserConfig.getInstance(account);
        for (Map.Entry<String,?> entry : config.getToolPreferences().getAll().entrySet()) {
            if (entry.getKey().startsWith("photo:" + config.getClientUserId() + ":") && entry.getValue() instanceof Long)
                schedule(account,entry.getKey(),(long)entry.getValue());
        }
    }

    private static void schedule(int slot, String key, long time) {
        if (jobs.containsKey(key)) return;
        String[] parts = key.split(":");
        if (parts.length != 4) return;
        long user = Long.parseLong(parts[1]), dialog = Long.parseLong(parts[2]);
        int id = Integer.parseInt(parts[3]);
        Runnable job = () -> {
            MessagesStorage storage = MessagesStorage.getInstance(slot);
            storage.getStorageQueue().postRunnable(() -> {
                TLRPC.Chat cached = storage.getChat(-dialog);
                AndroidUtilities.runOnUIThread(() -> {
                    UserConfig config = UserConfig.getInstance(slot);
                    SharedPreferences prefs = config.getToolPreferences();
                    if (config.getClientUserId() != user || prefs.getLong(key,0) != time) {
                        if (!prefs.contains(key)) jobs.remove(key);
                        return;
                    }
                    jobs.remove(key);
                    prefs.edit().remove(key).apply();
                    MessagesController controller = MessagesController.getInstance(slot);
                    if (controller.getChat(-dialog) == null && cached != null) controller.putChat(cached,true);
                    if (controller.getChat(-dialog) == null) {
                        Toast.makeText(ApplicationLoader.applicationContext,R.string.YGramTimerFailed,Toast.LENGTH_LONG).show();
                        return;
                    }
                    controller.deleteMessages(new ArrayList<>(Collections.singletonList(id)),null,null,dialog,0,true,ChatActivity.MODE_DEFAULT);
                });
            });
        };
        jobs.put(key,job);
        AndroidUtilities.runOnUIThread(job,Math.max(0,time-System.currentTimeMillis()));
    }
}
