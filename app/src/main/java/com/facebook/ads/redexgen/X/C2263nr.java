package com.facebook.ads.redexgen.X;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2263nr {
    public long A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final InterfaceC2261np A0B;
    public final String A0C;
    public final List<C2262nq> A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C2263nr(C2097lA r8, InterfaceC2261np r9) {
        this.A0C = C2263nr.class.getSimpleName();
        this.A07 = 101;
        this.A0A = 102;
        this.A08 = 103;
        this.A03 = 104;
        this.A09 = 105;
        this.A02 = 106;
        this.A04 = 107;
        this.A05 = 108;
        this.A06 = 109;
        this.A01 = 110;
        boolean r6 = false;
        this.A0E = false;
        this.A00 = -1;
        this.A0D = new LinkedList();
        int nativeViewabilityHistorySamplingRate = AbstractC2207mx.A0D(r8);
        if (nativeViewabilityHistorySamplingRate >= 1) goto L8;
        this.A0F = false;
    L5:
        this.A0B = r9;
        return;
    L8:
        if (r8.A09().A00() >= (1.0d / ((double) nativeViewabilityHistorySamplingRate))) goto L10;
        r6 = true;
    L10:
        this.A0F = r6;
        goto L5
    }

    private int A00() {
        return this.A0B.A8E();
    }

    private int A01() {
        if (this.A00 > 0) goto L5;
        return -1;
    L5:
        return (int) (System.currentTimeMillis() - this.A00);
    }

    public static /* synthetic */ List A02(C2263nr r3) {
        return r3.A0D;
    }

    private void A03(C2262nq r3) {
        List<C2262nq> r4 = this.A0D;
        monitor-enter(r4);
        this.A0D.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void A04() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new C2262nq(A01(), 110, A00(), null));
    }

    public final void A05() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new C2262nq(A01(), 106, A00(), null));
    }

    public final void A06() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new C2262nq(A01(), 104, A00(), null));
    }

    public final void A07() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new C2262nq(A01(), 109, -1, null));
    }

    public final void A08() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new C2262nq(A01(), 108, A00(), null));
    }

    public final void A09() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        this.A00 = System.currentTimeMillis();
        A03(new C2262nq(0, 101, -1, null));
    }

    public final void A0A() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new C2262nq(A01(), 105, A00(), null));
    }

    public final void A0B() {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new C2262nq(A01(), 102, A00(), null));
    }

    public final void A0C(C2097lA r6, String r7) {
        if (this.A0F == true) goto L5;
        return;
    L5:
        A03(new C2262nq(A01(), 103, A00(), null));
        ExecutorC2433qh.A06.execute(new RunnableC2260no(this, r7, r6));
    }
}
