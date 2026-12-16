package androidx.core.util;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class TypedValueCompat {
    private static final float INCHES_PER_MM = 0.03937008f;
    private static final float INCHES_PER_PT = 0.013888889f;

    @RequiresApi(34)
    private static class Api34Impl {
        private Api34Impl() {
        }

        public static float deriveDimension(int r3, float r4, DisplayMetrics r5) {
            return TypedValue.deriveDimension(r3, r4, r5);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ComplexDimensionUnit {
    }

    private TypedValueCompat() {
    }

    public static float deriveDimension(int r3, float r4, @NonNull DisplayMetrics r5) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        if (r3 != 0) goto L8;
        return r4;
    L8:
        if (r3 != 1) goto L10;
        float r6 = r5.density;
        if (r6 != 0.0f) goto L43;
        return 0.0f;
    L43:
        return r4 / r6;
    L10:
        if (r3 != 2) goto L12;
        float r7 = r5.scaledDensity;
        if (r7 != 0.0f) goto L38;
        return 0.0f;
    L38:
        return r4 / r7;
    L12:
        if (r3 != 3) goto L14;
        float r8 = r5.xdpi;
        if (r8 != 0.0f) goto L33;
        return 0.0f;
    L33:
        float r9 = r4 / r8;
        float r10 = INCHES_PER_PT;
    L22:
        return r9 / r10;
    L14:
        if (r3 != 4) goto L16;
        float r11 = r5.xdpi;
        if (r11 != 0.0f) goto L29;
        return 0.0f;
    L29:
        return r4 / r11;
    L16:
        if (r3 != 5) goto L24;
        float r12 = r5.xdpi;
        if (r12 != 0.0f) goto L20;
        return 0.0f;
    L20:
        r9 = r4 / r12;
        r10 = INCHES_PER_MM;
        goto L22
    L24:
        throw new IllegalArgumentException("Invalid unitToConvertTo " + r3);
    L5:
        return Api34Impl.deriveDimension(r3, r4, r5);
    }

    public static float dpToPx(float r3, @NonNull DisplayMetrics r4) {
        return TypedValue.applyDimension(1, r3, r4);
    }

    @SuppressLint({"WrongConstant"})
    public static int getUnitFromComplexDimension(int r3) {
        return r3 & 15;
    }

    public static float pxToDp(float r3, @NonNull DisplayMetrics r4) {
        return deriveDimension(1, r3, r4);
    }

    public static float pxToSp(float r3, @NonNull DisplayMetrics r4) {
        return deriveDimension(2, r3, r4);
    }

    public static float spToPx(float r3, @NonNull DisplayMetrics r4) {
        return TypedValue.applyDimension(2, r3, r4);
    }
}
