package com.yalantis.ucrop.util;

/* JADX INFO: loaded from: classes6.dex */
public final class CubicEasing {
    public CubicEasing() {
    }

    public static float easeIn(float r3, float r4, float r5, float r6) {
        float r7 = r3 / r6;
        return (((r5 * r7) * r7) * r7) + r4;
    }

    public static float easeInOut(float r3, float r4, float r5, float r6) {
        float r7 = r3 / (r6 / 2.0f);
        float r8 = r5 / 2.0f;
        if (r7 >= 1.0f) goto L7;
        float r9 = ((r8 * r7) * r7) * r7;
    L6:
        return r9 + r4;
    L7:
        float r10 = r7 - 2.0f;
        r9 = r8 * (((r10 * r10) * r10) + 2.0f);
        goto L6
    }

    public static float easeOut(float r3, float r4, float r5, float r6) {
        float r7 = (r3 / r6) - 1.0f;
        return (r5 * (((r7 * r7) * r7) + 1.0f)) + r4;
    }
}
