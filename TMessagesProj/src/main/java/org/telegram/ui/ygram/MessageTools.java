package org.telegram.ui.ygram;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.core.content.FileProvider;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BulletinFactory;

import java.io.File;

public final class MessageTools {
    private MessageTools() {}

    public static boolean canKeep(TLRPC.Message m) {
        if (m == null || m.id <= 0 || m.noforwards || m.ttl_period > 0 || m instanceof TLRPC.TL_message_secret
                || m instanceof TLRPC.TL_messageEmpty || MessageObject.isEphemeral(m) || MessageObject.isSecretMedia(m)) return false;
        if (m.media != null && !m.media.extended_media.isEmpty()) return false;
        TLRPC.MessageMedia media = MessageObject.getMedia(m);
        return media == null || media.ttl_seconds == 0 && !(media instanceof TLRPC.TL_messageMediaPaidMedia);
    }

    public static void select(ChatActivity chat, String text) {
        if (TextUtils.isEmpty(text) || chat.getContext() == null) return;
        Context context = chat.getContext();
        ScrollView scroll = new ScrollView(context);
        TextView body = new TextView(context);
        int pad = AndroidUtilities.dp(22);
        body.setPadding(pad, 0, pad, pad);
        body.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, chat.getResourceProvider()));
        body.setTextSize(17);
        body.setTextIsSelectable(true);
        body.setText(text);
        scroll.addView(body);
        chat.showDialog(new AlertDialog.Builder(context, chat.getResourceProvider())
                .setTitle(context.getString(R.string.YGramSelectText)).setView(scroll)
                .setPositiveButton(context.getString(R.string.Close), null).create());
    }

    public static void copyPhoto(ChatActivity chat, MessageObject item) {
        if (item.type != MessageObject.TYPE_PHOTO || !canKeep(item.messageOwner)) return;
        int account = item.currentAccount;
        long owner = UserConfig.getInstance(account).getClientUserId();
        Context app = ApplicationLoader.applicationContext;
        Utilities.globalQueue.postRunnable(() -> {
            Uri uri = null;
            try {
                File photo = FileLoader.getInstance(account).getPathToMessage(item.messageOwner);
                if (photo.isFile() && photo.length() > 0) {
                    uri = FileProvider.getUriForFile(app, ApplicationLoader.getApplicationId() + ".provider", photo);
                }
            } catch (RuntimeException unavailable) {
                // Only expose a provider-backed image. Never log a local path or fall back to file://.
            }
            Uri result = uri;
            AndroidUtilities.runOnUIThread(() -> {
                if (chat.getParentActivity() == null || chat.isPaused() || chat.isPeerNoForwards()
                        || UserConfig.selectedAccount != account || UserConfig.getInstance(account).getClientUserId() != owner
                        || chat.getDialogId() != item.getDialogId() || !canKeep(item.messageOwner)) return;
                if (result != null) {
                    try {
                        ClipboardManager clipboard = (ClipboardManager) app.getSystemService(Context.CLIPBOARD_SERVICE);
                        clipboard.setPrimaryClip(ClipData.newUri(app.getContentResolver(), "Photo", result));
                        BulletinFactory.of(chat).createCopyBulletin(app.getString(R.string.YGramCopyReady)).show();
                        return;
                    } catch (RuntimeException error) {
                        BulletinFactory.of(chat).createErrorBulletin(app.getString(R.string.ErrorOccurred)).show();
                        return;
                    }
                }
                BulletinFactory.of(chat).createErrorBulletin(app.getString(R.string.YGramCopyFailed)).show();
            });
        });
    }
}
