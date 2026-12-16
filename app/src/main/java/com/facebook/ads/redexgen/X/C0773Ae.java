package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0773Ae implements InterfaceC1598cx {
    public static String[] A06;
    public ValueAnimator A00;
    public EnumC1602d1 A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final View A05;

    static {
        A06 = new String[]{"Zp1jBMTXyTngXAjRlLP1q6RZbaUI", "nHljDkT3i8Wirocu51jroGsoJHOhv1cR", "sP6X6aS", "KZL6M4", "KoOjzqZIxieUbLbPf8D", "B1jmqrSafv9jI6Lw73IRSYcL6IlnF6YH", "FLN3m70EKIfdw8", "ppmNyXlbfQKy53gkSU0tUatt7Y3PBdXb"};
    }

    public C0773Ae(View r3, int r4, int r5, int r6) {
        this.A01 = EnumC1602d1.A05;
        this.A05 = r3;
        this.A02 = r4;
        this.A04 = r5;
        this.A03 = r6;
    }

    private ValueAnimator A00(View r4, int r5, int r6) {
        ValueAnimator r3 = ValueAnimator.ofInt(new int[]{r5, r6});
        r3.setDuration(this.A02);
        r3.addUpdateListener(new C1564cP(this, r4));
        return r3;
    }

    public static /* synthetic */ ValueAnimator A01(C0773Ae r3, ValueAnimator r4) {
        r3.A00 = r4;
        return r4;
    }

    public static /* synthetic */ View A02(C0773Ae r3) {
        return r3.A05;
    }

    public static /* synthetic */ EnumC1602d1 A03(C0773Ae r3, EnumC1602d1 r4) {
        r3.A01 = r4;
        return r4;
    }

    private void A04() {
        if (this.A00 == null) goto L10;
        ValueAnimator r3 = this.A00;
        if (A06[1].charAt(28) != 'v') goto L7;
        String[] r4 = A06;
        r4[7] = "75AaLozsvbqC7RPKNa9MBDOQqsQ1eQ5U";
        r4[5] = "oWQ9IgFva7oIaP1s8z2NxAvwjcynmKEe";
        r3.removeAllListeners();
        this.A00 = null;
        return;
    L7:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A05(C0773Ae r3) {
        r3.A04();
    }

    public static /* synthetic */ void A06(C0773Ae r3, boolean r4) {
        r3.A08(r4);
    }

    public static /* synthetic */ void A07(C0773Ae r3, boolean r4) {
        r3.A09(r4);
    }

    private void A08(boolean r4) {
        if (r4 == false) goto L5;
        this.A01 = EnumC1602d1.A06;
        this.A00 = A00(this.A05, this.A03, this.A04);
        this.A00.addListener(new C1565cQ(this));
        this.A00.start();
        return;
    L5:
        this.A05.setTranslationY(this.A04);
        AbstractC2428qc.A0I(this.A05);
        this.A01 = EnumC1602d1.A05;
    }

    private void A09(boolean r5) {
        AbstractC2428qc.A0M(this.A05);
        if (r5 == false) goto L6;
        this.A01 = EnumC1602d1.A04;
        this.A00 = A00(this.A05, this.A04, this.A03);
        this.A00.addListener(new C1572cX(this));
        this.A00.start();
        return;
    L6:
        View r3 = this.A05;
        if (A06[1].charAt(28) != 'v') goto L9;
        A06[4] = "CRQ3If4kF9c";
        r3.setTranslationY(this.A03);
        this.A01 = EnumC1602d1.A03;
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final void A4b(boolean r3, boolean r4) {
        if (r4 == false) goto L5;
        A08(r3);
        return;
    L5:
        A09(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final EnumC1602d1 A9o() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final void cancel() {
        if (this.A00 == null) goto L6;
        this.A00.cancel();
        return;
    }
}
