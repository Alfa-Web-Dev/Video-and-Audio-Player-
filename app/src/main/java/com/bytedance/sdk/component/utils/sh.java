package com.bytedance.sdk.component.utils;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    public static byte[] qam(Bitmap r3) {
        ByteArrayOutputStream r4 = new ByteArrayOutputStream(r3.getByteCount());
        r3.compress(Bitmap.CompressFormat.PNG, 100, r4);
        return r4.toByteArray();
    }

    public static Bitmap qam(Bitmap r9, int r10, int r11) {
        if (r9 != null) goto L5;
        return null;
    L5:
        if (r10 <= 0) goto L17;
        if (r11 <= 0) goto L17;
        int r5 = r9.getWidth();     // Catch: Throwable -> L14
        int r6 = r9.getHeight();     // Catch: Throwable -> L14
        if (r10 >= r5) goto L17;
        if (r11 >= r6) goto L17;
        Matrix r7 = new Matrix();     // Catch: Throwable -> L14
        r7.postScale(r10 / r5, r11 / r6);     // Catch: Throwable -> L14
        return Bitmap.createBitmap(r9, 0, 0, r5, r6, r7, true);
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "eec5mAKsXNOJRsQ=", "XOs5pwavYN2FaN5JgRCw", TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173);
        th.getMessage();
        return null;
    L17:
        return r9;
    }
}
