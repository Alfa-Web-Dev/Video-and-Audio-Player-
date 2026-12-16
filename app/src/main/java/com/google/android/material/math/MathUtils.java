package com.google.android.material.math;

/* JADX INFO: loaded from: classes4.dex */
public final class MathUtils {
    public static final float DEFAULT_EPSILON = 1.0E-4f;

    private MathUtils() {
    }

    public static float dist(float r3, float r4, float r5, float r6) {
        return (float) Math.hypot(r5 - r3, r6 - r4);
    }

    public static float distanceToFurthestCorner(float r3, float r4, float r5, float r6, float r7, float r8) {
        return max(dist(r3, r4, r5, r6), dist(r3, r4, r7, r6), dist(r3, r4, r7, r8), dist(r3, r4, r5, r8));
    }

    public static float floorMod(float r3, int r4) {
        float r5 = r4;
        int r6 = (int) (r3 / r5);
        if ((Math.signum(r3) * r5) >= 0.0f) goto L8;
        if ((r6 * r4) == r3) goto L8;
        r6 = r6 - 1;
    L8:
        return r3 - (r6 * r4);
    }

    public static boolean geq(float r3, float r4, float r5) {
        if ((r3 + r5) < r4) goto L6;
        return true;
    L6:
        return false;
    }

    public static float lerp(float r3, float r4, float r5) {
        return ((1.0f - r5) * r3) + (r5 * r4);
    }

    private static float max(float r3, float r4, float r5, float r6) {
        if (r3 <= r4) goto L10;
        if (r3 <= r5) goto L10;
        if (r3 <= r6) goto L10;
        return r3;
    L10:
        if (r4 <= r5) goto L15;
        if (r4 <= r6) goto L15;
        return r4;
    L15:
        if (r5 <= r6) goto L17;
        return r5;
    L17:
        return r6;
    }

    public static int floorMod(int r3, int r4) {
        int r5 = r3 / r4;
        if ((r3 ^ r4) >= 0) goto L8;
        if ((r5 * r4) == r3) goto L8;
        r5 = r5 - 1;
    L8:
        return r3 - (r5 * r4);
    }
}
