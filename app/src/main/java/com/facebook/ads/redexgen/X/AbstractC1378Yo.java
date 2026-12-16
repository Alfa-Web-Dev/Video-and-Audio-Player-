package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1378Yo {
    public static byte[] A04;
    public C1372Yi A00;
    public final int A01;
    public final QB A02;
    public final InterfaceC1377Yn A03;

    static {
        A05();
    }

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A04 = new byte[]{51, 20, 12, 27, 22, 19, 30, 90, 25, 27, 9, 31};
    }

    public AbstractC1378Yo(InterfaceC1373Yj r17, InterfaceC1377Yn r18, long r19, long r21, long r23, long r25, long r27, long r29, int r31) {
        this.A03 = r18;
        this.A01 = r31;
        this.A02 = new QB(r17, r19, r21, r23, r25, r27, r29);
    }

    private final int A02(Q3 r4, long r5, ZH r7) {
        if (r5 != r4.A9Q()) goto L6;
        return 0;
    L6:
        r7.A00 = r5;
        return 1;
    }

    private final C1372Yi A03(long r18) {
        return new C1372Yi(r18, this.A02.A05(r18), QB.A00(this.A02), QB.A01(this.A02), QB.A02(this.A02), QB.A03(this.A02), QB.A04(this.A02));
    }

    private final void A06(boolean r3, long r4) {
        this.A00 = null;
        this.A03.AH0();
    }

    private final boolean A07(Q3 r4, long r5) throws IOException {
        long r6 = r5 - r4.A9Q();
        if (r6 >= 0) goto L5;
        return false;
    L5:
        if (r6 > 262144) goto L10;
        r4.ALM((int) r6);
        return true;
    L10:
        return false;
    }

    public final int A08(Q3 r12, ZH r13) throws IOException {
    L2:
        C1372Yi r6 = (C1372Yi) AbstractC1062Ln.A02(this.A00);
        long r3 = C1372Yi.A07(r6);
        long r9 = C1372Yi.A08(r6);
        long r4 = C1372Yi.A09(r6);
        if ((r9 - r3) <= this.A01) goto L4;
        if (A07(r12, r4) == false) goto L9;
        r12.AK4();
        C1375Yl r5 = this.A03.AKF(r12, C1372Yi.A0A(r6));
        switch(C1375Yl.A00(r5)) {
            case -3: goto L18;
            case -2: goto L15;
            case -1: goto L14;
            case 0: goto L16;
            default: goto L13;
        };
    L13:
        throw new IllegalStateException(A04(0, 12, 4));
    L15:
        C1372Yi.A0F(r6, C1375Yl.A01(r5), C1375Yl.A02(r5));
        goto L2
    L16:
        A07(r12, C1375Yl.A02(r5));
        long floorPosition = C1375Yl.A02(r5);
        A06(true, floorPosition);
        return A02(r12, C1375Yl.A02(r5), r13);
    L18:
        A06(false, r4);
        return A02(r12, r4, r13);
    L14:
        C1372Yi.A0E(r6, C1375Yl.A01(r5), C1375Yl.A02(r5));
        goto L2
    L9:
        return A02(r12, r4, r13);
    L4:
        A06(false, r3);
        return A02(r12, r3, r13);
    }

    public final QB A09() {
        return this.A02;
    }

    public final void A0A(long r4) {
        if (this.A00 != null) goto L5;
    L7:
        this.A00 = A03(r4);
        return;
    L5:
        if (C1372Yi.A06(this.A00) != r4) goto L7;
    }

    public final boolean A0B() {
        if (this.A00 == null) goto L6;
        return true;
    L6:
        return false;
    }
}
