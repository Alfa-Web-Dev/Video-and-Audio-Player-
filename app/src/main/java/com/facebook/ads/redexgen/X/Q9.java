package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Q9 implements ZK {
    public static byte[] A06;
    public final int A00;
    public final int[] A01;
    public final long[] A02;
    public final long[] A03;
    public final long[] A04;
    public final long A05;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 62);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A06 = new byte[]{-102, -48, -60, 8, 25, 22, 5, 24, 13, 19, 18, 23, -7, 23, -31, 119, 107, -70, -79, -79, -66, -80, -65, -66, -120, -115, -127, -44, -54, -37, -58, -44, -98, 112, 100, -72, -83, -79, -87, -103, -73, -127, -1, 36, 49, 42, 39, 5, 42, 32, 33, 52, -28, 40, 33, 42, 35, 48, 36, -7};
    }

    public Q9(int[] r5, long[] r6, long[] r7, long[] r8) {
        this.A01 = r5;
        this.A03 = r6;
        this.A02 = r7;
        this.A04 = r8;
        this.A00 = r5.length;
        if (this.A00 <= 0) goto L6;
        this.A05 = r7[this.A00 - 1] + r8[this.A00 - 1];
        return;
    L6:
        this.A05 = 0;
    }

    private final int A00(long r3) {
        return N1.A0L(this.A04, r3, true, true);
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r9) {
        int r7 = A00(r9);
        ZL r6 = new ZL(this.A04[r7], this.A03[r7]);
        if (r6.A01 >= r9) goto L7;
        int chunkIndex = this.A00;
        if (r7 == (chunkIndex - 1)) goto L7;
        int chunkIndex2 = r7 + 1;
        long r4 = this.A04[chunkIndex2];
        int chunkIndex3 = r7 + 1;
        ZL seekPoint = new ZL(r4, this.A03[chunkIndex3]);
        return new ZJ(r6, seekPoint);
    L7:
        return new ZJ(r6);
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        return true;
    }

    public final String toString() {
        return A01(42, 18, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE) + this.A00 + A01(25, 8, 35) + Arrays.toString(this.A01) + A01(15, 10, 13) + Arrays.toString(this.A03) + A01(33, 9, 6) + Arrays.toString(this.A04) + A01(1, 14, 102) + Arrays.toString(this.A02) + A01(0, 1, 51);
    }
}
