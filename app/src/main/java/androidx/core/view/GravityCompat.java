package androidx.core.view;

import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class GravityCompat {
    public static final int END = 8388613;
    public static final int RELATIVE_HORIZONTAL_GRAVITY_MASK = 8388615;
    public static final int RELATIVE_LAYOUT_DIRECTION = 8388608;
    public static final int START = 8388611;

    private GravityCompat() {
    }

    public static void apply(int r3, int r4, int r5, @NonNull Rect r6, @NonNull Rect r7, int r8) {
        Gravity.apply(r3, r4, r5, r6, r7, r8);
    }

    public static void applyDisplay(int r3, @NonNull Rect r4, @NonNull Rect r5, int r6) {
        Gravity.applyDisplay(r3, r4, r5, r6);
    }

    public static int getAbsoluteGravity(int r3, int r4) {
        return Gravity.getAbsoluteGravity(r3, r4);
    }

    public static void apply(int r3, int r4, int r5, @NonNull Rect r6, int r7, int r8, @NonNull Rect r9, int r10) {
        Gravity.apply(r3, r4, r5, r6, r7, r8, r9, r10);
    }
}
