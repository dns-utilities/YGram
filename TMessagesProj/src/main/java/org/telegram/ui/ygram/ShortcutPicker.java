package org.telegram.ui.ygram;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.Gravity;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.NumberPicker;
import static org.telegram.messenger.AndroidUtilities.dp;

/** The same wheel, dividers and dimensions as SwipeGestureSettingsView. */
public final class ShortcutPicker extends FrameLayout implements Theme.Colorable {
    private final ImageView preview;
    private final NumberPicker picker;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Theme.ResourcesProvider provider;
    private int committed, normalIcon;
    private boolean touching, scrolling;
    private android.util.SparseArray<String> names = new android.util.SparseArray<>();
    private org.telegram.messenger.Utilities.Callback<Integer> callback;

    public ShortcutPicker(Context context, Theme.ResourcesProvider provider) {
        super(context);
        this.provider = provider;
        picker = new NumberPicker(context, 13) {
            @Override protected void onDraw(Canvas canvas) {
                super.onDraw(canvas);
                paint.setColor(Theme.getColor(Theme.key_radioBackgroundChecked, provider));
                paint.setStrokeWidth(dp(1));
                canvas.drawLine(dp(2), dp(31), getWidth()-dp(2), dp(31), paint);
                canvas.drawLine(dp(2), getHeight()-dp(31), getWidth()-dp(2), getHeight()-dp(31), paint);
            }
        };
        picker.setDrawDividers(false);
        picker.setMinValue(0);
        picker.setMaxValue(3);
        picker.setAllItemsCount(4);
        picker.setWrapSelectorWheel(true);
        picker.setOnValueChangedListener((wheel, from, to) -> {
            preview(to, true);
            schedule();
        });
        picker.setOnScrollListener((wheel, state) -> {
            scrolling = state != NumberPicker.OnScrollListener.SCROLL_STATE_IDLE;
            schedule();
        });
        addView(picker, LayoutHelper.createFrame(132, -1, Gravity.END, 21, 0, 21, 0));
        preview = new ImageView(context);
        preview.setScaleType(ImageView.ScaleType.CENTER);
        preview.setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
        preview.setOnClickListener(v -> {
            int next = (picker.getValue() + 1) % 4;
            picker.setValue(next);
            preview(next, true);
            schedule();
        });
        addView(preview, LayoutHelper.createFrame(48, 48, Gravity.START | Gravity.CENTER_VERTICAL, 22, 0, 22, 0));
        setWillNotDraw(false);
        updateColors();
    }

    public void bind(int selected, String[] labels, boolean news, org.telegram.messenger.Utilities.Callback<Integer> callback) {
        removeCallbacks(commit);
        this.callback = callback;
        normalIcon = news ? R.drawable.msg_channel : R.drawable.msg_contacts;
        committed = Math.max(0, Math.min(3, selected));
        for (int i = 0; i < labels.length; i++) names.put(i, labels[i]);
        picker.setFormatter(value -> names.get(value, ""));
        picker.setValue(committed);
        preview(committed, false);
    }

    private void preview(int index, boolean animate) {
        preview.setImageResource(index == 1 ? R.drawable.ygram_saved_filled :
                index == 2 ? R.drawable.ygram_star_filled : index == 3 ? R.drawable.ygram_activity_filled : normalIcon);
        picker.setContentDescription(getContext().getString(R.string.YGramLeft) + ", " + names.get(index, ""));
        if (animate && org.telegram.messenger.SharedConfig.animationsEnabled()) {
            preview.animate().cancel();
            preview.setScaleX(.78f);
            preview.setScaleY(.78f);
            preview.animate().scaleX(1).scaleY(1).setDuration(160).start();
        }
    }

    private final Runnable commit = this::settle;
    private void settle() {
        int value = picker.getValue();
        if (!isAttachedToWindow() || touching || scrolling || callback == null || value == committed) return;
        callback.run(value);
    }

    public void reset() {
        removeCallbacks(commit);
        picker.setValue(committed);
        preview(committed, false);
    }

    private void schedule() {
        removeCallbacks(commit);
        if (!touching && !scrolling) postDelayed(commit, 350);
    }

    @Override public boolean dispatchTouchEvent(MotionEvent event) {
        int action = event.getActionMasked();
        if (action == MotionEvent.ACTION_DOWN) {
            touching = true;
            removeCallbacks(commit);
        }
        boolean handled = super.dispatchTouchEvent(event);
        if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
            touching = false;
            if (action == MotionEvent.ACTION_CANCEL) reset(); else schedule();
        }
        return handled;
    }

    @Override protected void onDetachedFromWindow() {
        removeCallbacks(commit);
        touching = scrolling = false;
        super.onDetachedFromWindow();
    }

    @Override public void updateColors() {
        setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite, provider));
        picker.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, provider));
        preview.setColorFilter(Theme.getColor(Theme.key_radioBackgroundChecked, provider));
        invalidate();
    }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        super.onMeasure(widthSpec, MeasureSpec.makeMeasureSpec(dp(102), MeasureSpec.EXACTLY));
    }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float x = preview.getLeft() + preview.getWidth() / 2f, y = getHeight() / 2f;
        float end = getLayoutDirection() == LAYOUT_DIRECTION_RTL ? picker.getRight()+dp(10) : picker.getLeft()-dp(10);
        paint.setColor(Theme.getColor(Theme.key_windowBackgroundGray, provider));
        float left = Math.min(x - dp(24), end), right = Math.max(x + dp(24), end);
        canvas.drawRoundRect(left, y-dp(24), right, y+dp(24), dp(24), dp(24), paint);
        paint.setColor(Theme.multAlpha(Theme.getColor(Theme.key_radioBackgroundChecked, provider), .16f));
        canvas.drawCircle(x, y, dp(20), paint);
        paint.setColor(Theme.multAlpha(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, provider), .32f));
        for (int i = 1; i <= 2; i++) {
            float cx = x + (end - x) * i / 3f;
            if (Math.abs(cx - x) > dp(25)) canvas.drawCircle(cx, y, dp(6), paint);
        }
    }
}
