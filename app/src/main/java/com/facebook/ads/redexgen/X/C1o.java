package com.facebook.ads.redexgen.X;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1o, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1o {
    public static byte[] A00;
    public static final Method A01 = null;
    public static final Method A02 = null;
    public static final C1o A03 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 85);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-26, -23, -23, -40, -6, -11, -11, -9, -22, -8, -8, -22, -23, -10, -12, 3, -33, -16, 1, -16, -4, -12, 3, -12, 1, -29, 8, -1, -12, 2, -73, -67, -67, -67, -72, 37, 35, 50, 17, 51, 46, 46, 48, 35, 49, 49, 35, 34};
    }

    static {
        A01();
        A03 = new C1o();
        Method[] r7 = Throwable.class.getMethods();
        C1g.A06(r7);
        int r5 = r7.length;
        int r6 = 0;
        int r4 = 0;
    L3:
        Method r10 = null;
        if (r4 >= r5) goto L21;
        Method r9 = r7[r4];
        if (C1g.A0C(r9.getName(), A00(0, 13, 48)) == false) goto L20;
        Class<?>[] r3 = r9.getParameterTypes();
        C1g.A08(r3, A00(13, 22, 58));
        if (C1g.A0C(C0N.A00(r3), Throwable.class) == false) goto L20;
        boolean r8 = true;
    L10:
        if (r8 == true) goto L11;
        r4 = r4 + 1;
    L11:
        A01 = r9;
        int r11 = r7.length;
    L12:
        if (r6 >= r11) goto L16;
        Method r12 = r7[r6];
        if (C1g.A0C(r12.getName(), A00(35, 13, 105)) == true) goto L15;
        r6 = r6 + 1;
        goto L12
    L15:
        r10 = r12;
    L16:
        A02 = r10;
        return;
    L20:
        r8 = false;
        goto L10
    L21:
        r9 = null;
        goto L11
    }

    public C1o() {
    }
}
