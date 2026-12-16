package com.bytedance.sdk.openadsdk.core.wc;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class lej extends jdl {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile lej qam;

    private lej(Context r3) {
        super(r3);
    }

    public static lej qam(Context r3) {
        if (qam != null) goto L16;
        monitor-enter(lej.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new lej(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(lej.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }
}
