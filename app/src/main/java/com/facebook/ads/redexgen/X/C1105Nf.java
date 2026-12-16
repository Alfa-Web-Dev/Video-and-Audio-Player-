package com.facebook.ads.redexgen.X;

import androidx.core.view.InputDeviceCompat;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1105Nf implements InterfaceC1604d3 {
    public static String[] A06;
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final C1084Mk A04;
    public final InterfaceC1595cu A05;

    static {
        A06 = new String[]{"DHB0POcPulic", "MmhVBmvLGTSAZOkR6rxXtA", "LuLWJ4grSGFWkIPrirGcW9gmkc", "", "rwUzpbX9RfbTCC", "HTgeiwQw48de", "C6i9nNWVCFzdPdraWB8iBbfITiLjcqTl", ""};
    }

    public C1105Nf(InterfaceC1595cu r3) {
        this.A05 = r3;
        this.A04 = new C1084Mk(32);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1604d3
    public final void A5k(C1084Mk r7, int r8) {
        if ((r8 & 1) == 0) goto L12;
        boolean r3 = true;
    L5:
        int r4 = -1;
        if (r3 == false) goto L8;
        r4 = r7.A09() + r7.A0I();
    L8:
        boolean payloadUnitStartIndicator = this.A03;
        if (payloadUnitStartIndicator == false) goto L15;
        if (r3 == true) goto L13;
        return;
    L13:
        this.A03 = false;
        r7.A0f(r4);
        this.A00 = 0;
    L15:
        if (r7.A07() <= 0) goto L48;
        int r5 = this.A00;
        if (A06[2].length() != 26) goto L19;
        A06[6] = "fZodozjggLqNFu6LL9x0Aapv2nTgyMll";
        if (r5 < 3) goto L23;
        int r6 = Math.min(r7.A07(), this.A01 - this.A00);
        r7.A0k(this.A04.A0l(), this.A00, r6);
        this.A00 += r6;
        if (this.A00 != this.A01) goto L15;
        boolean payloadUnitStartIndicator2 = this.A02;
        if (payloadUnitStartIndicator2 == true) goto L42;
        this.A04.A0e(this.A01);
    L47:
        this.A04.A0f(0);
        this.A05.A5j(this.A04);
        this.A00 = 0;
        goto L15
    L42:
        if (N1.A0I(this.A04.A0l(), 0, this.A01, -1) != 0) goto L43;
        this.A04.A0e(this.A01 - 4);
        goto L47
    L43:
        this.A03 = true;
        return;
    L23:
        if (this.A00 != 0) goto L28;
        int r9 = r7.A0I();
        r7.A0f(r7.A09() - 1);
        if (r9 != 255) goto L28;
        this.A03 = true;
        return;
    L28:
        int r10 = Math.min(r7.A07(), 3 - this.A00);
        r7.A0k(this.A04.A0l(), this.A00, r10);
        this.A00 += r10;
        if (this.A00 != 3) goto L15;
        this.A04.A0f(0);
        this.A04.A0e(3);
        this.A04.A0g(1);
        int r11 = this.A04.A0I();
        int r12 = this.A04.A0I();
        if ((r11 & 128) == 0) goto L36;
        boolean r13 = true;
    L33:
        this.A02 = r13;
        this.A01 = (((r11 & 15) << 8) | r12) + 3;
        if (this.A04.A08() >= this.A01) goto L15;
        this.A04.A0c(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(this.A01, this.A04.A08() * 2)));
        goto L15
    L36:
        r13 = false;
        goto L33
    L19:
        throw new RuntimeException();
    L48:
        return;
    L12:
        r3 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1604d3
    public final void AAo(C1092Ms r3, InterfaceC1386Yw r4, C1603d2 r5) {
        this.A05.AAo(r3, r4, r5);
        this.A03 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1604d3
    public final void AKO() {
        this.A03 = true;
    }
}
