package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0923Fz implements InterfaceC2408qI {
    public final C2407qH A00;
    public final InterfaceC2408qI A01;

    public C0923Fz(InterfaceC2408qI r3, int r4, int r5) {
        this.A01 = r3;
        this.A00 = new C2407qH(r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2408qI
    public final void AIM(String r3) {
        this.A00.A04(r3);
        if (this.A00.A02() != null) goto L5;
        return;
    L5:
        if (AbstractC2410qK.A09(this.A00) == false) goto L9;
        this.A01.AIM(this.A00.A02());
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2408qI
    public final void flush() {
        this.A00.A03();
    L4:
        if (this.A00.A02() == null) goto L9;
        if (AbstractC2410qK.A09(this.A00) == false) goto L8;
        this.A01.AIM(this.A00.A02());
    L8:
        this.A00.A03();
        goto L4
    }
}
