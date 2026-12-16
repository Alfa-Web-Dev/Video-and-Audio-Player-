package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2p, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C05952p {
    public static byte[] A01;
    public static String[] A02;
    public static final C05962q A03 = null;
    public static final C05952p A04 = null;
    public InterfaceC05972r A00;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 103);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        byte[] r3 = {2, 4, 21, 10, 16, 15, -28, 13, 2, 20, 20, -32, -45, -49, -31, -38, -39, -45, -40, -34, -82, -53, -34, -53, 58, 45, 41, 59, 52, 51, 45, 50, 56, 23, 50, 37, 52, 55, 44, 51, 56};
        if (A02[3].charAt(27) == 'R') goto L7;
        String[] r4 = A02;
        r4[0] = "90aU";
        r4[2] = "S2gr0ED";
        A01 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"oXhU", "2NKLQppK6LY5l6761wYVAGbbtbGHLwSm", "ftUAjZ2", "Q21JUVSb6SxPvdvGI47r2QvfcJAOIHdA", "CurmlnGBAmF4RQgKi2ZJhMvX04gq5T8o", "KfW7bKi08M5ihdN4HJFCLHteWWFiXtaE", "4teMvtUqkx", "old95Z3qR7QpwJIFOOjqq1TsnmCFJzPv"};
        A03();
        A03 = new C05962q(null);
        A04 = new C05952p();
    }

    public C05952p() {
        this.A00 = new AnonymousClass16();
    }

    @JvmStatic
    public static final C05952p A00() {
        return A03.A00();
    }

    public static final /* synthetic */ C05952p A01() {
        return A04;
    }

    public final int A04(Class<?> r4, C05902k<?, ?> r5, C2Y r6) {
        C1g.A09(r4, A02(0, 11, 58));
        C1g.A09(r5, A02(11, 13, 3));
        C1g.A09(r6, A02(24, 17, 93));
        return this.A00.ALQ(r4, r5, r6);
    }
}
