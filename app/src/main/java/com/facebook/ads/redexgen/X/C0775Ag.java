package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0775Ag implements InterfaceC1598cx {
    public static String[] A05;
    public ViewPropertyAnimator A00;
    public EnumC1602d1 A01;
    public final int A02;
    public final View A03;
    public final boolean A04;

    static {
        A05 = new String[]{"hBpWhHnhmL5X5T638nUqTTajkmWXq0Jo", "NpDFSQumXtRd9HWL09JYgYkJkV27cWXf", "AxBlHN1IgfTmgBmsQuewVQ8cZkGbRxm7", "auJ8KOWij5XUc2OVh7MwLzJgAA213fGo", "l76sAXRLIUx67IYksgmFi2YoLkAbbgnJ", "1g5g87wiu8KgxwL4MK6lukjj0pQl5xRt", "P6OmLQzTnVk1JPGEjhdY9fnbkCpMcnWe", "QfRSCgXdOTNJYzcBVbNAL0t7GjPIPusf"};
    }

    public C0775Ag(View r3, int r4, boolean r5) {
        this.A01 = EnumC1602d1.A05;
        this.A02 = r4;
        this.A03 = r3;
        this.A04 = r5;
    }

    public static /* synthetic */ View A00(C0775Ag r3) {
        return r3.A03;
    }

    public static /* synthetic */ ViewPropertyAnimator A01(C0775Ag r3) {
        return r3.A00;
    }

    public static /* synthetic */ ViewPropertyAnimator A02(C0775Ag r3, ViewPropertyAnimator r4) {
        r3.A00 = r4;
        return r4;
    }

    public static /* synthetic */ EnumC1602d1 A03(C0775Ag r3, EnumC1602d1 r4) {
        r3.A01 = r4;
        return r4;
    }

    private void A04(boolean r5) {
        this.A01 = EnumC1602d1.A04;
        if (this.A04 == false) goto L5;
        AbstractC2428qc.A0M(this.A03);
    L5:
        String[] r3 = A05;
        if (r3[4].charAt(27) != r3[2].charAt(27)) goto L8;
        A05[0] = "iTCONHrR5nymrEIlx0VHUpGctJrwflIU";
        if (r5 == false) goto L13;
        this.A00 = this.A03.animate().alpha(1.0f).setDuration(this.A02).setListener(new C1579ce(this));
        return;
    L13:
        this.A03.setAlpha(1.0f);
        this.A01 = EnumC1602d1.A03;
        return;
    L8:
        throw new RuntimeException();
    }

    private void A05(boolean r6) {
        this.A01 = EnumC1602d1.A06;
        if (r6 == false) goto L6;
        this.A00 = this.A03.animate().alpha(0.0f).setDuration(this.A02).setListener(new C1578cd(this));
        return;
    L6:
        View r3 = this.A03;
        if (A05[3].charAt(11) != 'U') goto L9;
        A05[1] = "Va1KnH22vapH99C3A8HUoUYkLtllReKa";
        r3.setAlpha(0.0f);
        this.A01 = EnumC1602d1.A05;
        return;
    L9:
        throw new RuntimeException();
    }

    public static /* synthetic */ boolean A06(C0775Ag r3) {
        return r3.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final void A4b(boolean r3, boolean r4) {
        if (r4 == false) goto L5;
        A05(r3);
        return;
    L5:
        A04(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final EnumC1602d1 A9o() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1598cx
    public final void cancel() {
        this.A03.clearAnimation();
        if (this.A00 == null) goto L6;
        this.A00.cancel();
        return;
    }
}
