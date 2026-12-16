package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C5R extends BD {
    public static String[] A01;
    public final /* synthetic */ C0792Ax A00;

    static {
        A01 = new String[]{"VAJC8KkWwqBqP3YwPNPz0NB60U8Olmo", "sA7DIJGglYvgKomICt76UbdXzKEqRpve", "h2nKVi9zPVfn2wD9Ir4CKZM7YhywkQyu", "WKOc6Sdcu3c48zXF1aNVIMK0U72SoTEh", "nrQhJNm4TxNo77xZMvgmcdDyAmHqPcmt", "", "IHqZlhhRYbPSLzQbzg1xyxr9D04qbAtw", "CvsOMcHfi"};
    }

    public C5R(C0792Ax r3) {
        this.A00 = r3;
    }

    private final void A00(BE r5) {
        if (C0792Ax.A09(this.A00) == false) goto L8;
        if (C0792Ax.A08(this.A00) == false) goto L8;
        return;
    L8:
        if (C0792Ax.A07(this.A00) == false) goto L24;
        C0792Ax r3 = this.A00;
        if (A01[0].length() != 31) goto L12;
        String[] r4 = A01;
        r4[1] = "YbXbINP51Um1naXbvhIyq9xAwyGqqlhl";
        r4[4] = "VREvpJF2sJdVGNOELCpg29sYr4Eq09Rh";
        if (C0792Ax.A0A(r3) == false) goto L25;
        C0792Ax.A0D(this.A00, false);
        if (C0792Ax.A0C(this.A00, EnumC1602d1.A04) == false) goto L18;
    L19:
        C0792Ax.A0F(this.A00, false);
        C0792Ax.A01(this.A00).postDelayed(new C0794Az(this), C0792Ax.A00(this.A00));
        return;
    L18:
        if (C0792Ax.A0B(this.A00) == true) goto L19;
        if (C0792Ax.A0C(this.A00, EnumC1602d1.A03) == false) goto L26;
        C0792Ax.A04(this.A00);
        C0792Ax.A05(this.A00, true, true);
        return;
    L26:
        return;
    L25:
        return;
    L12:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2174mQ
    public final /* bridge */ /* synthetic */ void A03(C2172mO r3) {
        A00((BE) r3);
    }
}
