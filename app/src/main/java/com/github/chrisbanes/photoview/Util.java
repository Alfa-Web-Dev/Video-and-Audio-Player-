package com.github.chrisbanes.photoview;

import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;

/* JADX INFO: loaded from: classes3.dex */
class Util {

    /* JADX INFO: renamed from: com.github.chrisbanes.photoview.Util$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32151a = null;

        static {
            int[] r3 = new int[ImageView.ScaleType.values().length];
            f32151a = r3;
            r3[ImageView.ScaleType.MATRIX.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
            return;
        }
    }

    static void a(float r3, float r4, float r5) {
        if (r3 >= r4) goto L10;
        if (r4 >= r5) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
    L10:
        throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
    }

    static int b(int r3) {
        return (r3 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
    }

    static boolean c(ImageView r3) {
        if (r3.getDrawable() == null) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean d(ImageView.ScaleType r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (AnonymousClass1.f32151a[r3.ordinal()] == 1) goto L9;
        return true;
    L9:
        throw new IllegalStateException("Matrix scale type is not supported");
    }
}
