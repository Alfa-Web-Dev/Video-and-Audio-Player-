package com.facebook.ads.redexgen.X;

import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class PS {
    public int A00;
    public int A01;
    public long A02;
    public Looper A03;
    public Object A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final Timeline A0A;
    public final InterfaceC1069Lu A0B;
    public final PQ A0C;
    public final PR A0D;

    public PS(PQ r3, PR r4, Timeline r5, int r6, InterfaceC1069Lu r7, Looper r8) {
        this.A0C = r3;
        this.A0D = r4;
        this.A0A = r5;
        this.A03 = r8;
        this.A0B = r7;
        this.A00 = r6;
        this.A02 = -9223372036854775807L;
        this.A05 = true;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final long A02() {
        return this.A02;
    }

    public final Looper A03() {
        return this.A03;
    }

    public final Timeline A04() {
        return this.A0A;
    }

    public final PR A05() {
        return this.A0D;
    }

    public final PS A06() {
        AbstractC1062Ln.A08(!this.A09);
        if (this.A02 != (-9223372036854775807L)) goto L5;
        AbstractC1062Ln.A07(this.A05);
    L5:
        this.A09 = true;
        this.A0C.AKV(this);
        return this;
    }

    public final PS A07(int r3) {
        AbstractC1062Ln.A08(!this.A09);
        this.A01 = r3;
        return this;
    }

    public final PS A08(Object r3) {
        AbstractC1062Ln.A08(!this.A09);
        this.A04 = r3;
        return this;
    }

    public final Object A09() {
        return this.A04;
    }

    public final synchronized void A0A(boolean r3) {
        monitor-enter(this);
        this.A07 |= r3;     // Catch: Throwable -> L6
        this.A08 = true;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean A0B() {
        return this.A05;
    }

    public final synchronized boolean A0C() throws InterruptedException {
        monitor-enter(this);
        AbstractC1062Ln.A08(this.A09);     // Catch: Throwable -> L14
        if (this.A03.getThread() == Thread.currentThread()) goto L6;
        boolean r3 = true;
    L7:
        AbstractC1062Ln.A08(r3);     // Catch: Throwable -> L14
    L9:
        if (this.A08 == true) goto L11;
        wait();     // Catch: Throwable -> L14
        goto L9
    L11:
        boolean r4 = this.A07;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r4;
    L6:
        r3 = false;
    L14:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean A0D() {
        monitor-enter(this);
        boolean r3 = this.A06;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
