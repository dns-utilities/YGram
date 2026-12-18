package org.telegram.ui.ygram;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.graphics.ColorUtils;
import org.telegram.ui.ActionBar.Theme;
import static org.telegram.messenger.AndroidUtilities.dp;

/** Solid chip under the text. The gaps between chips keep the native header. */
public final class TagStyle {
    private TagStyle() {}

    public static void draw(Canvas canvas, Paint paint, float start, float end, float center,
                            int idle, int active, float progress, Theme.ResourcesProvider provider) {
        if (end - start <= dp(4)) return;
        int base = Theme.getColor(Theme.key_windowBackgroundWhite, provider) | 0xff000000;
        int normal = ColorUtils.blendARGB(base, idle | 0xff000000, .12f);
        int selected = ColorUtils.blendARGB(base, active | 0xff000000, .24f);
        paint.setColor(ColorUtils.blendARGB(normal, selected, Math.max(0, Math.min(1, progress))));
        canvas.drawRoundRect(start + dp(2), center - dp(14), end - dp(2), center + dp(14), dp(14), dp(14), paint);
    }
}
