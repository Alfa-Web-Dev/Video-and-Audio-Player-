package com.bytedance.sdk.component.adexpress.sh;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    public static Drawable qam(Context r3, com.bytedance.sdk.component.adexpress.dynamic.sh.no r4) {
        if (r3 == null) goto L6;
        if (r4 != null) goto L5;
        return null;
    L5:
        return qam(r3, (int) no.qam(r3, r4.xp()), r4.rmk(), r4.hvj());
    L6:
        return null;
    }

    public static Drawable qam(Context r3, int r4, int r5, int r6) {
        GradientDrawable r7 = new GradientDrawable();
        r7.setShape(1);
        if (r3 == null) goto L5;
        r7.setStroke(r4, r5);
    L5:
        r7.setColor(r6);
        return r7;
    }
}
