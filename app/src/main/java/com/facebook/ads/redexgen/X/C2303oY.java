package com.facebook.ads.redexgen.X;

import android.content.Context;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2303oY {
    public static byte[] A00;
    public static final C2303oY A01 = null;

    static {
        A02();
        A01 = new C2303oY();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 36);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{-30, -14, -17, -9, -13, -27, -14, -44, -7, -16, -27, -70, -58, -59, -53, -68, -49, -53};
    }

    public C2303oY() {
    }

    @JvmStatic
    public static final EnumC2301oW A00(EnumC2305oa r3, Context r4) {
        C1g.A09(r3, A01(0, 11, 92));
        C1g.A09(r4, A01(11, 7, 51));
        switch(C2302oX.A00[r3.ordinal()]) {
            case 1: goto L16;
            case 2: goto L12;
            case 3: goto L8;
            case 4: goto L17;
            default: goto L5;
        };
    L5:
        throw new AnonymousClass27();
    L17:
        return EnumC2301oW.A05;
    L8:
        if (A03(r4) == false) goto L19;
        return EnumC2301oW.A03;
    L19:
        return EnumC2301oW.A04;
    L12:
        if (A03(r4) == false) goto L21;
        return EnumC2301oW.A03;
    L21:
        return EnumC2301oW.A05;
    L16:
        return EnumC2301oW.A04;
    }

    @JvmStatic
    public static final boolean A03(Context r3) {
        C1g.A09(r3, A01(11, 7, 51));
        if (IO.A00(r3) != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
