package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class P0 {
    public static String[] A09;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final C1194Rc A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    static {
        A09 = new String[]{"MmCYZgBPri8bmVXa", "J3inhn0J44grqBzsgHfl", "luxmx", "aD89Cmw6ZMy3IRLE5Jpd1StHj7IjoKmQ", "vvXCP", "MmSeJsvfII2Tg6FOzoJQIYN", "VDoaGMZnHNSgWJ9xUvi1", "eI"};
    }

    @MetaExoPlayerCustomization
    public P0(C1194Rc r3, long r4, long r5, long r7, long r9, boolean r11, boolean r12) {
        this.A04 = r3;
        this.A03 = r4;
        this.A01 = r5;
        this.A02 = r7;
        this.A00 = r9;
        this.A07 = r11;
        this.A05 = r12;
        this.A06 = false;
        this.A08 = false;
    }

    @MetaExoPlayerCustomization
    public P0(C1194Rc r3, long r4, long r5, long r6, long r8, boolean r10, boolean r11, boolean r12, boolean r13) {
        this.A04 = r3;
        this.A03 = r4;
        this.A02 = r5;
        this.A01 = r6;
        this.A00 = r8;
        this.A06 = r10;
        this.A07 = r11;
        this.A08 = r12;
        this.A05 = r13;
    }

    public final P0 A00(long r17) {
        if (r17 != this.A03) goto L7;
        return this;
    L7:
        return new P0(this.A04, r17, this.A02, this.A01, this.A00, this.A06, this.A07, this.A08, this.A05);
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (A09[5].length() == 1) goto L38;
        String[] r3 = A09;
        r3[0] = "QgrbeDZix4AeaffD";
        r3[1] = "DNzUJYhBqjbejkLXkccI";
        if (r7 != null) goto L10;
    L11:
        return false;
    L10:
        if (getClass() != r7.getClass()) goto L11;
        P0 r8 = (P0) r7;
        if (this.A03 == r8.A03) goto L15;
    L36:
        return false;
    L15:
        if (this.A02 != r8.A02) goto L36;
        if (this.A01 != r8.A01) goto L36;
        if (this.A00 != r8.A00) goto L36;
        if (this.A06 != r8.A06) goto L36;
        if (this.A07 != r8.A07) goto L36;
        boolean r4 = this.A08;
        boolean r5 = r8.A08;
        if (A09[5].length() == 1) goto L33;
        String[] r6 = A09;
        r6[0] = "PW4PujGLkAdsS5e1";
        r6[1] = "uJZYz5auQLLxJuAPKnp5";
        if (r4 != r5) goto L36;
    L29:
        if (this.A05 != r8.A05) goto L36;
        if (N1.A1E(this.A04, r8.A04) == false) goto L36;
        return true;
    L33:
        String[] r9 = A09;
        r9[0] = "N0101jdjAMvBEvtR";
        r9[1] = "dSSvaMoaZvMqSLv8mM1N";
        if (r4 != r5) goto L36;
    L38:
        throw new RuntimeException();
    }

    public final int hashCode() {
        return (((((((((((((((((17 * 31) + this.A04.hashCode()) * 31) + ((int) this.A03)) * 31) + ((int) this.A02)) * 31) + ((int) this.A01)) * 31) + ((int) this.A00)) * 31) + (this.A06 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A08 ? 1 : 0)) * 31) + (this.A05 ? 1 : 0);
    }
}
