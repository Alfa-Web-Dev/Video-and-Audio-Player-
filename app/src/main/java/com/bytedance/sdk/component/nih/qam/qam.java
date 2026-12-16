package com.bytedance.sdk.component.nih.qam;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private static volatile qam nf;
    private volatile nf qam;

    private qam() {
    }

    public static qam qam() {
        if (nf != null) goto L16;
        monitor-enter(qam.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (nf != null) goto L11;
        nf = new qam();     // Catch: Throwable -> L9
    L11:
        monitor-exit(qam.class);     // Catch: Throwable -> L9
    L16:
        return nf;
    }

    public nf nf() {
        return this.qam;
    }

    public void qam(nf r3) {
        this.qam = r3;
    }
}
