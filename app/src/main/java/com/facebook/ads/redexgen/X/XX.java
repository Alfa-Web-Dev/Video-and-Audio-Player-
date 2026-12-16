package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class XX {
    public int A00;
    public long A01;
    public XW A02;
    public XW A03;
    public boolean A04;
    public boolean A05;

    public XX() {
        this.A03 = new XW();
        this.A02 = new XW();
        this.A01 = -9223372036854775807L;
    }

    public final float A00() {
        if (A06() == true) goto L5;
        return -1.0f;
    L5:
        return (float) (1.0E9d / this.A03.A01());
    }

    public final int A01() {
        return this.A00;
    }

    public final long A02() {
        if (A06() == true) goto L5;
        return -9223372036854775807L;
    L5:
        return this.A03.A01();
    }

    public final long A03() {
        if (A06() == true) goto L5;
        return -9223372036854775807L;
    L5:
        return this.A03.A02();
    }

    public final void A04() {
        this.A03.A03();
        this.A02.A03();
        this.A04 = false;
        this.A01 = -9223372036854775807L;
        this.A00 = 0;
    }

    public final void A05(long r8) {
        this.A03.A04(r8);
        int r3 = 0;
        if (this.A03.A06() == false) goto L18;
        if (this.A05 == true) goto L18;
        this.A04 = false;
    L8:
        if (this.A04 == true) goto L10;
    L12:
        this.A01 = r8;
        if (this.A03.A06() == false) goto L16;
    L14:
        this.A00 = r3;
        return;
    L16:
        r3 = this.A00 + 1;
        goto L14
    L10:
        if (this.A02.A06() == false) goto L12;
        XW r4 = this.A03;
        XW previousMatcher = this.A02;
        this.A03 = previousMatcher;
        this.A02 = r4;
        this.A04 = false;
        this.A05 = false;
    L18:
        if (this.A01 == (-9223372036854775807L)) goto L8;
        if (this.A04 == true) goto L22;
    L23:
        this.A02.A03();
        this.A02.A04(this.A01);
    L24:
        this.A04 = true;
        this.A02.A04(r8);
        goto L8
    L22:
        if (this.A02.A05() == false) goto L24;
        goto L23
    }

    public final boolean A06() {
        return this.A03.A06();
    }
}
