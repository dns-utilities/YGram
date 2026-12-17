package org.telegram.ui.ygram;

import android.os.Bundle;
import android.view.MotionEvent;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.Components.MediaActivity;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.MainTabsActivity;
import org.telegram.utils.glass.source.GlassSourceRenderNode;

/** Same screen as Saved Messages > View as Chats, hosted in the main pager. */
public class SavedMessagesTab extends MediaActivity implements MainTabsActivity.TabFragmentDelegate {
    private static Bundle arguments() {
        Bundle args = new Bundle();
        args.putLong("dialog_id", UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId());
        args.putInt("type", TYPE_MEDIA);
        args.putInt("start_from", SharedMediaLayout.TAB_SAVED_DIALOGS);
        return args;
    }

    public SavedMessagesTab() { super(arguments(), null); }

    @Override public boolean onFragmentCreate() {
        long owner = getUserConfig().getClientUserId();
        if (owner == 0 || owner != getArguments().getLong("dialog_id")) return false;
        getMessagesController().getSavedMessagesController().preloadDialogs(false);
        return super.onFragmentCreate();
    }
    @Override public boolean drawEdgeNavigationBar() { return false; }
    @Override public GlassSourceRenderNode getGlassSource() { return getBaseSimpleGlass().getGlassSource(); }
    @Override public GlassSourceRenderNode getFrostedGlassSource() { return getBaseSimpleGlass().getFrostedGlassSource(); }

    @Override public boolean canParentTabsSlide(MotionEvent event, boolean forward) {
        return forward && sharedMediaLayout != null && !sharedMediaLayout.isActionModeShown()
                && sharedMediaLayout.isCurrentTabFirst() && sharedMediaLayout.isSwipeBackEnabled();
    }

    @Override public void onParentScrollToTop() {
        if (sharedMediaLayout == null) return;
        RecyclerListView list = sharedMediaLayout.getCurrentListView();
        if (list != null) list.smoothScrollToPosition(0);
    }

    @Override public void onFragmentDestroy() {
        if (sharedMediaLayout != null) sharedMediaLayout.onDestroy();
        if (sharedMediaPreloader != null) {
            sharedMediaPreloader.removeDelegate(this);
            sharedMediaPreloader.onDestroy(this);
        }
        super.onFragmentDestroy();
    }
}
