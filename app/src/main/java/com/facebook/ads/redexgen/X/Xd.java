package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class Xd {
    public static byte[] A05;
    public final long A00;
    public final long A01;
    public final C1345Xf A02;
    public final C1344Xe A03;
    public final String A04;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 45);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A05 = new byte[]{-26, -52, -34, -32, -26, -34, -25, -19, -58, -34, -19, -38, -35, -38, -19, -38, -99, -125, -92, -103, -109, -101, -107, -94, -124, -94, -111, -109, -101, -124, -87, -96, -107, -23, -48, -18, -35, -33, -25, -54, -35, -23, -31};
    }

    public Xd(String r4, long r5, long r7, C1344Xe r9, C1345Xf r10) {
        C1g.A09(r4, A00(33, 10, 79));
        C1g.A09(r9, A00(16, 17, 3));
        C1g.A09(r10, A00(0, 16, 76));
        this.A04 = r4;
        this.A01 = r5;
        this.A00 = r7;
        this.A03 = r9;
        this.A02 = r10;
    }
}
