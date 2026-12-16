package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1588cn {
    public static String[] A0G;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public ZD A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    static {
        A0G = new String[]{"mSp46DkNS7xEieh80guIVZ7sV0u6dUAQ", "jM0yQybpe894JheaHPvFn5cJza04zohE", "", "bSsBFtY", "M8pMGZ09aZYxchNo783hWobFpgLIdHMK", "A0mAX90nsuNPH77wughJrz", "WI1cxDDLVLb2xGeJGvHcPzEs5ecrjg", "tGE7EVjUdUYBWvzFrFzlVRVKRQR3AbPb"};
    }

    public C1588cn() {
    }

    public /* synthetic */ C1588cn(C1587cm r3) {
        this();
    }

    private boolean A00(C1588cn r10) {
        if (this.A0F == true) goto L6;
        return false;
    L6:
        if (r10.A0F == true) goto L8;
        return true;
    L8:
        ZD r7 = (ZD) AbstractC1062Ln.A02(this.A09);
        ZD spsData = r10.A09;
        Object r6 = AbstractC1062Ln.A02(spsData);
        String[] r3 = A0G;
        String r4 = r3[1];
        String r5 = r3[4];
        if (r4.charAt(2) == r5.charAt(2)) goto L45;
        A0G[5] = "bGJAjg0UvOScJSqMR9DvUo";
        ZD r8 = (ZD) r6;
        if (this.A03 == r10.A03) goto L13;
    L61:
        return true;
    L13:
        if (this.A07 != r10.A07) goto L61;
        if (this.A0C != r10.A0C) goto L61;
        boolean r9 = this.A0B;
        String[] r11 = A0G;
        String r12 = r11[0];
        String r13 = r11[7];
        if (r12.charAt(6) == r13.charAt(6)) goto L45;
        String[] r14 = A0G;
        r14[1] = "zGEPkm82U6lR0kw5WoQ7H3xaccmIbkhA";
        r14[4] = "4JbuyaC1gPd3JLtMI6JEWMBAkIJpwsD4";
        if (r9 == false) goto L25;
        if (r10.A0B == false) goto L25;
        if (this.A0A != r10.A0A) goto L61;
    L25:
        if (this.A05 == r10.A05) goto L31;
        if (this.A05 == 0) goto L61;
        if (r10.A05 == 0) goto L61;
    L31:
        if (r7.A07 != 0) goto L41;
        if (r8.A07 != 0) goto L41;
        if (this.A06 != r10.A06) goto L61;
        int r15 = this.A02;
        int r16 = r10.A02;
        if (A0G[5].length() == 22) goto L46;
        String[] r17 = A0G;
        r17[3] = "Q766Uv7";
        r17[6] = "ztPZD3stfobM0bmO5EwadwoSm8Fg2U";
        if (r15 != r16) goto L61;
    L46:
        String[] r18 = A0G;
        r18[3] = "W4k1Osa";
        r18[6] = "QypJscKKJMpe4voXGbPnWtiIDDGnzd";
        if (r15 != r16) goto L61;
    L41:
        if (r7.A07 != 1) goto L56;
        int r19 = r8.A07;
        if (A0G[2].length() != 0) goto L45;
        String[] r20 = A0G;
        r20[1] = "pS0mPIqdKKk4Q0GOMo4PzG9chz9ShoRz";
        r20[4] = "7VVn5WGA1uuRzbrikFXMARoWT01BdWhs";
        if (r19 != 1) goto L56;
        if (this.A00 != r10.A00) goto L61;
        if (this.A01 != r10.A01) goto L61;
    L56:
        if (this.A0E != r10.A0E) goto L61;
        if (this.A0E == true) goto L60;
        return false;
    L60:
        if (this.A04 != r10.A04) goto L61;
        return false;
    L45:
        throw new RuntimeException();
    }

    public static /* synthetic */ boolean A01(C1588cn r3, C1588cn r4) {
        return r3.A00(r4);
    }

    public final void A02() {
        this.A0D = false;
        this.A0F = false;
    }

    public final void A03(int r3) {
        this.A08 = r3;
        this.A0D = true;
    }

    public final void A04(ZD r3, int r4, int r5, int r6, int r7, boolean r8, boolean r9, boolean r10, boolean r11, int r12, int r13, int r14, int r15, int r16) {
        this.A09 = r3;
        this.A05 = r4;
        this.A08 = r5;
        this.A03 = r6;
        this.A07 = r7;
        this.A0C = r8;
        this.A0B = r9;
        this.A0A = r10;
        this.A0E = r11;
        this.A04 = r12;
        this.A06 = r13;
        this.A02 = r14;
        this.A00 = r15;
        this.A01 = r16;
        this.A0F = true;
        this.A0D = true;
    }

    public final boolean A05() {
        if (this.A0D == true) goto L5;
    L10:
        return false;
    L5:
        if (this.A08 != 7) goto L7;
    L8:
        return true;
    L7:
        if (this.A08 != 2) goto L10;
        goto L8
    }
}
