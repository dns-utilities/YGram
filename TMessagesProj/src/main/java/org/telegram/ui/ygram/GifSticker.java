package org.telegram.ui.ygram;

import android.app.Activity;
import android.content.SharedPreferences;
import android.widget.Toast;
import org.telegram.messenger.*;
import org.telegram.messenger.video.WebmEncoder;
import org.telegram.tgnet.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChatActivity;
import java.io.File;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/** Telegram allocates the pack ID. Remember it only in the account that created it. */
public final class GifSticker implements NotificationCenter.NotificationCenterDelegate {
    public interface Send { void send(TLRPC.Document doc, TLRPC.TL_messages_stickerSet set); }
    private final ChatActivity chat;
    private final Activity a;
    private final int account;
    private final long user;
    private final MessageObject gif;
    private final Send send;
    private final AtomicBoolean cancelled = new AtomicBoolean();
    private AlertDialog progress;
    private File out;
    private int request;
    private final Runnable timeout = () -> finish(true);

    private GifSticker(ChatActivity chat, MessageObject gif, Send send) {
        this.chat = chat;
        this.gif = gif;
        this.send = send;
        account = chat.getCurrentAccount();
        user = chat.getUserConfig().getClientUserId();
        a = chat.getParentActivity();
    }

    public static void start(ChatActivity chat, MessageObject gif, Send send) {
        GifSticker job = new GifSticker(chat,gif,send);
        if (!job.valid()) return;
        chat.showDialog(new AlertDialog.Builder(job.a,chat.getResourceProvider())
                .setTitle(job.a.getString(R.string.YGramGifSticker)).setMessage(job.a.getString(R.string.YGramGifConfirm))
                .setNegativeButton(LocaleController.getString(R.string.Cancel),null)
                .setPositiveButton(LocaleController.getString(R.string.Next),(d,w) -> job.encode()).create());
    }

    private boolean valid() {
        return !cancelled.get() && a != null && !a.isDestroyed() && chat.getParentActivity() == a && !chat.isPaused()
                && !gif.deleted && gif.getDialogId() == chat.getDialogId() && UserConfig.selectedAccount == account
                && user == chat.getUserConfig().getClientUserId() && MessageTools.canKeep(gif.messageOwner);
    }

    private void encode() {
        if (!valid()) return;
        File source = FileLoader.getInstance(account).getPathToMessage(gif.messageOwner);
        if (!source.isFile()) { Toast.makeText(a,R.string.YGramGifDownload,Toast.LENGTH_SHORT).show(); return; }
        out = new File(a.getCacheDir(),UUID.randomUUID()+".webm");
        progress = new AlertDialog.Builder(a, chat.getResourceProvider()).setTitle(a.getString(R.string.YGramGifSticker))
                .setMessage(LocaleController.getString(R.string.Loading))
                .setNegativeButton(LocaleController.getString(R.string.Cancel),(d,w) -> finish(false)).create();
        chat.showDialog(progress, d -> finish(false));
        AndroidUtilities.runOnUIThread(timeout,120000);
        new Thread(() -> {
            boolean ok = false;
            try { ok = WebmEncoder.encodeGifSticker(source,out,account,cancelled); }
            catch (RuntimeException | OutOfMemoryError ignored) {}
            boolean encoded = ok;
            AndroidUtilities.runOnUIThread(() -> {
                if (!valid() || !encoded) { finish(true); out.delete(); return; }
                NotificationCenter.getInstance(account).addObserver(this,NotificationCenter.fileUploaded);
                NotificationCenter.getInstance(account).addObserver(this,NotificationCenter.fileUploadFailed);
                FileLoader.getInstance(account).uploadFile(out.getAbsolutePath(),false,true,ConnectionsManager.FileTypeFile);
            });
        },"YGram GIF conversion").start();
    }

    @Override public void didReceivedNotification(int id,int slot,Object... args) {
        if (account != slot || !out.getAbsolutePath().equals(args[0])) return;
        if (id == NotificationCenter.fileUploadFailed || !valid()) { finish(true); return; }
        TLRPC.TL_messages_uploadMedia req = new TLRPC.TL_messages_uploadMedia();
        req.peer = new TLRPC.TL_inputPeerSelf();
        req.media = new TLRPC.TL_inputMediaUploadedDocument();
        req.media.file = (TLRPC.InputFile) args[1];
        req.media.mime_type = "video/webm";
        TLRPC.TL_documentAttributeSticker attr = new TLRPC.TL_documentAttributeSticker();
        attr.alt = "🙂";
        attr.stickerset = new TLRPC.TL_inputStickerSetEmpty();
        req.media.attributes.add(attr);
        request = chat.getConnectionsManager().sendRequest(req,(res,error) -> AndroidUtilities.runOnUIThread(() -> {
            if (valid() && res instanceof TLRPC.TL_messageMediaDocument) add(((TLRPC.TL_messageMediaDocument)res).document);
            else finish(true);
        }));
    }

    private void add(TLRPC.Document doc) {
        SharedPreferences prefs = chat.getUserConfig().getToolPreferences();
        long packId = prefs.getLong("gif_pack",0);
        TLRPC.TL_inputStickerSetItem item = MediaDataController.getInputStickerSetItem(doc,"🙂");
        TLObject req;
        if (packId == 0) {
            TLRPC.TL_stickers_createStickerSet create = new TLRPC.TL_stickers_createStickerSet();
            create.user_id = new TLRPC.TL_inputUserSelf();
            create.title = a.getString(R.string.YGramGifPack);
            create.short_name = "ygif_" + UUID.randomUUID().toString().replace("-","");
            create.stickers.add(item);
            req = create;
        } else {
            TLRPC.TL_stickers_addStickerToSet add = new TLRPC.TL_stickers_addStickerToSet();
            TLRPC.TL_inputStickerSetID pack = new TLRPC.TL_inputStickerSetID();
            pack.id = packId;
            pack.access_hash = prefs.getLong("gif_hash",0);
            add.stickerset = pack;
            add.sticker = item;
            req = add;
        }
        request = chat.getConnectionsManager().sendRequest(req,(res,error) -> AndroidUtilities.runOnUIThread(() -> {
            if (!valid() || !(res instanceof TLRPC.TL_messages_stickerSet)) {
                if (valid() && error != null && "STICKERSET_INVALID".equals(error.text))
                    prefs.edit().remove("gif_pack").remove("gif_hash").apply();
                finish(true);
                return;
            }
            TLRPC.TL_messages_stickerSet pack = (TLRPC.TL_messages_stickerSet)res;
            prefs.edit().putLong("gif_pack",pack.set.id).putLong("gif_hash",pack.set.access_hash).apply();
            MediaDataController.getInstance(account).putStickerSet(pack);
            if (packId == 0) MediaDataController.getInstance(account).toggleStickerSet(null,pack,2,null,false,false);
            request = 0;
            finish(false);
            chat.showDialog(new AlertDialog.Builder(a,chat.getResourceProvider()).setTitle(pack.set.title)
                    .setMessage(a.getString(R.string.YGramGifSend))
                    .setNegativeButton(LocaleController.getString(R.string.Cancel),null)
                    .setPositiveButton(LocaleController.getString(R.string.Send),(d,w) -> {
                        if (account == UserConfig.selectedAccount && user == chat.getUserConfig().getClientUserId()
                                && gif.getDialogId() == chat.getDialogId() && !chat.isPaused()) send.send(doc,pack);
                    }).create());
        }));
    }

    private void finish(boolean error) {
        if (cancelled.getAndSet(true)) return;
        AndroidUtilities.cancelRunOnUIThread(timeout);
        NotificationCenter.getInstance(account).removeObserver(this,NotificationCenter.fileUploaded);
        NotificationCenter.getInstance(account).removeObserver(this,NotificationCenter.fileUploadFailed);
        if (request != 0) chat.getConnectionsManager().cancelRequest(request,true);
        if (out != null) {
            FileLoader.getInstance(account).cancelFileUpload(out.getAbsolutePath(),false);
            out.delete();
        }
        if (progress != null && progress.isShowing()) progress.dismiss();
        if (error && !a.isDestroyed()) Toast.makeText(a,R.string.YGramGifError,Toast.LENGTH_LONG).show();
    }
}
