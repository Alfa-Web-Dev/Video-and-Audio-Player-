package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Contrast {
    private static final double CONTRAST_RATIO_EPSILON = 0.04d;
    private static final double LUMINANCE_GAMUT_MAP_TOLERANCE = 0.4d;
    public static final double RATIO_30 = 3.0d;
    public static final double RATIO_45 = 4.5d;
    public static final double RATIO_70 = 7.0d;
    public static final double RATIO_MAX = 21.0d;
    public static final double RATIO_MIN = 1.0d;

    private Contrast() {
    }

    public static double darker(double r11, double r13) {
        if (r11 >= 0.0d) goto L5;
    L23:
        return -1.0d;
    L5:
        if (r11 > 100.0d) goto L23;
        double r12 = ColorUtils.yFromLstar(r11);
        double r9 = ((r12 + 5.0d) / r13) - 5.0d;
        if (r9 < 0.0d) goto L23;
        if (r9 > 100.0d) goto L23;
        double r14 = ratioOfYs(r12, r9);
        double r7 = Math.abs(r14 - r13);
        if (r14 < r13) goto L15;
    L17:
        double r15 = ColorUtils.lstarFromY(r9) - LUMINANCE_GAMUT_MAP_TOLERANCE;
        if (r15 < 0.0d) goto L23;
        if (r15 > 100.0d) goto L23;
        return r15;
    L15:
        if (r7 <= CONTRAST_RATIO_EPSILON) goto L17;
        return -1.0d;
    }

    public static double darkerUnsafe(double r3, double r4) {
        return Math.max(0.0d, darker(r3, r4));
    }

    public static double lighter(double r11, double r13) {
        if (r11 >= 0.0d) goto L5;
    L23:
        return -1.0d;
    L5:
        if (r11 > 100.0d) goto L23;
        double r12 = ColorUtils.yFromLstar(r11);
        double r9 = ((r12 + 5.0d) * r13) - 5.0d;
        if (r9 < 0.0d) goto L23;
        if (r9 > 100.0d) goto L23;
        double r14 = ratioOfYs(r9, r12);
        double r7 = Math.abs(r14 - r13);
        if (r14 < r13) goto L15;
    L17:
        double r15 = ColorUtils.lstarFromY(r9) + LUMINANCE_GAMUT_MAP_TOLERANCE;
        if (r15 < 0.0d) goto L23;
        if (r15 > 100.0d) goto L23;
        return r15;
    L15:
        if (r7 <= CONTRAST_RATIO_EPSILON) goto L17;
        return -1.0d;
    }

    public static double lighterUnsafe(double r3, double r4) {
        double r5 = lighter(r3, r4);
        if (r5 >= 0.0d) goto L6;
        return 100.0d;
    L6:
        return r5;
    }

    public static double ratioOfTones(double r3, double r4) {
        return ratioOfYs(ColorUtils.yFromLstar(r3), ColorUtils.yFromLstar(r4));
    }

    public static double ratioOfYs(double r3, double r5) {
        double r4 = Math.max(r3, r5);
        if (r4 == r5) goto L7;
        r3 = r5;
    L7:
        return (r4 + 5.0d) / (r3 + 5.0d);
    }
}
