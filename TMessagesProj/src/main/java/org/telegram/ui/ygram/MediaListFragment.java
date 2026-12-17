package org.telegram.ui.ygram;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.blur3.drawable.color.impl.BlurredBackgroundProviderImpl;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.MainTabsActivity;
import org.telegram.utils.glass.BaseFragmentSimpleGlass;
import org.telegram.utils.glass.source.GlassSourceRenderNode;

/** Share Telegram's View as Chats tab strip and page geometry without reading the Saved account's content. */
public abstract class MediaListFragment extends UniversalFragment implements MainTabsActivity.TabFragmentDelegate {
    private ScrollSlidingTextTabStrip tabs;
    protected abstract boolean embedded();
    protected abstract String[] tabLabels();
    protected abstract void selectPage(int id);
    protected int selectedPage() { return 0; }
    protected String label(int id) { return ApplicationLoader.applicationContext.getString(id); }
    @Override protected boolean useSimpleActionBar() { return true; }
    @Override public boolean isSupportEdgeToEdge() { return true; }
    @Override public boolean drawEdgeNavigationBar() { return !embedded(); }
    @Override protected RecyclerListView getListViewForSimpleGlass() { return listView; }
    @Override public GlassSourceRenderNode getGlassSource() { return getBaseSimpleGlass().getGlassSource(); }
    @Override public GlassSourceRenderNode getFrostedGlassSource() { return getBaseSimpleGlass().getFrostedGlassSource(); }
    @Override public void onParentScrollToTop() { if (listView != null) listView.smoothScrollToPosition(0); }

    @Override public View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout root = (FrameLayout) super.createView(context);
        if (embedded()) simpleActionBar.setBackButtonDrawable(null);
        listView.setSections(false);
        listView.setSectionsDrawBackground(true);
        tabs = new ScrollSlidingTextTabStrip(context, getResourceProvider());
        tabs.setInitialTabId(selectedPage());
        SharedMediaLayout.styleMediaTabs(tabs);
        tabs.setDelegate(new ScrollSlidingTextTabStrip.ScrollSlidingTabStripDelegate() {
            @Override public void onPageSelected(int id, boolean forward) {
                selectPage(id);
                listView.scrollToPosition(0);
            }
            @Override public void onPageScrolled(float progress) {}
        });
        SharedMediaLayout.attachMediaTabs(root, tabs, getBaseSimpleGlass().factory,
                BlurredBackgroundProviderImpl.simpleActionBar(getResourceProvider()));
        String[] names = tabLabels();
        for (int i = 0; i < names.length; i++) tabs.addTextTab(i, names[i]);
        tabs.finishAddingTabs();
        tabs.setOpen(true);
        return root;
    }

    @Override protected void onViewCreated(View view) {
        super.onViewCreated(view);
        if (embedded()) ViewCompat.setOnApplyWindowInsetsListener(view, this::onInsetsInternal);
        applyListInsets();
        ViewCompat.requestApplyInsets(view);
    }

    @Override public void onInsets(int left, int top, int right, int bottom) { applyListInsets(); }

    private void applyListInsets() {
        if (tabs == null || listView == null) return;
        int top = simpleActionBar.getOccupyStatusBar() ? Math.max(mSystemInsets.top, AndroidUtilities.statusBarHeight) : mSystemInsets.top;
        int y = SharedMediaLayout.getPagesTabsTop(top + ActionBar.getCurrentActionBarHeight());
        tabs.setTranslationY(y);
        BaseFragmentSimpleGlass.setListViewParams(listView, top, mSystemInsets.bottom, y - top + AndroidUtilities.dp(54),
                embedded() ? AndroidUtilities.dp(DialogsActivity.MAIN_TABS_HEIGHT_WITH_MARGINS) : 0);
    }
}
