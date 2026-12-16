package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class vpf {
    private static String nf = "";
    private static boolean qam = false;

    static {
    }

    public static void lej(String r3, String r4) {
        if (qam == false) goto L9;
        if (r4 != null) goto L7;
        return;
    L7:
        Log.e(nf(r3), r4);
        return;
    }

    public static void nf() {
        qam = false;
    }

    public static void qam() {
        qam = true;
    }

    public static void nf(String r3, String r4) {
        if (qam == false) goto L9;
        if (r4 != null) goto L7;
        return;
    L7:
        Log.i(nf(r3), r4);
        return;
    }

    public static void qam(String r3, String r4) {
        if (qam == false) goto L9;
        if (r4 != null) goto L7;
        return;
    L7:
        Log.d(nf(r3), r4);
        return;
    }

    public static void lej(String r3, Object... r4) {
        if (qam == false) goto L9;
        if (r4 != null) goto L7;
        return;
    L7:
        Log.e(nf(r3), qam(r4));
        return;
    }

    public static void nf(String r3, Object... r4) {
        if (qam == false) goto L9;
        if (r4 != null) goto L7;
        return;
    L7:
        Log.i(nf(r3), qam(r4));
        return;
    }

    public static void qam(String r3, Object... r4) {
        if (qam == false) goto L9;
        if (r4 != null) goto L7;
        return;
    L7:
        Log.d(nf(r3), qam(r4));
        return;
    }

    private static String nf(String r3) {
        if (TextUtils.isEmpty(nf) == false) goto L6;
        return r3;
    L6:
        return qam(new Object[]{"[" + nf + "]-[" + r3 + "]"});
    }

    public static void qam(String r3, String r4, Throwable r5) {
        if (qam == false) goto L10;
        if (r4 != null) goto L8;
        if (r5 != null) goto L8;
        return;
    L8:
        Log.e(nf(r3), r4, r5);
        return;
    }

    public static void qam(String r3) {
        nf = r3;
    }

    private static String qam(Object... r4) {
        if (r4 != null) goto L4;
        return "";
    L4:
        if (r4.length == 0) goto L20;
        StringBuilder r3 = new StringBuilder();
        int r5 = r4.length;
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L14;
        Object r7 = r4[r6];
        if (r7 == null) goto L11;
        r3.append(r7.toString());
    L12:
        r3.append(" ");
        r6 = r6 + 1;
        goto L7
    L11:
        r3.append(" null ");
        goto L12
    L14:
        return r3.toString();
    L20:
        return "";
    }
}
