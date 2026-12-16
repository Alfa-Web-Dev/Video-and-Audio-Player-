package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1014Jp {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;

    public C1014Jp() {
        this.A01 = 0;
        this.A02 = 0;
        this.A04 = 1;
        this.A00 = 1;
        this.A03 = 0;
    }

    public final C1014Jp A00(int r3) {
        this.A00 = r3;
        return this;
    }

    public final C1014Jp A01(int r3) {
        this.A01 = r3;
        return this;
    }

    public final C1014Jp A02(int r3) {
        this.A02 = r3;
        return this;
    }

    public final C1014Jp A03(int r3) {
        this.A03 = r3;
        return this;
    }

    public final C1014Jp A04(int r3) {
        this.A04 = r3;
        return this;
    }

    public final C1290Ux A05() {
        return new C1290Ux(this.A01, this.A02, this.A04, this.A00, this.A03, null);
    }
}
