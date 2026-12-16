package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0776Ah implements InterfaceC1598cx {
    public int A00;
    public ValueAnimator A01;
    public EnumC1602d1 A02;
    public final int A03;
    public final int A04;
    public final View A05;

    public C0776Ah(View r3, int r4, int r5, int r6) {
        this.A02 = EnumC1602d1.A05;
        this.A05 = r3;
        this.A03 = r4;
        this.A00 = r5;
        this.A04 = r6;
    }

    private ValueAnimator A00(int r4, int r5, View r6) {
        ValueAnimator r3 = ValueAnimator.ofInt(new int[]{r4, r5});
        r3.setDuration(this.A03);
        r3.addUpdateListener(new C1580cf(this, r6));
        return r3;
    }

    public static /* synthetic */ ValueAnimator A01(C0776Ah r3) {
        return r3.A01;
    }

    public static /* synthetic */ ValueAnimator A02(C0776Ah r3, ValueAnimator r4) {
        r3.A01 = r4;
        return r4;
    }

    public static /* synthetic */ View A03(C0776Ah r3) {
        return r3.A05;
    }

    public static /* synthetic */ EnumC1602d1 A04(C0776Ah r3, EnumC1602d1 r4) {
        r3.A02 = r4;
        return r4;
    }

    public static /* synthetic */ void A05(C0776Ah r3, boolean r4) {
        r3.A07(r4);
    }

    public static /* synthetic */ void A06(C0776Ah r3, boolean r4) {
        r3.A08(r4);
    }

    private void A07(boolean r4) {
        if (r4 == false) goto L5;
        this.A02 = EnumC1602d1.A06;
        this.A01 = A00(this.A00, this.A04, this.A05);
        this.A01.addListener(new C1581cg(this));
        this.A01.start();
        return;
    L5:
        ViewGroup.LayoutParams r3 = this.A05.getLayoutParams();
        r3.height = this.A04;
        this.A05.setLayoutParams(r3);
        AbstractC2428qc.A0I(this.A05);
        this.A02 = EnumC1602d1.A05;
    }

    private void A08(boolean r4) {
        AbstractC2428qc.A0M(this.A05);
        if (r4 == false) goto L6;
        this.A02 = EnumC1602d1.A04;
        this.A01 = A00(this.A04, this.A00, this.A05);
        this.A01.addListener(new C1584cj(this));
        this.A01.start();
        return;
    L6:
        ViewGroup.LayoutParams r3 = this.A05.getLayoutParams();
        r3.height = this.A00;
        this.A05.setLayoutParams(r3);
        this.A02 = EnumC1602d1.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final void A4b(boolean r3, boolean r4) {
        if (r4 == false) goto L5;
        A07(r3);
        return;
    L5:
        A08(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final EnumC1602d1 A9o() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final void cancel() {
        if (this.A01 == null) goto L6;
        this.A01.cancel();
        return;
    }
}
