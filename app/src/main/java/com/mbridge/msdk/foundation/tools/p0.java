package com.mbridge.msdk.foundation.tools;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: loaded from: classes5.dex */
public class p0 {
    @TargetApi(17)
    public static Bitmap a(Bitmap r6) {
        if (r6 != null) goto L10;
    L8:
        return null;
    L10:
        if (r6.isRecycled() == true) goto L8;
        Bitmap r3 = Bitmap.createBitmap(r6.getWidth(), r6.getHeight(), Bitmap.Config.ARGB_4444);     // Catch: Throwable -> L9
        RenderScript r4 = RenderScript.create(com.mbridge.msdk.foundation.controller.c.n().d());     // Catch: Throwable -> L9
        ScriptIntrinsicBlur r5 = ScriptIntrinsicBlur.create(r4, Element.U8_4(r4));     // Catch: Throwable -> L9
        Allocation r7 = Allocation.createFromBitmap(r4, r6);     // Catch: Throwable -> L9
        Allocation r8 = Allocation.createFromBitmap(r4, r3);     // Catch: Throwable -> L9
        r5.setRadius(25.0f);     // Catch: Throwable -> L9
        r5.setInput(r7);     // Catch: Throwable -> L9
        r5.forEach(r8);     // Catch: Throwable -> L9
        r8.copyTo(r3);     // Catch: Throwable -> L9
        r4.destroy();     // Catch: Throwable -> L9
        return r3;
    }

    public static Bitmap b(Bitmap r5) {
        if (r5 != null) goto L4;
        return null;
    L4:
        if (r5.isRecycled() == true) goto L9;
        int r3 = r5.getWidth();
        Bitmap r4 = Bitmap.createBitmap(r3, r3, Bitmap.Config.ARGB_4444);
        Canvas r6 = new Canvas(r4);
        Paint r7 = new Paint();
        r7.setAntiAlias(true);
        float r8 = r3 / 2;
        r6.drawCircle(r8, r8, r8, r7);
        r7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        r6.drawBitmap(r5, 0.0f, 0.0f, r7);
        return r4;
    L9:
        return null;
    }

    public static Bitmap a(Bitmap r11, int r12, int r13) {
        if (r13 != 0) goto L4;
        return r11;
    L4:
        Bitmap r3 = null;
        if (r11 != null) goto L7;
    L13:
        return r3;
    L7:
        if (r11.isRecycled() == true) goto L13;
        int r4 = r11.getWidth();     // Catch: Throwable -> L14
        int r5 = r11.getHeight();     // Catch: Throwable -> L14
        r3 = Bitmap.createBitmap(r4, r5, Bitmap.Config.ARGB_4444);     // Catch: Throwable -> L14
        Canvas r6 = new Canvas(r3);     // Catch: Throwable -> L14
        Paint r8 = new Paint();     // Catch: Throwable -> L14
        Rect r9 = new Rect(0, 0, r4, r5);     // Catch: Throwable -> L14
        RectF r7 = new RectF(r9);     // Catch: Throwable -> L14
        float r10 = r13;
        r8.setAntiAlias(true);     // Catch: Throwable -> L14
        r8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));     // Catch: Throwable -> L14
        r6.drawARGB(0, 0, 0, 0);     // Catch: Throwable -> L14
        r8.setColor(-12434878);     // Catch: Throwable -> L14
        r6.drawRoundRect(r7, r10, r10, r8);     // Catch: Throwable -> L14
        if (r12 != 2) goto L12;
        r6.drawRect(0.0f, r5 - r13, r4, r5, r8);     // Catch: Throwable -> L14
    L12:
        r8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));     // Catch: Throwable -> L14
        r6.drawBitmap(r11, r9, r9, r8);     // Catch: Throwable -> L14
        goto L13
    }
}
