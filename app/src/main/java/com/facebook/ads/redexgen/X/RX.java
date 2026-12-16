package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class RX implements InterfaceC1327Wl {
    public long A00;
    public long A01;
    public RX A02;
    public C1326Wk A03;

    public RX(long r3, int r4) {
        A02(r3, r4);
    }

    public final int A00(long r3) {
        return ((int) (r3 - this.A01)) + this.A03.A00;
    }

    public final RX A01() {
        this.A03 = null;
        RX r3 = this.A02;
        this.A02 = null;
        return r3;
    }

    public final void A02(long r3, int r5) {
        if (this.A03 != null) goto L7;
        boolean r4 = true;
    L5:
        AbstractC1062Ln.A08(r4);
        this.A01 = r3;
        this.A00 = ((long) r5) + r3;
        return;
    L7:
        r4 = false;
        goto L5
    }

    public final void A03(C1326Wk r3, RX r4) {
        this.A03 = r3;
        this.A02 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1327Wl
    public final C1326Wk A7U() {
        return (C1326Wk) AbstractC1062Ln.A01(this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1327Wl
    public final RX ADT() {
        if (this.A02 != null) goto L5;
        return null;
    L5:
        if (this.A02.A03 != null) goto L9;
        return null;
    L9:
        return this.A02;
    }
}
