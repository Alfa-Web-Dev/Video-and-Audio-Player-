package com.bytedance.sdk.component.no.qam.qam.qam;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends nf {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile qam qam;

    private qam(Context r3) {
        super(r3);
    }

    @Override // com.bytedance.sdk.component.no.qam.qam.qam.nf
    public /* bridge */ /* synthetic */ nf.C0066nf qam() {
        return super.qam();
    }

    public static qam qam(Context r3) {
        if (qam != null) goto L16;
        monitor-enter(qam.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new qam(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(qam.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }
}
