package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class JM implements InterfaceC1834go {
    public JM() {
    }

    private C1835gp A00(InterfaceC1833gn r3) {
        return (C1835gp) r3.A7o();
    }

    public final void A01(InterfaceC1833gn r6) {
        if (r6.AA4() == true) goto L6;
        r6.AL4(0, 0, 0, 0);
        return;
    L6:
        float r4 = A94(r6);
        float r3 = A9U(r6);
        float elevation = AbstractC1837gr.A00(r4, r3, r6.A9T());
        int vPadding = (int) Math.ceil(elevation);
        float elevation2 = AbstractC1837gr.A01(r4, r3, r6.A9T());
        int r5 = (int) Math.ceil(elevation2);
        r6.AL4(vPadding, r5, vPadding, r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final ColorStateList A7b(InterfaceC1833gn r3) {
        return A00(r3).A05();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final float A8W(InterfaceC1833gn r3) {
        return r3.A7p().getElevation();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final float A94(InterfaceC1833gn r3) {
        return A00(r3).A03();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final float A9A(InterfaceC1833gn r3) {
        return A9U(r3) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final float A9B(InterfaceC1833gn r3) {
        return A9U(r3) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final float A9U(InterfaceC1833gn r3) {
        return A00(r3).A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final void AAs() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final void AAu(InterfaceC1833gn r3, Context r4, ColorStateList r5, float r6, float r7, float r8) {
        C1835gp background = new C1835gp(r5, r6);
        r3.AKd(background);
        View view = r3.A7p();
        view.setClipToOutline(true);
        view.setElevation(r7);
        AKq(r3, r8);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final void AEQ(InterfaceC1833gn r3) {
        AKq(r3, A94(r3));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final void AGZ(InterfaceC1833gn r3) {
        AKq(r3, A94(r3));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final void AKc(InterfaceC1833gn r3, ColorStateList r4) {
        A00(r3).A08(r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final void AKi(InterfaceC1833gn r3, float r4) {
        r3.A7p().setElevation(r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final void AKq(InterfaceC1833gn r4, float r5) {
        A00(r4).A07(r5, r4.AA4(), r4.A9T());
        A01(r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1834go
    public final void AL2(InterfaceC1833gn r3, float r4) {
        A00(r3).A06(r4);
    }
}
