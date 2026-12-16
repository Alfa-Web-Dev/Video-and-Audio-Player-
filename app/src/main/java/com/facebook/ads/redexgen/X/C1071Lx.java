package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1071Lx {
    public boolean A00;
    public final InterfaceC1069Lu A01;

    public C1071Lx() {
        this(InterfaceC1069Lu.A00);
    }

    public C1071Lx(InterfaceC1069Lu r3) {
        this.A01 = r3;
    }

    public final synchronized void A00() throws InterruptedException {
        monitor-enter(this);
    L11:
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L6;
        wait();     // Catch: Throwable -> L8
        goto L11
    L6:
        monitor-exit(this);
    }

    public final synchronized void A01() {
        monitor-enter(this);
        boolean r3 = false;
    L15:
        boolean wasInterrupted = this.A00;     // Catch: Throwable -> L12
        if (wasInterrupted == true) goto L8;
        wait();     // Catch: InterruptedException -> L7 Throwable -> L12
    L7:
        r3 = true;
        goto L15
    L8:
        if (r3 == false) goto L10;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean A02() {
        monitor-enter(this);
        boolean r3 = this.A00;     // Catch: Throwable -> L6
        this.A00 = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean A03() {
        monitor-enter(this);
        boolean r3 = this.A00;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean A04() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        this.A00 = true;     // Catch: Throwable -> L12
        notifyAll();     // Catch: Throwable -> L12
        monitor-exit(this);
        return true;
    }

    public final synchronized boolean A05(long r7) throws InterruptedException {
        monitor-enter(this);
        if (r7 > 0) goto L8;
        boolean r3 = this.A00;     // Catch: Throwable -> L19
        monitor-exit(this);
        return r3;
    L8:
        long nowMs = this.A01.A6s();     // Catch: Throwable -> L19
        long r4 = nowMs + r7;     // Catch: Throwable -> L19
        if (r4 >= nowMs) goto L13;
        A00();     // Catch: Throwable -> L19
    L11:
        boolean r5 = this.A00;     // Catch: Throwable -> L19
        monitor-exit(this);
        return r5;
    L13:
        if (this.A00 == true) goto L11;
        if (nowMs >= r4) goto L11;
        long endMs = r4 - nowMs;     // Catch: Throwable -> L19
        wait(endMs);     // Catch: Throwable -> L19
        nowMs = this.A01.A6s();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }
}
