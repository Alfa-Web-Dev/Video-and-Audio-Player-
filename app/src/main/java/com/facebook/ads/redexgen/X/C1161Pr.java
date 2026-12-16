package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1161Pr implements InterfaceC1377Yn {
    public static String[] A03;
    public final int A00;
    public final Z0 A01;
    public final Z5 A02;

    @Override // com.facebook.ads.redexgen.X.InterfaceC1377Yn
    public final /* synthetic */ void AH0() {
    }

    static {
        A03 = new String[]{"sjQnemeNO9R2SECcRpxmOKWSIZfLS7dI", "4Ed386kkW3rglcLqK45Jt0XJN2BuLR2c", "D5702c5InYf5Mo2vMw", "aP70OAkvRoDZv9WaiRPclTIkjJytVSq7", "4LuIFhBBnDZahCkjnmwrnPjGnW6AaM77", "RFj0D6fgLIyzHM6HnK5g6VvijfYTZHKs", "tpVJZyHfmUEcos61Xa247nPAzfauWFcZ", "VFr8etVtjtWlxEuhq8PZ"};
    }

    public C1161Pr(Z5 r3, int r4) {
        this.A02 = r3;
        this.A00 = r4;
        this.A01 = new Z0();
    }

    public /* synthetic */ C1161Pr(Z5 r3, int r4, C1390Za r5) {
        this(r3, r4);
    }

    private long A00(Q3 r8) throws IOException {
    L3:
        if (r8.A9L() >= (r8.A90() - 6)) goto L7;
        if (Z1.A09(r8, this.A02, this.A00, this.A01) == true) goto L7;
        r8.A4X(1);
    L7:
        long r3 = r8.A9L();
        if (A03[7].length() == 29) goto L16;
        A03[1] = "R3jMm65znLUvFEyujrEO9mGbJnid0nxs";
        if (r3 < (r8.A90() - 6)) goto L14;
        r8.A4X((int) (r8.A90() - r8.A9L()));
        return this.A02.A09;
    L14:
        return this.A01.A00;
    L16:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1377Yn
    public final C1375Yl AKF(Q3 r12, long r13) throws IOException {
        long rightFrameFirstSampleNumber = r12.A9Q();
        long leftFrameFirstSampleNumber = A00(r12);
        long r9 = r12.A9L();
        r12.A4X(Math.max(6, this.A02.A06));
        long searchPosition = A00(r12);
        long leftFramePosition = r12.A9L();
        if (leftFrameFirstSampleNumber > r13) goto L9;
        if (searchPosition <= r13) goto L9;
        return C1375Yl.A03(r9);
    L9:
        if (searchPosition > r13) goto L13;
        return C1375Yl.A05(searchPosition, leftFramePosition);
    L13:
        return C1375Yl.A04(leftFrameFirstSampleNumber, rightFrameFirstSampleNumber);
    }
}
