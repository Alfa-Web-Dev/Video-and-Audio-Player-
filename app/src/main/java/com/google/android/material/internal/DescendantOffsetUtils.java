package com.google.android.material.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class DescendantOffsetUtils {
    private static final ThreadLocal<Matrix> matrix = null;
    private static final ThreadLocal<RectF> rectF = null;

    static {
        matrix = new ThreadLocal();
        rectF = new ThreadLocal();
    }

    public DescendantOffsetUtils() {
    }

    public static void getDescendantRect(@NonNull ViewGroup r3, @NonNull View r4, @NonNull Rect r5) {
        r5.set(0, 0, r4.getWidth(), r4.getHeight());
        offsetDescendantRect(r3, r4, r5);
    }

    private static void offsetDescendantMatrix(ViewParent r3, @NonNull View r4, @NonNull Matrix r5) {
        Object r6 = r4.getParent();
        if ((r6 instanceof View) == false) goto L6;
        if (r6 == r3) goto L6;
        View r7 = (View) r6;
        offsetDescendantMatrix(r3, r7, r5);
        r5.preTranslate(-r7.getScrollX(), -r7.getScrollY());
    L6:
        r5.preTranslate(r4.getLeft(), r4.getTop());
        if (r4.getMatrix().isIdentity() == true) goto L10;
        r5.preConcat(r4.getMatrix());
        return;
    }

    public static void offsetDescendantRect(@NonNull ViewGroup r3, @NonNull View r4, @NonNull Rect r5) {
        ThreadLocal<Matrix> r6 = matrix;
        Matrix r7 = r6.get();
        if (r7 != null) goto L5;
        r7 = new Matrix();
        r6.set(r7);
    L6:
        offsetDescendantMatrix(r3, r4, r7);
        ThreadLocal<RectF> r8 = rectF;
        RectF r9 = r8.get();
        if (r9 != null) goto L9;
        r9 = new RectF();
        r8.set(r9);
    L9:
        r9.set(r5);
        r7.mapRect(r9);
        r5.set((int) (r9.left + 0.5f), (int) (r9.top + 0.5f), (int) (r9.right + 0.5f), (int) (r9.bottom + 0.5f));
        return;
    L5:
        r7.reset();
        goto L6
    }
}
