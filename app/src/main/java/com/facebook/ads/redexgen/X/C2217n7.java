package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.n7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2217n7 {
    public static String[] A04;
    public EnumC2213n3 A00;
    public EnumC2214n4 A01;
    public EnumC2215n5 A02;
    public EnumC2216n6 A03;

    static {
        A04 = new String[]{"VLi8WrXKJp9LAfXNm4uZETrUUakGZ0WJ", "E0EVlIE69utJBkpy2DAhge3Hway87PLR", "qesF58zlzdTn3lZrcRPwRcXAd51VIYsw", "DEhD", "3RGnWFLj1o7mNylLhDHkdliNsrvaqEmP", "q3CsqlllThy2l0WXj26QCfAwDyJHO8xz", "YGqlmSv0HhFp83FTVTLuq2K4C5WSoxDU", "sGX8UiLG8Isc3yhet7ELjp1Y4Ecy5PZh"};
    }

    public C2217n7() {
        this.A01 = EnumC2214n4.A02;
        this.A02 = EnumC2215n5.A07;
        this.A03 = EnumC2216n6.A02;
        this.A00 = EnumC2213n3.A02;
    }

    public final void A00() {
        this.A00 = EnumC2213n3.A03;
    }

    public final void A01() {
        this.A02 = EnumC2215n5.A05;
    }

    public final void A02() {
        this.A02 = EnumC2215n5.A06;
    }

    public final void A03() {
        this.A03 = EnumC2216n6.A03;
    }

    public final boolean A04() {
        if (this.A02 != EnumC2215n5.A07) goto L5;
    L12:
        return true;
    L5:
        if (this.A02 == EnumC2215n5.A03) goto L12;
        EnumC2215n5 r3 = this.A02;
        if (A04[4].charAt(28) != 'q') goto L9;
        String[] r4 = A04;
        r4[7] = "MUDNUnKN31103IrO48BPEmRZSZgb6Srw";
        r4[2] = "6QfhYTpMJgBL3pE6aQQCkQeTlukRlAkO";
        if (r3 == EnumC2215n5.A06) goto L12;
        return false;
    L9:
        throw new RuntimeException();
    }

    public final boolean A05() {
        if (this.A02 != EnumC2215n5.A07) goto L5;
    L6:
        return true;
    L5:
        if (this.A02 == EnumC2215n5.A03) goto L6;
        return false;
    }

    public final boolean A06() {
        if (this.A03 != EnumC2216n6.A03) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A07() {
        if (this.A00 != EnumC2213n3.A03) goto L6;
        return true;
    L6:
        return false;
    }
}
