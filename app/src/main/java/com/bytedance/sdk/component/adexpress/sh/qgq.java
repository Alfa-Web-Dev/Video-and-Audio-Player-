package com.bytedance.sdk.component.adexpress.sh;

import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes2.dex */
public class qgq {
    public static GradientDrawable qam(int r16, Integer r17, int[] r18, int[] r19, Integer r20, Integer r21) {
        GradientDrawable r3 = new GradientDrawable();
        r3.setShape(r16);
        if (r17 == null) goto L6;
        r3.setColor(r17.intValue());
    L6:
        if (r18 == null) goto L8;
        int r4 = r18.length;
    L10:
        if (r4 != 1) goto L13;
        r3.setCornerRadius(r18[0]);
    L15:
        if (r19 != null) goto L17;
    L19:
        if (r20 == null) goto L22;
        if (r21 == null) goto L22;
        r3.setStroke(r20.intValue(), r21.intValue());
    L22:
        return r3;
    L17:
        if (r19.length != 2) goto L19;
        r3.setSize(r19[0], r19[1]);
        goto L19
    L13:
        if (r4 != 4) goto L15;
        int r5 = r18[0];
        int r9 = r18[1];
        int r11 = r18[2];
        int r6 = r18[3];
        r3.setCornerRadii(new float[]{r5, r5, r9, r9, r11, r11, r6, r6});
        goto L15
    L8:
        r4 = 0;
        goto L10
    }
}
