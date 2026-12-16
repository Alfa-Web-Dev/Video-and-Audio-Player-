package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C8y implements InterfaceC1049La {
    public final C8v A00;
    public final S9 A01;
    public final LZ[] A02;

    public C8y(LZ... r3) {
        this(r3, new C8v(), new S9());
    }

    public C8y(LZ[] r4, C8v r5, S9 r6) {
        this.A02 = new LZ[r4.length + 2];
        System.arraycopy(r4, 0, this.A02, 0, r4.length);
        this.A00 = r5;
        this.A01 = r6;
        this.A02[r4.length] = r5;
        this.A02[r4.length + 1] = r6;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1049La
    public final UQ A4g(UQ r3) {
        this.A01.A02(r3.A01);
        this.A01.A01(r3.A00);
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1049La
    public final boolean A4h(boolean r3) {
        this.A00.A0D(r3);
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1049La
    public final LZ[] A7Z() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1049La
    public final long A96(long r3) {
        return this.A01.A00(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1049La
    public final long A9l() {
        return this.A00.A0C();
    }
}
