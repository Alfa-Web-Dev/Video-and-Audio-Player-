package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1035Kk {
    public long A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public C1035Kk() {
        this.A00 = Long.MIN_VALUE;
    }

    public static /* synthetic */ long A00(C1035Kk r3) {
        return r3.A01;
    }

    public static /* synthetic */ long A01(C1035Kk r3) {
        return r3.A00;
    }

    public static /* synthetic */ boolean A02(C1035Kk r3) {
        return r3.A03;
    }

    public static /* synthetic */ boolean A03(C1035Kk r3) {
        return r3.A02;
    }

    public static /* synthetic */ boolean A04(C1035Kk r3) {
        return r3.A04;
    }

    public final C1035Kk A05(long r4) {
        if (r4 != Long.MIN_VALUE) goto L5;
    L6:
        boolean r3 = true;
    L7:
        AbstractC1062Ln.A07(r3);
        this.A00 = r4;
        return this;
    L5:
        if (r4 >= 0) goto L6;
        r3 = false;
        goto L7
    }

    public final C1035Kk A06(long r4) {
        if (r4 < 0) goto L7;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A07(r3);
        this.A01 = r4;
        return this;
    L7:
        r3 = false;
        goto L5
    }

    public final C1035Kk A07(boolean r3) {
        this.A02 = r3;
        return this;
    }

    public final C1035Kk A08(boolean r3) {
        this.A03 = r3;
        return this;
    }

    public final C1035Kk A09(boolean r3) {
        this.A04 = r3;
        return this;
    }

    public final C9O A0A() {
        return A0B();
    }

    @Deprecated
    public final C9O A0B() {
        return new C9O(this, null);
    }
}
