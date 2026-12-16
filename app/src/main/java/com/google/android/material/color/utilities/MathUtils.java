package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class MathUtils {
    private MathUtils() {
    }

    public static double clampDouble(double r3, double r4, double r5) {
        if (r5 >= r3) goto L6;
        return r3;
    L6:
        if (r5 <= r4) goto L8;
        return r4;
    L8:
        return r5;
    }

    public static int clampInt(int r3, int r4, int r5) {
        if (r5 >= r3) goto L4;
        return r3;
    L4:
        if (r5 <= r4) goto L6;
        return r4;
    L6:
        return r5;
    }

    public static double differenceDegrees(double r3, double r4) {
        return 180.0d - Math.abs(Math.abs(r3 - r4) - 180.0d);
    }

    public static double lerp(double r3, double r4, double r6) {
        return ((1.0d - r6) * r3) + (r6 * r4);
    }

    public static double[] matrixMultiply(double[] r16, double[][] r17) {
        double r3 = r16[0];
        double[] r4 = r17[0];
        double r5 = r4[0] * r3;
        double r7 = r16[1];
        double r6 = r5 + (r4[1] * r7);
        double r10 = r16[2];
        double r8 = r6 + (r4[2] * r10);
        double[] r9 = r17[1];
        double r12 = ((r9[0] * r3) + (r9[1] * r7)) + (r9[2] * r10);
        double[] r11 = r17[2];
        return new double[]{r8, r12, ((r3 * r11[0]) + (r7 * r11[1])) + (r10 * r11[2])};
    }

    public static double rotationDirection(double r3, double r4) {
        if (sanitizeDegreesDouble(r4 - r3) > 180.0d) goto L6;
        return 1.0d;
    L6:
        return -1.0d;
    }

    public static double sanitizeDegreesDouble(double r4) {
        double r5 = r4 % 360.0d;
        if (r5 < 0.0d) goto L5;
        return r5;
    L5:
        return r5 + 360.0d;
    }

    public static int sanitizeDegreesInt(int r3) {
        int r4 = r3 % 360;
        if (r4 < 0) goto L5;
        return r4;
    L5:
        return r4 + 360;
    }

    public static int signum(double r3) {
        if (r3 >= 0.0d) goto L7;
        return -1;
    L7:
        if (r3 != 0.0d) goto L10;
        return 0;
    L10:
        return 1;
    }
}
