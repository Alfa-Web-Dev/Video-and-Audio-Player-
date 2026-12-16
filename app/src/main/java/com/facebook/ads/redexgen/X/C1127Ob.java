package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1127Ob {
    public int A00;
    public int A01;
    public PO A02;
    public boolean A03;

    public C1127Ob() {
    }

    public /* synthetic */ C1127Ob(OX r3) {
        this();
    }

    public static /* synthetic */ int A00(C1127Ob r3) {
        return r3.A01;
    }

    public static /* synthetic */ int A01(C1127Ob r3) {
        return r3.A00;
    }

    public static /* synthetic */ boolean A02(C1127Ob r3) {
        return r3.A03;
    }

    public final void A03(int r3) {
        this.A01 += r3;
    }

    public final void A04(int r4) {
        boolean r3 = true;
        if (this.A03 == true) goto L5;
    L10:
        this.A03 = true;
        this.A00 = r4;
        return;
    L5:
        if (this.A00 == 4) goto L10;
        if (r4 != 4) goto L9;
    L7:
        AbstractC1062Ln.A07(r3);
        return;
    L9:
        r3 = false;
        goto L7
    }

    public final void A05(PO r3) {
        this.A02 = r3;
        this.A01 = 0;
        this.A03 = false;
    }

    public final boolean A06(PO r3) {
        if (r3 == this.A02) goto L5;
    L8:
        return true;
    L5:
        if (this.A01 > 0) goto L8;
        if (this.A03 == true) goto L8;
        return false;
    }
}
