package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class wc extends no {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile wc qam;

    private wc(Context r3) {
        super(r3);
    }

    public static wc qam(Context r3) {
        if (qam != null) goto L16;
        monitor-enter(wc.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new wc(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(wc.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }
}
