package com.bytedance.sdk.component.nf.qam.nf;

/* JADX INFO: loaded from: classes2.dex */
final class wc {
    static long nf;
    static jdl qam;

    private wc() {
    }

    static jdl qam() {
        monitor-enter(wc.class);
        jdl r3 = qam;     // Catch: Throwable -> L9
        if (r3 == null) goto L11;
        qam = r3.wc;     // Catch: Throwable -> L9
        r3.wc = null;     // Catch: Throwable -> L9
        nf -= 8192;     // Catch: Throwable -> L9
        monitor-exit(wc.class);     // Catch: Throwable -> L9
        return r3;
    L11:
        monitor-exit(wc.class);
        return new jdl();
    L9:
        th = move-exception;
        throw th;
    }

    static void qam(jdl r9) {
        if (r9.wc != null) goto L23;
        if (r9.no != null) goto L23;
        if (r9.sh == false) goto L10;
        return;
    L10:
        monitor-enter(wc.class);
        long r3 = nf;     // Catch: Throwable -> L15
        if ((r3 + 8192) <= 65536) goto L17;
        monitor-exit(wc.class);     // Catch: Throwable -> L15
        return;
    L17:
        nf = r3 + 8192;     // Catch: Throwable -> L15
        r9.wc = qam;     // Catch: Throwable -> L15
        r9.lej = 0;     // Catch: Throwable -> L15
        r9.nf = 0;     // Catch: Throwable -> L15
        qam = r9;     // Catch: Throwable -> L15
        monitor-exit(wc.class);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L23:
        throw new IllegalArgumentException();
    }
}
