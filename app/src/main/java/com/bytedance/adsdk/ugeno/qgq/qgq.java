package com.bytedance.adsdk.ugeno.qgq;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes2.dex */
public class qgq {
    private static TypedValue lej;
    private static final Object nf = null;
    public static Handler qam;

    static {
        nf = new Object();
        qam = new Handler(Looper.getMainLooper());
    }

    public static int nf(Context r3, float r4) {
        float r5 = r3.getResources().getDisplayMetrics().density;
        if (r5 > 0.0f) goto L6;
        r5 = 1.0f;
    L6:
        return (int) ((r4 / r5) + 0.5f);
    }

    public static float qam(Context r3, String r4) {
        float r5 = r3.getResources().getDisplayMetrics().density;
        float r6 = Float.parseFloat(r4);     // Catch: NumberFormatException -> L5
    L7:
        return (r6 * r5) + 0.5f;
    L5:
        r6 = 0.0f;
        goto L7
    }

    public static float qam(Context r3, float r4) {
        return (r4 * r3.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static Bitmap qam(Context r4, Bitmap r5, int r6) {
        com.bytedance.adsdk.ugeno.qam r3 = com.bytedance.adsdk.ugeno.wc.qam().sh();     // Catch: Throwable -> L15
        if (r3 == null) goto L8;
        return r3.qam(r4, r5, r6);
    L8:
        if (Build.VERSION.SDK_INT >= 26) goto L10;
        return null;
    L10:
        Bitmap r7 = Bitmap.createScaledBitmap(r5, Math.round(r5.getWidth() * 0.2f), Math.round(r5.getHeight() * 0.2f), false);     // Catch: Throwable -> L15
        Bitmap r8 = Bitmap.createBitmap(r7);     // Catch: Throwable -> L15
        RenderScript r9 = RenderScript.create(r4);     // Catch: Throwable -> L15
        if (r9 != null) goto L13;
        return null;
    L13:
        ScriptIntrinsicBlur r10 = ScriptIntrinsicBlur.create(r9, Element.U8_4(r9));     // Catch: Throwable -> L15
        Allocation r11 = Allocation.createFromBitmap(r9, r7);     // Catch: Throwable -> L15
        Allocation r12 = Allocation.createFromBitmap(r9, r8);     // Catch: Throwable -> L15
        r10.setRadius(r6);     // Catch: Throwable -> L15
        r10.setInput(r11);     // Catch: Throwable -> L15
        r10.forEach(r12);     // Catch: Throwable -> L15
        r12.copyTo(r8);     // Catch: Throwable -> L15
        return r8;
    L15:
        return null;
    }

    public static Drawable qam(Context r3, int r4) {
        return r3.getDrawable(r4);
    }

    public static boolean qam() {
        if (Looper.getMainLooper() != Looper.myLooper()) goto L6;
        return true;
    L6:
        return false;
    }

    public static void qam(Runnable r3) {
        if (qam() == false) goto L6;
        r3.run();
        return;
    L6:
        qam.post(r3);
    }
}
