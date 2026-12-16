package androidx.core.view;

import android.view.ScaleGestureDetector;
import androidx.annotation.NonNull;
import androidx.annotation.ReplaceWith;

/* JADX INFO: loaded from: classes.dex */
public final class ScaleGestureDetectorCompat {
    private ScaleGestureDetectorCompat() {
    }

    @Deprecated
    public static boolean isQuickScaleEnabled(Object r3) {
        return isQuickScaleEnabled((ScaleGestureDetector) r3);
    }

    @Deprecated
    public static void setQuickScaleEnabled(Object r3, boolean r4) {
        setQuickScaleEnabled((ScaleGestureDetector) r3, r4);
    }

    @ReplaceWith(expression = "scaleGestureDetector.isQuickScaleEnabled()")
    @Deprecated
    public static boolean isQuickScaleEnabled(@NonNull ScaleGestureDetector r3) {
        return r3.isQuickScaleEnabled();
    }

    @ReplaceWith(expression = "scaleGestureDetector.setQuickScaleEnabled(enabled)")
    @Deprecated
    public static void setQuickScaleEnabled(@NonNull ScaleGestureDetector r3, boolean r4) {
        r3.setQuickScaleEnabled(r4);
    }
}
