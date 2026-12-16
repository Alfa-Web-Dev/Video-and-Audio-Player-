package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0801Bg extends AbstractRunnableC2321oq {
    public static String[] A04;
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C0798Bd A02;
    public final /* synthetic */ EnumC1531bs A03;

    static {
        A04 = new String[]{"pUIboC8CwdUMtM1tPR8iEtPz8p", "ladzvmq", "gZiIZXhhpFNWaRiPv", "vQtAVDGFp8M", "7j30UYRlUEXcM4Kd2wK", "XchzO9Mtzl1GyvdPdWlZd1J0iwZmFx3H", "VTwPVxpRcW0", "YPnzN72MuP4y3lnuBhqZ0NoSyY"};
    }

    public C0801Bg(C0798Bd r3, EnumC1531bs r4, int r5, int r6) {
        this.A02 = r3;
        this.A03 = r4;
        this.A00 = r5;
        this.A01 = r6;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        if (this.A03 != EnumC1531bs.A07) goto L7;
        C0798Bd.A0Q(this.A02, EnumC2233nN.A1C);
        C0798Bd.A09(this.A02).A0F().A46();
        C0798Bd.A0A(this.A02).A02(C0798Bd.A0E());
        return;
    L7:
        if (this.A03 != EnumC1531bs.A03) goto L9;
        C0798Bd.A0Q(this.A02, EnumC2233nN.A17);
        C0798Bd.A0W(this.A02, true);
        C0798Bd.A0A(this.A02).A02(C0798Bd.A0C());
        C0798Bd.A0P(this.A02, this.A00);
        return;
    L9:
        EnumC1531bs r6 = this.A03;
        EnumC1531bs r5 = EnumC1531bs.A06;
        String[] r3 = A04;
        String r4 = r3[0];
        String r7 = r3[7];
        if (r4.length() != r7.length()) goto L12;
        A04[5] = "Wlqb3PCyph61UkVVxo7ng7VZa1hYfmo4";
        if (r6 != r5) goto L17;
        C0798Bd.A0Q(this.A02, EnumC2233nN.A16);
        C0798Bd.A09(this.A02).A0F().A3y();
        C0798Bd.A0W(this.A02, true);
        C0798Bd.A08(this.A02).removeCallbacksAndMessages(null);
        C0798Bd.A0A(this.A02).A02(new C5X(this.A01, this.A01));
        C0798Bd.A0P(this.A02, this.A01);
        return;
    L17:
        if (this.A03 != EnumC1531bs.A0A) goto L23;
        if (C2205mv.A1z(C0798Bd.A09(this.A02)) == false) goto L21;
        C0798Bd.A09(this.A02).A0B().AHn();
    L21:
        C0798Bd.A0Q(this.A02, EnumC2233nN.A1A);
        C0798Bd.A09(this.A02).A0F().A4G();
        C0798Bd.A0A(this.A02).A02(C0798Bd.A0D());
        C0798Bd.A08(this.A02).removeCallbacksAndMessages(null);
        C0798Bd.A0O(this.A02);
        return;
    L23:
        if (this.A03 != EnumC1531bs.A05) goto L26;
        C0798Bd.A0Q(this.A02, EnumC2233nN.A19);
        C0798Bd.A09(this.A02).A0F().A42();
        C2173mP r8 = C0798Bd.A0A(this.A02);
        final int r9 = this.A00;
        r8.A02(new C5V(r9));
        C0798Bd.A08(this.A02).removeCallbacksAndMessages(null);
        C0798Bd.A0P(this.A02, this.A00);
        return;
    L26:
        if (this.A03 != EnumC1531bs.A04) goto L29;
        C0798Bd.A0Q(this.A02, EnumC2233nN.A18);
        C0798Bd.A09(this.A02).A0F().A3z();
        C0798Bd.A0A(this.A02).A02(C0798Bd.A0G());
        C0798Bd.A08(this.A02).removeCallbacksAndMessages(null);
        return;
    L29:
        if (this.A03 != EnumC1531bs.A09) goto L36;
        C0798Bd.A0Q(this.A02, EnumC2233nN.A16);
        C0798Bd.A09(this.A02).A0F().A4B();
        C0798Bd.A0W(this.A02, true);
        C0798Bd.A08(this.A02).removeCallbacksAndMessages(null);
        C0798Bd.A0A(this.A02).A02(new C5X(this.A00, this.A01));
        C0798Bd.A0P(this.A02, this.A00);
        return;
    L36:
        return;
    L12:
        throw new RuntimeException();
    }
}
