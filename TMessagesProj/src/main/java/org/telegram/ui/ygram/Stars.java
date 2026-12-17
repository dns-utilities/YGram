package org.telegram.ui.ygram;

import android.content.SharedPreferences;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.ygram.StarRef;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BulletinFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

public final class Stars {
    private Stars() {}

    private static String key(MessageObject message) {
        return StarRef.key(UserConfig.getInstance(message.currentAccount).getClientUserId(),
                message.getDialogId(), message.getId());
    }

    public static boolean contains(MessageObject message) {
        return UserConfig.getInstance(message.currentAccount).getStarPreferences().contains(key(message));
    }

    public static void toggle(ChatActivity chat, MessageObject message) {
        if (chat.getCurrentAccount() != UserConfig.selectedAccount || chat.getContext() == null ||
                chat.getUserConfig().getClientUserId() == 0 || message.currentAccount != chat.getCurrentAccount()) return;
        boolean remove = contains(message);
        SharedPreferences.Editor edit = chat.getUserConfig().getStarPreferences().edit();
        if (remove) edit.remove(key(message));
        else edit.putString(key(message), new StarRef(message.getDialogId(), message.getId(),
                System.currentTimeMillis(), "").value());
        edit.apply();
        BulletinFactory.of(chat).createSimpleBulletin(R.raw.star_premium_2,
                chat.getContext().getString(remove ? R.string.YGramRemoved : R.string.YGramStarred)).show();
    }

    static ArrayList<StarRef> list(UserConfig config, long owner) {
        ArrayList<StarRef> result = new ArrayList<>();
        for (Map.Entry<String, ?> entry : config.getStarPreferences().getAll().entrySet()) {
            StarRef ref = StarRef.parse(owner, entry.getKey(), entry.getValue());
            if (ref != null) result.add(ref);
        }
        Collections.sort(result, (a, b) -> Long.compare(b.added, a.added));
        return result;
    }
}
