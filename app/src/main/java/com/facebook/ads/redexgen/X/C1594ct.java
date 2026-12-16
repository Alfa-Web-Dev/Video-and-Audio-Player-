package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ct, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1594ct {
    public int A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C1083Mj A05;
    public final C1092Ms A06;
    public final InterfaceC1582ch A07;

    public C1594ct(InterfaceC1582ch r3, C1092Ms r4) {
        this.A07 = r3;
        this.A06 = r4;
        this.A05 = new C1083Mj(new byte[64]);
    }

    private void A00() {
        this.A05.A09(8);
        this.A03 = this.A05.A0H();
        this.A02 = this.A05.A0H();
        this.A05.A09(6);
        this.A00 = this.A05.A04(8);
    }

    private void A01() {
        this.A01 = 0;
        if (this.A03 == false) goto L11;
        this.A05.A09(4);
        long r3 = ((long) this.A05.A04(3)) << 30;
        this.A05.A09(1);
        long pts = this.A05.A04(15) << 15;
        long r4 = r3 | pts;
        this.A05.A09(1);
        long pts2 = this.A05.A04(15);
        long r5 = r4 | pts2;
        this.A05.A09(1);
        if (this.A04 == false) goto L7;
    L9:
        this.A01 = this.A06.A06(r5);
        return;
    L7:
        if (this.A02 == false) goto L9;
        this.A05.A09(4);
        long pts3 = this.A05.A04(3);
        this.A05.A09(1);
        long pts4 = (pts3 << 30) | ((long) (this.A05.A04(15) << 15));
        this.A05.A09(1);
        long pts5 = pts4 | ((long) this.A05.A04(15));
        this.A05.A09(1);
        this.A06.A06(pts5);
        this.A04 = true;
        goto L9
    }

    public final void A02() {
        this.A04 = false;
        this.A07.AKO();
    }

    public final void A03(C1084Mk r5) throws L9 {
        r5.A0k(this.A05.A00, 0, 3);
        this.A05.A08(0);
        A00();
        r5.A0k(this.A05.A00, 0, this.A00);
        this.A05.A08(0);
        A01();
        this.A07.AI4(this.A01, 4);
        this.A07.A5j(r5);
        this.A07.AI3();
    }
}
