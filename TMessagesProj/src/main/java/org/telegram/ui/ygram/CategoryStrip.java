package org.telegram.ui.ygram;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import static org.telegram.messenger.AndroidUtilities.dp;

final class CategoryStrip extends HorizontalScrollView {
    private final LinearLayout row;
    CategoryStrip(Context c) {
        super(c);
        setHorizontalScrollBarEnabled(false);
        setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
        row = new LinearLayout(c);
        row.setPadding(dp(10),0,dp(10),0);
        addView(row);
    }

    void add(String text, boolean active, Runnable action) {
        TextView tag = new TextView(getContext());
        tag.setText(text);
        tag.setTextSize(14);
        tag.setSingleLine();
        tag.setGravity(Gravity.CENTER);
        tag.setPadding(dp(14),0,dp(14),0);
        tag.setSelected(active);
        int color = Theme.getColor(active ? Theme.key_windowBackgroundWhiteBlueText : Theme.key_windowBackgroundWhiteGrayText);
        tag.setTextColor(color);
        GradientDrawable shape = new GradientDrawable();
        shape.setCornerRadius(dp(18));
        shape.setColor((color & 0xffffff) | (active ? 0x30000000 : 0x18000000));
        tag.setBackground(shape);
        tag.setOnClickListener(v -> action.run());
        row.addView(tag, LayoutHelper.createLinear(-2,34,4,7,4,7));
        if (active) tag.post(() -> scrollTo(Math.max(0, tag.getLeft() - dp(16)), 0));
    }
}
