package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1458ah {
    public static byte[] A09;
    public int A00;
    public int A01;
    public long A02;
    public int A03;
    public int A04;
    public final int A05;
    public final C1084Mk A06;
    public final C1084Mk A07;
    public final boolean A08;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 112);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A09 = new byte[]{84, 87, 96, 97, 98, 77, 81, 86, 99, 92, 89, 14, 91, 99, 97, 98, 14, 80, 83, 14, 31};
    }

    public C1458ah(C1084Mk r5, C1084Mk r6, boolean r7) throws L9 {
        this.A07 = r5;
        this.A06 = r6;
        this.A08 = r7;
        r6.A0f(12);
        this.A05 = r6.A0L();
        r5.A0f(12);
        this.A04 = r5.A0L();
        boolean r3 = true;
        if (r5.A0C() != 1) goto L6;
    L4:
        AbstractC1387Yx.A01(r3, A00(0, 21, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE));
        this.A00 = -1;
        return;
    L6:
        r3 = false;
        goto L4
    }

    public final boolean A02() {
        int r3 = this.A00 + 1;
        this.A00 = r3;
        if (r3 != this.A05) goto L7;
        return false;
    L7:
        if (this.A08 == false) goto L17;
        long r4 = this.A06.A0R();
    L9:
        this.A02 = r4;
        if (this.A00 != this.A03) goto L15;
        this.A01 = this.A07.A0L();
        this.A07.A0g(4);
        int r5 = this.A04 - 1;
        this.A04 = r5;
        if (r5 <= 0) goto L16;
        int r6 = this.A07.A0L() - 1;
    L14:
        this.A03 = r6;
        goto L15
    L16:
        r6 = -1;
    L15:
        return true;
    L17:
        r4 = this.A06.A0Q();
        goto L9
    }
}
