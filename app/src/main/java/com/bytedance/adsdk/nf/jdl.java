package com.bytedance.adsdk.nf;

import android.content.Context;
import android.os.Trace;

/* JADX INFO: loaded from: classes2.dex */
public class jdl {
    private static volatile com.bytedance.adsdk.nf.sh.qgq dvi = null;
    private static String[] jdl = null;
    private static boolean lej = true;
    private static boolean nf = false;
    private static com.bytedance.adsdk.nf.sh.jdl nih = null;
    private static int no = 0;
    private static volatile com.bytedance.adsdk.nf.sh.no oe = null;
    public static boolean qam = false;
    private static int qgq = 0;
    private static boolean sh = true;
    private static long[] wc;
    private static com.bytedance.adsdk.nf.sh.wc xi;

    static {
    }

    public static float nf(String r4) {
        int r3 = qgq;
        if (r3 <= 0) goto L7;
        qgq = r3 - 1;
        return 0.0f;
    L7:
        if (nf == true) goto L9;
        return 0.0f;
    L9:
        int r5 = no - 1;
        no = r5;
        if (r5 == (-1)) goto L18;
        if (r4.equals(jdl[r5]) == false) goto L16;
        Trace.endSection();
        return (System.nanoTime() - wc[no]) / 1000000.0f;
    L16:
        throw new IllegalStateException("Unbalanced trace call " + r4 + ". Expected " + jdl[no] + ".");
    L18:
        throw new IllegalStateException("Can't end trace section. There are none.");
    }

    public static void qam(String r4) {
        if (nf == true) goto L5;
        return;
    L5:
        int r3 = no;
        if (r3 != 20) goto L9;
        qgq++;
        return;
    L9:
        jdl[r3] = r4;
        wc[r3] = System.nanoTime();
        Trace.beginSection(r4);
        no++;
    }

    public static com.bytedance.adsdk.nf.sh.qgq qam(Context r3) {
        com.bytedance.adsdk.nf.sh.qgq r4 = dvi;
        if (r4 == null) goto L5;
        return r4;
    L5:
        monitor-enter(com.bytedance.adsdk.nf.sh.qgq.class);
        com.bytedance.adsdk.nf.sh.qgq r5 = dvi;     // Catch: Throwable -> L13
        if (r5 != null) goto L15;
        com.bytedance.adsdk.nf.sh.no r6 = nf(r3);     // Catch: Throwable -> L13
        com.bytedance.adsdk.nf.sh.wc r7 = xi;     // Catch: Throwable -> L13
        if (r7 != null) goto L12;
        r7 = new com.bytedance.adsdk.nf.sh.nf();     // Catch: Throwable -> L13
    L12:
        r5 = new com.bytedance.adsdk.nf.sh.qgq(r6, r7);     // Catch: Throwable -> L13
        dvi = r5;     // Catch: Throwable -> L13
    L15:
        monitor-exit(com.bytedance.adsdk.nf.sh.qgq.class);     // Catch: Throwable -> L13
        return r5;
    L13:
        th = move-exception;
        throw th;
    }

    public static com.bytedance.adsdk.nf.sh.no nf(Context r3) {
        if (lej == true) goto L6;
        return null;
    L6:
        final Context r4 = r3.getApplicationContext();
        com.bytedance.adsdk.nf.sh.no r5 = oe;
        if (r5 == null) goto L9;
        return r5;
    L9:
        monitor-enter(com.bytedance.adsdk.nf.sh.no.class);
        com.bytedance.adsdk.nf.sh.no r6 = oe;     // Catch: Throwable -> L17
        if (r6 != null) goto L19;
        com.bytedance.adsdk.nf.sh.jdl r7 = nih;     // Catch: Throwable -> L17
        if (r7 != null) goto L16;
        r7 = new AnonymousClass1(r4);     // Catch: Throwable -> L17
    L16:
        r6 = new com.bytedance.adsdk.nf.sh.no(r7);     // Catch: Throwable -> L17
        oe = r6;     // Catch: Throwable -> L17
    L19:
        monitor-exit(com.bytedance.adsdk.nf.sh.no.class);     // Catch: Throwable -> L17
        return r6;
    L17:
        th = move-exception;
        throw th;
    }

    public static boolean qam() {
        return sh;
    }
}
