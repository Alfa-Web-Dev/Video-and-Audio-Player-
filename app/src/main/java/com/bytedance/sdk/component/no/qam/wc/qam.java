package com.bytedance.sdk.component.no.qam.wc;

import com.bytedance.sdk.component.no.qam.no;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private static volatile nf qam;

    public static nf qam() {
        if (qam != null) goto L16;
        monitor-enter(nf.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new lej(no.wc().jdl(), new wc(no.wc().jdl()));     // Catch: Throwable -> L9
    L11:
        monitor-exit(nf.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }
}
