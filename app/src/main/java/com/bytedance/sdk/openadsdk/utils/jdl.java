package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class jdl {
    private static boolean lej;
    private static long nf;
    private static WeakReference<com.bytedance.sdk.openadsdk.core.model.as> qam;

    public static boolean lej() {
        WeakReference<com.bytedance.sdk.openadsdk.core.model.as> r3 = qam;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.get() == null) goto L10;
        lej = true;
        return true;
    L10:
        return false;
    }

    private static void nf(final long r7) {
        WeakReference<com.bytedance.sdk.openadsdk.core.model.as> r3 = qam;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r7 <= 0) goto L13;
        com.bytedance.sdk.openadsdk.core.model.as r4 = r3.get();
        if (r4 == null) goto L14;
        com.bytedance.sdk.openadsdk.sh.lej.qam(System.currentTimeMillis(), r4, r4.jdl(), "store_duration", new AnonymousClass1(r7));
        qam = null;
        lej = false;
        return;
    L14:
        return;
    }

    public static void qam(com.bytedance.sdk.openadsdk.core.model.as r3) {
        com.bytedance.sdk.openadsdk.core.model.wc r4 = r3.ft();
        if (r4 != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r4.qam()) == false) goto L8;
        return;
    L8:
        qam = new WeakReference(r3);
    }

    public static void qam(long r3) {
        nf(r3);
    }

    public static void nf() {
        if (qam != null) goto L5;
        return;
    L5:
        if (lej == true) goto L9;
        nf = SystemClock.elapsedRealtime();
        return;
    }

    public static void qam() {
        if (qam != null) goto L5;
        return;
    L5:
        if (lej == false) goto L7;
        return;
    L7:
        if (nf <= 0) goto L9;
        nf(SystemClock.elapsedRealtime() - nf);
    L9:
        qam = null;
        nf = 0;
    }
}
