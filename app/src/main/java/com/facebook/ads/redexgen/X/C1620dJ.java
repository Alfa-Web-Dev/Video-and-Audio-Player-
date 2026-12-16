package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1620dJ {
    public static byte[] A0B;
    public int A00;
    public int A01;
    public Integer A02;
    public String A03;
    public String A04;
    public boolean A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_TUNNEL_CONNECTION_FAILED);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A0B = new byte[]{4, -3, -6, -3, -2, 6, -3};
    }

    public C1620dJ(C1620dJ r4) {
        this.A04 = A00(0, 0, 45);
        this.A01 = -1;
        this.A00 = -1;
        this.A09 = r4.A09;
        this.A08 = r4.A08;
        this.A06 = r4.A06;
        this.A07 = r4.A07;
        this.A02 = r4.A02;
        this.A03 = r4.A03;
        this.A0A = r4.A0A;
    }

    public C1620dJ(String r4) {
        this.A04 = A00(0, 0, 45);
        this.A01 = -1;
        this.A00 = -1;
        this.A09 = r4;
        String r3 = A00(0, 7, 32);
        this.A08 = r3;
        this.A06 = r3;
        this.A07 = r3;
        this.A02 = null;
        this.A03 = r3;
        this.A0A = false;
    }

    public C1620dJ(String r4, String r5, String r6, String r7, String r8, boolean r9) {
        this.A04 = A00(0, 0, 45);
        this.A01 = -1;
        this.A00 = -1;
        this.A09 = r4;
        this.A08 = r5;
        this.A06 = r6;
        this.A07 = r7;
        this.A02 = null;
        this.A03 = r8;
        this.A0A = r9;
    }
}
