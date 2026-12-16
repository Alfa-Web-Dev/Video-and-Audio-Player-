package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.89, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AnonymousClass89 extends AbstractC1229Sl implements InterfaceC1508bV {
    public long A00;
    public InterfaceC1508bV A01;

    @Override // com.facebook.ads.redexgen.X.AbstractC1229Sl
    public abstract void A0B();

    public AnonymousClass89() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1109Nj
    public final void A0A() {
        super.A0A();
        this.A01 = null;
    }

    public final void A0C(long r4, InterfaceC1508bV r6, long r7) {
        this.A01 = r4;
        this.A01 = r6;
        if (r7 != Long.MAX_VALUE) goto L5;
        r7 = this.A01;
    L5:
        this.A00 = r7;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final List<C1245Tb> A88(long r4) {
        return ((InterfaceC1508bV) AbstractC1062Ln.A01(this.A01)).A88(r4 - this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final long A8e(int r5) {
        return ((InterfaceC1508bV) AbstractC1062Ln.A01(this.A01)).A8e(r5) + this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A8f() {
        return ((InterfaceC1508bV) AbstractC1062Ln.A01(this.A01)).A8f();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A9D(long r4) {
        return ((InterfaceC1508bV) AbstractC1062Ln.A01(this.A01)).A9D(r4 - this.A00);
    }
}
