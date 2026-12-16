package androidx.core.view;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.ReplaceWith;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class MarginLayoutParamsCompat {
    private MarginLayoutParamsCompat() {
    }

    @Deprecated
    public static int getLayoutDirection(@NonNull ViewGroup.MarginLayoutParams r3) {
        int r4 = r3.getLayoutDirection();
        if (r4 != 0) goto L5;
        return r4;
    L5:
        if (r4 == 1) goto L9;
        return 0;
    L9:
        return r4;
    }

    @ReplaceWith(expression = "lp.getMarginEnd()")
    @Deprecated
    public static int getMarginEnd(@NonNull ViewGroup.MarginLayoutParams r3) {
        return r3.getMarginEnd();
    }

    @ReplaceWith(expression = "lp.getMarginStart()")
    @Deprecated
    public static int getMarginStart(@NonNull ViewGroup.MarginLayoutParams r3) {
        return r3.getMarginStart();
    }

    @ReplaceWith(expression = "lp.isMarginRelative()")
    @Deprecated
    public static boolean isMarginRelative(@NonNull ViewGroup.MarginLayoutParams r3) {
        return r3.isMarginRelative();
    }

    @ReplaceWith(expression = "lp.resolveLayoutDirection(layoutDirection)")
    @Deprecated
    public static void resolveLayoutDirection(@NonNull ViewGroup.MarginLayoutParams r3, int r4) {
        r3.resolveLayoutDirection(r4);
    }

    @ReplaceWith(expression = "lp.setLayoutDirection(layoutDirection)")
    @Deprecated
    public static void setLayoutDirection(@NonNull ViewGroup.MarginLayoutParams r3, int r4) {
        r3.setLayoutDirection(r4);
    }

    @ReplaceWith(expression = "lp.setMarginEnd(marginEnd)")
    @Deprecated
    public static void setMarginEnd(@NonNull ViewGroup.MarginLayoutParams r3, int r4) {
        r3.setMarginEnd(r4);
    }

    @ReplaceWith(expression = "lp.setMarginStart(marginStart)")
    @Deprecated
    public static void setMarginStart(@NonNull ViewGroup.MarginLayoutParams r3, int r4) {
        r3.setMarginStart(r4);
    }
}
