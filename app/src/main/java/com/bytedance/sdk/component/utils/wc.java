package com.bytedance.sdk.component.utils;

import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes2.dex */
public class wc {
    public static boolean nf(byte[] r4) {
        if (r4 != null) goto L5;
    L13:
        return false;
    L5:
        if (r4.length < 3) goto L13;
        if (r4[0] != 71) goto L13;
        if (r4[1] != 73) goto L13;
        if (r4[2] != 70) goto L13;
        return true;
    }

    public static boolean qam(byte[] r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        BitmapFactory.Options r3 = new BitmapFactory.Options();
        r3.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(r4, 0, r4.length, r3);
        if (r3.outWidth <= 0) goto L8;
        return true;
    L8:
        return false;
    }
}
