package com.facebook.ads.redexgen.X;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2402qC implements Closeable {
    public C2401qB A00;
    public boolean A01;
    public final C2400qA A02;
    public final Runnable A03;

    public C2402qC(long r3, Runnable r4) {
        this.A02 = new C2400qA(r3);
        this.A02.A02();
        this.A03 = r4;
        this.A01 = false;
    }

    public static /* synthetic */ C2400qA A00(C2402qC r3) {
        return r3.A02;
    }

    public static /* synthetic */ C2401qB A01(C2402qC r3, C2401qB r4) {
        r3.A00 = r4;
        return r4;
    }

    public static /* synthetic */ Runnable A02(C2402qC r3) {
        return r3.A03;
    }

    private final synchronized void A03() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == null) goto L6;
    L11:
        monitor-exit(this);
        return;
    L6:
        if (this.A01 == true) goto L11;
        this.A00 = new C2401qB(this);     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    public final C2400qA A04() {
        return this.A02;
    }

    public final synchronized void A05() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.A00 != null) goto L10;
        this.A00 = new C2401qB(this);     // Catch: Throwable -> L13
    L10:
        this.A00.A00();     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    public final synchronized void A06() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A02.A05() == true) goto L6;
    L8:
        monitor-exit(this);
        return;
    L6:
        if (this.A01 == true) goto L8;
        A03();     // Catch: Throwable -> L10
        goto L8
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        monitor-enter(this);
        this.A01 = true;     // Catch: Throwable -> L9
        C2401qB executing = this.A00;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        if (executing == null) goto L14;
        executing.close();
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
