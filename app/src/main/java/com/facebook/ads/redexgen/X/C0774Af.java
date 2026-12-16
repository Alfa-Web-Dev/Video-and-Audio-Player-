package com.facebook.ads.redexgen.X;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0774Af implements InterfaceC1598cx {
    public static byte[] A06;
    public static String[] A07;
    public ValueAnimator A00;
    public EnumC1602d1 A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final View A05;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 98);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A06 = new byte[]{40, 25, 44, 40, -9, 35, 32, 35, 38};
    }

    static {
        A07 = new String[]{"A7BI5", "gKWOMBrJHuMwvM90e1kQxbLVjOWHbC33", "UYN9ptwwhG6kseDSIUjMW4tKOOJXD2Z7", "Ja75eMPfNEu2gmMNMrA6", "IMMQ3U1D8CAOequczoeO", "aOtgKGua3vuGYyvCOzm8c8DJStBVo0w", "j", "V23k2coZlnHKKs"};
        A05();
    }

    public C0774Af(View r3, int r4, int r5, int r6) {
        this.A01 = EnumC1602d1.A05;
        this.A02 = r4;
        this.A05 = r3;
        this.A04 = r5;
        this.A03 = r6;
    }

    public static /* synthetic */ int A00(C0774Af r3) {
        return r3.A04;
    }

    public static /* synthetic */ ValueAnimator A01(C0774Af r3) {
        return r3.A00;
    }

    public static /* synthetic */ ValueAnimator A02(C0774Af r3, ValueAnimator r4) {
        r3.A00 = r4;
        return r4;
    }

    public static /* synthetic */ EnumC1602d1 A03(C0774Af r3, EnumC1602d1 r4) {
        r3.A01 = r4;
        return r4;
    }

    private void A06(int r5, int r6) {
        if (r5 != this.A04) goto L7;
        EnumC1602d1 r3 = EnumC1602d1.A04;
    L5:
        this.A01 = r3;
        this.A00 = ObjectAnimator.ofInt((TextView) this.A05, A04(0, 9, 82), new int[]{r5, r6});
        this.A00.setEvaluator(new ArgbEvaluator());
        this.A00.setDuration(this.A02);
        this.A00.addListener(new C1577cc(this, r5, r6));
        this.A00.start();
        return;
    L7:
        r3 = EnumC1602d1.A06;
        goto L5
    }

    private void A07(int r5, int r6, boolean r7) {
        if (r7 == false) goto L5;
        A06(r5, r6);
        return;
    L5:
        View r3 = this.A05;
        if (A07[4].length() != 20) goto L8;
        String[] r4 = A07;
        r4[7] = "Y4rCa4lywlEdVv";
        r4[0] = "Hdg5N";
        ((TextView) r3).setTextColor(r6);
        if (r6 != this.A03) goto L13;
        EnumC1602d1 r8 = EnumC1602d1.A03;
    L12:
        this.A01 = r8;
        return;
    L13:
        r8 = EnumC1602d1.A05;
        goto L12
    L8:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A08(C0774Af r3, int r4, int r5, boolean r6) {
        r3.A07(r4, r5, r6);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final void A4b(boolean r3, boolean r4) {
        if (r4 == false) goto L9;
        int endColor = this.A03;
    L4:
        if (r4 == false) goto L8;
        int startColor = this.A04;
    L6:
        A07(endColor, startColor, r3);
        return;
    L8:
        startColor = this.A03;
        goto L6
    L9:
        endColor = this.A04;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final EnumC1602d1 A9o() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final void cancel() {
        if (this.A00 == null) goto L10;
        ValueAnimator r3 = this.A00;
        String[] r4 = A07;
        String r5 = r4[3];
        String r6 = r4[5];
        if (r5.length() == r6.length()) goto L9;
        String[] r7 = A07;
        r7[2] = "4bA6cNhsQyVGqx9OGleE21BqHw5dL3ST";
        r7[1] = "bAys7NO5fzoEXQ5S2GczLuZ6TdGfB58U";
        r3.cancel();
        return;
    L9:
        throw new RuntimeException();
    }
}
