package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
class ViewUtils {
    static final Property<View, Rect> CLIP_BOUNDS = null;
    private static final ViewUtilsApi19 IMPL = null;
    private static final String TAG = "ViewUtils";
    static final Property<View, Float> TRANSITION_ALPHA = null;

    static {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        IMPL = new ViewUtilsApi29();
    L6:
        final Class<Float> r3 = Float.class;
        final String r4 = "translationAlpha";
        TRANSITION_ALPHA = new AnonymousClass1(r3, r4);
        final Class<Rect> r5 = Rect.class;
        final String r6 = "clipBounds";
        CLIP_BOUNDS = new AnonymousClass2(r5, r6);
        return;
    L5:
        IMPL = new ViewUtilsApi23();
        goto L6
    }

    private ViewUtils() {
    }

    static void clearNonTransitionAlpha(@NonNull View r3) {
        IMPL.clearNonTransitionAlpha(r3);
    }

    static float getTransitionAlpha(@NonNull View r3) {
        return IMPL.getTransitionAlpha(r3);
    }

    static void saveNonTransitionAlpha(@NonNull View r3) {
        IMPL.saveNonTransitionAlpha(r3);
    }

    static void setAnimationMatrix(@NonNull View r3, @Nullable Matrix r4) {
        IMPL.setAnimationMatrix(r3, r4);
    }

    static void setLeftTopRightBottom(@NonNull View r6, int r7, int r8, int r9, int r10) {
        IMPL.setLeftTopRightBottom(r6, r7, r8, r9, r10);
    }

    static void setTransitionAlpha(@NonNull View r3, float r4) {
        IMPL.setTransitionAlpha(r3, r4);
    }

    static void setTransitionVisibility(@NonNull View r3, int r4) {
        IMPL.setTransitionVisibility(r3, r4);
    }

    static void transformMatrixToGlobal(@NonNull View r3, @NonNull Matrix r4) {
        IMPL.transformMatrixToGlobal(r3, r4);
    }

    static void transformMatrixToLocal(@NonNull View r3, @NonNull Matrix r4) {
        IMPL.transformMatrixToLocal(r3, r4);
    }
}
