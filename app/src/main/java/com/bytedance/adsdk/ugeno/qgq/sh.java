package com.bytedance.adsdk.ugeno.qgq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes2.dex */
public final class sh {

    @SuppressLint({"StaticFieldLeak"})
    private static Context lej;
    private static Resources nf;
    private static String qam;

    static {
    }

    public static int nf(Context r3, String r4) {
        return qam(r3, r4, "drawable");
    }

    public static void qam(String r3) {
        qam = r3;
    }

    private static String qam(Context r3) {
        if (qam != null) goto L6;
        qam = r3.getPackageName();
    L6:
        return qam;
    }

    private static int qam(Context r3, String r4, String r5) {
        if (nf != null) goto L6;
        nf = r3.getResources();
    L6:
        return nf.getIdentifier(r4, r5, qam(r3));
    }

    public static int qam(Context r3, String r4) {
        return qam(r3, r4, "raw");
    }
}
