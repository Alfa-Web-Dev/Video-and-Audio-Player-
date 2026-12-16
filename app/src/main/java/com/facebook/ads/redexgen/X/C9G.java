package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9G, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C9G implements NN {
    public int A00;
    public int A01;
    public InterfaceC1108Ni A02;
    public WW<String> A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public final C1103Nd A07;

    public C9G() {
        this.A07 = new C1103Nd();
        this.A00 = 8000;
        this.A01 = 8000;
    }

    public final C9G A00(InterfaceC1108Ni r3) {
        this.A02 = r3;
        return this;
    }

    public final C9G A01(String r3) {
        this.A04 = r3;
        return this;
    }

    public final C4K A02() {
        C4K r3 = new C4K(this.A04, this.A00, this.A01, this.A05, this.A07, this.A03, this.A06, null);
        if (this.A02 == null) goto L5;
        r3.A4T(this.A02);
    L5:
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.NN
    public final /* bridge */ /* synthetic */ T8 A5r() {
        return A02();
    }
}
