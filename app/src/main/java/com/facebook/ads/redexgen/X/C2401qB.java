package com.facebook.ads.redexgen.X;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2401qB extends Thread implements Closeable {
    public boolean A00;
    public final /* synthetic */ C2402qC A01;

    public C2401qB(C2402qC r3) {
        this.A01 = r3;
        this.A00 = false;
        start();
    }

    public final synchronized void A00() {
        monitor-enter(this);
        C2402qC.A00(this.A01).A02();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        monitor-enter(this);
        this.A00 = true;     // Catch: Throwable -> L10
        C2402qC.A00(this.A01).A02();     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        join();     // Catch: InterruptedException -> L7
        return;
    L8:
        throw new InterruptedIOException();
    L10:
        e = move-exception;
        throw e;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L64;
        return;
    L64:
        C2402qC.A00(this.A01).A04();     // Catch: Throwable -> L41 Exception -> L50
        C2402qC r3 = this.A01;     // Catch: Throwable -> L41 Exception -> L50
        monitor-enter(r3);     // Catch: Throwable -> L41 Exception -> L50
        monitor-enter(this);     // Catch: Throwable -> L38
        boolean r4 = this.A00;     // Catch: Throwable -> L32
        boolean r5 = C2402qC.A00(this.A01).A05();     // Catch: Throwable -> L32
        monitor-exit(this);     // Catch: Throwable -> L32
        monitor-exit(r3);     // Catch: Throwable -> L17
        if (r4 == true) goto L20;
        if (r5 == false) goto L64;
        C2402qC.A02(this.A01).run();     // Catch: Throwable -> L30 Exception -> L50
    L30:
        th = th;
    L42:
        C2402qC r6 = this.A01;     // Catch: Throwable -> L61
        monitor-enter(r6);     // Catch: Throwable -> L61
        C2402qC.A00(this.A01).A03();     // Catch: Throwable -> L47
        C2402qC.A01(this.A01, null);     // Catch: Throwable -> L47
        monitor-exit(r6);     // Catch: Throwable -> L47
        throw th;     // Catch: Throwable -> L61
    L47:
        th = move-exception;
        throw th;     // Catch: Throwable -> L61
    L20:
        C2402qC r7 = this.A01;     // Catch: Throwable -> L61
        monitor-enter(r7);     // Catch: Throwable -> L61
        C2402qC.A00(this.A01).A03();     // Catch: Throwable -> L25
        C2402qC.A01(this.A01, null);     // Catch: Throwable -> L25
        monitor-exit(r7);     // Catch: Throwable -> L25
        return;
    L25:
        th = th;
    L77:
        throw th;     // Catch: Throwable -> L61
    L28:
        th = th;
    L17:
        th = th;
    L39:
        monitor-exit(r3);     // Catch: Throwable -> L38
        throw th;     // Catch: Throwable -> L41 Exception -> L50
    L32:
        th = th;
    L67:
        throw th;     // Catch: Throwable -> L38
    L35:
        th = th;
    L38:
        th = th;
    L61:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L41:
        th = th;
        goto L42
    L51:
        monitor-enter(this.A01);     // Catch: Throwable -> L61
        C2402qC.A00(this.A01).A03();     // Catch: Throwable -> L55
        C2402qC.A01(this.A01, null);     // Catch: Throwable -> L55
        return;
    L55:
        th = th;
    L69:
        throw th;     // Catch: Throwable -> L61
    L58:
        th = th;
        goto L69
    }
}
