package com.bytedance.sdk.openadsdk.ev;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;

/* JADX INFO: loaded from: classes3.dex */
public class jdl {
    public static int dvi = 16;
    protected static long jdl = 15360;
    protected static int lej = 1;
    protected static String nf = null;
    public static int nih = 8;
    public static int no = 1;
    public static int oe = 32;
    protected static String qam = "images";
    public static int qgq = 2;
    protected static int sh = 30;
    public static int wc = 0;
    public static int xi = 4;

    static {
    }

    public static boolean nf(Context r3, String r4) {
        if (r3.checkSelfPermission(r4) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected static boolean qam(Context r3, String r4) {
        return false;
    }

    public static float nf(Context r3) {
        if (r3 != null) goto L6;
        return 0.0f;
    L6:
        return r3.getResources().getDisplayMetrics().density;
    }

    protected static Bitmap qam(String r3) {
        byte[] r4 = Base64.decode(r3, 2);
        return BitmapFactory.decodeByteArray(r4, 0, r4.length);
    }

    public static boolean qam(Context r5, int r6) {
        if (wc != 0) goto L30;
        if (Build.VERSION.SDK_INT < 33) goto L7;
        boolean r3 = qam(r5, "android.permission.READ_MEDIA_IMAGES");
        boolean r4 = true;
    L8:
        boolean r7 = qam(r5, "android.permission.CAMERA");
        boolean r8 = qam(r5, "android.permission.RECORD_AUDIO");
        PackageManager r9 = r5.getPackageManager();
        if (r3 == false) goto L12;
        if (r4 == false) goto L12;
        wc |= no;
    L12:
        if (r7 == false) goto L17;
        if (r9.hasSystemFeature("android.hardware.camera") == false) goto L17;
        wc |= qgq;
    L17:
        if (r9.hasSystemFeature("android.hardware.sensor.gyroscope") == false) goto L20;
        wc |= xi;
    L20:
        if (r9.hasSystemFeature("android.hardware.sensor.accelerometer") == false) goto L23;
        wc |= nih;
    L23:
        if (r9.hasSystemFeature("android.hardware.sensor.compass") == false) goto L25;
        wc |= dvi;
    L25:
        if (r8 == false) goto L30;
        if (r9.hasSystemFeature("android.hardware.microphone") == false) goto L30;
        wc |= oe;
        goto L30
    L7:
        r3 = qam(r5, "android.permission.READ_EXTERNAL_STORAGE");
        r4 = qam(r5, "android.permission.WRITE_EXTERNAL_STORAGE");
    L30:
        if ((wc & r6) == 0) goto L32;
        return true;
    L32:
        return false;
    }

    public static boolean qam(Context r4) {
        if (Build.VERSION.SDK_INT < 33) goto L11;
        if (r4.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) goto L7;
        boolean r5 = true;
    L8:
        boolean r3 = r5;
    L9:
        boolean r6 = true;
    L18:
        if (r6 == false) goto L21;
        if (r3 == false) goto L21;
        return true;
    L21:
        return false;
    L7:
        r5 = false;
        goto L8
    L11:
        if (r4.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) goto L13;
        r3 = true;
    L15:
        if (r4.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) goto L9;
        r6 = false;
        goto L18
    L13:
        r3 = false;
        goto L15
    }
}
