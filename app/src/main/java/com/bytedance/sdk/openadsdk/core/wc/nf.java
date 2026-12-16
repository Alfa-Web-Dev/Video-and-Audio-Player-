package com.bytedance.sdk.openadsdk.core.wc;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class nf {
    private static volatile Boolean qam;

    private nf() {
    }

    public static com.bytedance.sdk.component.sh.nf nf(Context r3) {
        if (qam() == false) goto L7;
        return wc.qam(r3);
    L7:
        return lej.qam(r3).qam();
    }

    public static boolean qam() {
        if (qam != null) goto L16;
        monitor-enter(nf.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = Boolean.valueOf(com.bytedance.sdk.openadsdk.sks.jdl.qam("new_db", false));     // Catch: Throwable -> L9
    L11:
        monitor-exit(nf.class);     // Catch: Throwable -> L9
    L16:
        return qam.booleanValue();
    }

    public static com.bytedance.sdk.component.sh.nf qam(Context r3) {
        if (qam() == false) goto L7;
        return qam.qam(r3);
    L7:
        return com.bytedance.sdk.openadsdk.core.wc.qam(r3).qam();
    }
}
