package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.78, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AnonymousClass78 implements GM {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public AnonymousClass78(NativeAdListener r3, NativeAdBase r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2241nV
    public final void ADi() {
        AbstractC2312oh.A00(new GI(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2241nV
    public final void ADm() {
        AbstractC2312oh.A00(new GJ(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2241nV
    public final void AEr(C2264nt r3) {
        AbstractC2312oh.A00(new GL(this, r3));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2241nV
    public final void AFq() {
        AbstractC2312oh.A00(new GH(this));
    }

    @Override // com.facebook.ads.redexgen.X.GM
    public final void AFv() {
        AbstractC2312oh.A00(new GK(this));
    }
}
