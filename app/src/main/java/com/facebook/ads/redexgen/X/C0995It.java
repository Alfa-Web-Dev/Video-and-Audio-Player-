package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.It, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0995It extends AbstractC1946ig {
    public C0995It(AbstractC1962iw r3) {
        super(r3, null);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A06() {
        return this.A02.A1e();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A07() {
        return this.A02.A1e() - this.A02.A1c();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A08() {
        return this.A02.A1c();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A09() {
        return this.A02.A1f();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A0A() {
        return this.A02.A1V();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A0B() {
        return this.A02.A1b();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A0C() {
        return (this.A02.A1e() - this.A02.A1b()) - this.A02.A1c();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A0D(View r4) {
        C1963ix r3 = (C1963ix) r4.getLayoutParams();
        return this.A02.A1m(r4) + r3.rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A0E(View r4) {
        C1963ix r3 = (C1963ix) r4.getLayoutParams();
        return (this.A02.A1l(r4) + r3.leftMargin) + r3.rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A0F(View r4) {
        C1963ix r3 = (C1963ix) r4.getLayoutParams();
        return (this.A02.A1k(r4) + r3.topMargin) + r3.bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A0G(View r4) {
        C1963ix r3 = (C1963ix) r4.getLayoutParams();
        return this.A02.A1j(r4) - r3.leftMargin;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A0H(View r4) {
        this.A02.A2T(r4, true, this.A01);
        return this.A01.right;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final int A0I(View r4) {
        this.A02.A2T(r4, true, this.A01);
        return this.A01.left;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1946ig
    public final void A0K(int r3) {
        this.A02.A29(r3);
    }
}
