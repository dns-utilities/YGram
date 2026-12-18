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

    private org.telegram.ui.Cells.LoadingCell loading;
    protected org.telegram.ui.Components.UItem loadingItem() {
        if (loading == null) loading = new org.telegram.ui.Cells.LoadingCell(listView != null ? listView.getContext() : getParentActivity(),
                AndroidUtilities.dp(32), AndroidUtilities.dp(92));
        return org.telegram.ui.Components.UItem.asCustom(loading);
    }

    @Override public void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        if (simpleActionBar != null) simpleActionBar.updateColors();
        if (tabs != null) tabs.updateColors();
    }

    @Override public boolean canParentTabsSlide(android.view.MotionEvent event, boolean forward) {
        return forward && selectedPage() == 0 && !simpleActionBar.isSearchFieldVisible()
                && tabs != null && !tabs.isAnimatingIndicator();
    }

    @Override public View createView(Context context) {
        loading = null;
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
        listView.addOnItemTouchListener(new PageSwipe());
        return root;
    }

    /** Leave vertical scrolling, the search field and the outer edge of the first page to Telegram. */
    private final class PageSwipe extends androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener {
        private float startX, startY, progress;
        private int destination = -1;
        private boolean candidate;

        @Override public boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView view, android.view.MotionEvent event) {
            if (event.getActionMasked() == android.view.MotionEvent.ACTION_DOWN) {
                startX = event.getX();
                startY = event.getY();
                progress = 0;
                destination = -1;
                candidate = !simpleActionBar.isSearchFieldVisible() && !tabs.isAnimatingIndicator()
                        && view.getTranslationX() == 0;
            } else if (event.getPointerCount() != 1) candidate = false;
            else if (candidate && event.getActionMasked() == android.view.MotionEvent.ACTION_MOVE) {
                float dx = event.getX() - startX, dy = event.getY() - startY;
                int slop = android.view.ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
                if (Math.abs(dy) > slop && Math.abs(dy) >= Math.abs(dx)) candidate = false;
                if (candidate && Math.abs(dx) > slop && Math.abs(dx) > 1.6f * Math.abs(dy)) {
                    candidate = false;
                    int next = selectedPage() + (dx < 0 ? 1 : -1);
                    if (next < 0 || next >= tabs.getTabsCount()) return false;
                    destination = next;
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            }
            return false;
        }

        @Override public void onTouchEvent(androidx.recyclerview.widget.RecyclerView view, android.view.MotionEvent event) {
            if (destination < 0) return;
            int direction = destination > selectedPage() ? -1 : 1;
            if (event.getActionMasked() == android.view.MotionEvent.ACTION_MOVE && event.getPointerCount() == 1) {
                progress = Math.min(.99f, Math.max(0, direction * (event.getX() - startX) / Math.max(1f, view.getWidth())));
                tabs.selectTabWithId(destination, progress);
                view.setTranslationX(direction * AndroidUtilities.dp(48) * progress);
                return;
            }
            boolean commit = event.getActionMasked() == android.view.MotionEvent.ACTION_UP && progress >= .22f;
            int next = destination;
            destination = -1;
            tabs.selectTabWithId(next, 0f);
            if (commit) {
                tabs.scrollTo(next, next, tabs.getTabsContainer().getChildAt(next));
                view.setTranslationX(-direction * AndroidUtilities.dp(24));
            }
            view.animate().translationX(0).setDuration(org.telegram.messenger.SharedConfig.animationsEnabled() ? 200 : 0)
                    .setInterpolator(org.telegram.ui.Components.CubicBezierInterpolator.EASE_OUT_QUINT).start();
        }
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
