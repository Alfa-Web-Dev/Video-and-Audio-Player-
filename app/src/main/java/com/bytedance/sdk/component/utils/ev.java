package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.muxer.WebmConstants;

/* JADX INFO: loaded from: classes2.dex */
public final class ev {
    private static boolean jdl = false;
    private static Resources lej = null;
    private static String nf = null;

    @SuppressLint({"StaticFieldLeak"})
    private static Context qam = null;
    private static String sh = null;
    private static boolean wc = false;

    static {
    }

    public static int jdl(Context r3, String r4) {
        return qam(r3, r4, "id");
    }

    public static Drawable lej(Context r3, String r4) {
        int r5 = sh(r3, r4);     // Catch: Exception -> L4
        return nf(r3).getDrawable(r5);
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "aes+mhauasKoT9tN", "X/wsggK+ZcK0RQ==", 93);
        return null;
    }

    public static int nf(Context r3, String r4) {
        return qam(r3, r4, TypedValues.Custom.S_STRING);
    }

    public static int no(Context r3, String r4) {
        return qam(r3, r4, "anim");
    }

    public static void qam(Context r3) {
        qam = r3;
    }

    private static String sh(Context r3) {
        if (sh != null) goto L6;
        sh = r3.getPackageName();
    L6:
        return sh;
    }

    public static int wc(Context r3, String r4) {
        return qam(r3, r4, "style");
    }

    public static Resources nf(Context r3) {
        Resources r4 = lej;
        if (r4 != null) goto L6;
        r4 = null;
    L6:
        Context r5 = qam;
        if (r5 == null) goto L9;
        r4 = r5.getResources();
    L9:
        if (r4 == null) goto L11;
        return r4;
    L11:
        return r3.getResources();
    }

    public static void qam(String r3) {
        sh = r3;
    }

    private static int qam(Context r3, String r4, String r5) {
        int r6 = nf(r3).getIdentifier(r4, r5, sh(r3));
        if (r6 == 0) goto L5;
        return r6;
    L5:
        if (jdl == true) goto L9;
        lej(r3);
        return nf(r3).getIdentifier(r4, r5, sh(r3));
    L9:
        return r3.getResources().getIdentifier(r4, r5, sh(r3));
    }

    public static synchronized void lej(Context r5) {
        monitor-enter(ev.class);
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "aes+mhauasKoT9tN", "Vu8mkDOwfMCJROVYnx61OljrPg==", WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS);     // Catch: Throwable -> L16
        Log.e("ResourceHelp", "makePluginResources failed", th);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(nf) == false) goto L9;
        monitor-exit(ev.class);
        return;
    L9:
        jdl = true;     // Catch: Throwable -> L12
        monitor-exit(ev.class);
    }

    public static int sh(Context r3, String r4) {
        return qam(r3, r4, "drawable");
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "aes+mhauasKoT9tN", "X/wsggK+ZcI=", 106);
        return 0;
    }

    public static String qam(Context r3, String r4) {
        int r5 = nf(r3, r4);
        return nf(r3).getString(r5);
    }
}
