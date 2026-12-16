package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1986jK {
    public static InterfaceC1853h7<C1986jK> A03;
    public int A00;
    public C1957ir A01;
    public C1957ir A02;

    static {
        A03 = new JJ(20);
    }

    public C1986jK() {
    }

    public static C1986jK A00() {
        C1986jK record = A03.A3X();
        if (record == null) goto L5;
        return record;
    L5:
        return new C1986jK();
    }

    public static void A01() {
    L3:
        if (A03.A3X() != null) goto L3;
    }

    public static void A02(C1986jK r3) {
        r3.A00 = 0;
        r3.A02 = null;
        r3.A01 = null;
        A03.AIu(r3);
    }
}
