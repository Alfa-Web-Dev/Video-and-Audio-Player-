package com.yalantis.ucrop.util;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes6.dex */
public class RectUtils {
    public RectUtils() {
    }

    public static float[] getCenterFromRect(RectF r3) {
        return new float[]{r3.centerX(), r3.centerY()};
    }

    public static float[] getCornersFromRect(RectF r5) {
        float r3 = r5.left;
        float r4 = r5.top;
        float r6 = r5.right;
        float r7 = r5.bottom;
        return new float[]{r3, r4, r6, r4, r6, r7, r3, r7};
    }

    public static float[] getRectSidesFromCorners(float[] r11) {
        return new float[]{(float) Math.sqrt(Math.pow(r11[0] - r11[2], 2.0d) + Math.pow(r11[1] - r11[3], 2.0d)), (float) Math.sqrt(Math.pow(r11[2] - r11[4], 2.0d) + Math.pow(r11[3] - r11[5], 2.0d))};
    }

    public static RectF trapToRect(float[] r6) {
        RectF r3 = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        int r4 = 1;
    L4:
        if (r4 >= r6.length) goto L20;
        float r5 = Math.round(r6[r4 - 1] * 10.0f) / 10.0f;
        float r7 = Math.round(r6[r4] * 10.0f) / 10.0f;
        float r8 = r3.left;
        if (r5 >= r8) goto L8;
        r8 = r5;
    L8:
        r3.left = r8;
        float r9 = r3.top;
        if (r7 >= r9) goto L11;
        r9 = r7;
    L11:
        r3.top = r9;
        float r10 = r3.right;
        if (r5 > r10) goto L15;
        r5 = r10;
    L15:
        r3.right = r5;
        float r11 = r3.bottom;
        if (r7 > r11) goto L19;
        r7 = r11;
    L19:
        r3.bottom = r7;
        r4 = r4 + 2;
        goto L4
    L20:
        r3.sort();
        return r3;
    }
}
