package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2063kZ {
    public final long A00;
    public final EnumC2062kY A01;
    public final String A02;
    public final boolean A03;

    public C2063kZ(String r7, boolean r8, EnumC2062kY r9) {
        this(r7, r8, r9, System.currentTimeMillis());
    }

    public C2063kZ(String r3, boolean r4, EnumC2062kY r5, long r6) {
        this.A02 = r3;
        this.A03 = r4;
        this.A01 = r5;
        this.A00 = r6;
    }

    public static C2063kZ A00() {
        return new C2063kZ("", true, EnumC2062kY.A06, -1);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC2062kY A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
