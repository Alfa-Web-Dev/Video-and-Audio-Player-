package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1m, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class C1m {
    public static byte[] A00;
    public static String[] A01;
    public static final C1n A02 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A01[4].charAt(30) != 'H') goto L6;
        String[] r9 = A01;
        r9[2] = "YTmcdunxXTwT2iEPkehpV1XLNN7SmG";
        r9[3] = "eAcqfnEjzd6ePOxNPsxZ0F6DBgHob8";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 43);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{-87, -99, -33, -34, -16, -30, -99, -15, -10, -19, -30, -99, -32, -23, -34, -16, -16, -23, -20, -34, -31, -30, -17, -73, -99, -106, -69, -64, -63, -82, -69, -80, -78, 109, -80, -71, -82, -64, -64, 109, -60, -82, -64, 109, -71, -68, -82, -79, -78, -79, 109, -77, -65, -68, -70, 109, -82, 109, -79, -74, -77, -77, -78, -65, -78, -69, -63, 109, -80, -71, -82, -64, -64, -71, -68, -82, -79, -78, -65, -121, 109};
    }

    static {
        A01 = new String[]{"2qZ2Uhl4Duex3OXSWOgWar3D39uFLHwz", "RSJb8TPdXS7CuPp4aEw2Cy927dbPE88o", "TKdDnRXfYNgDuKcrB0YYH0zJOev120", "acgw9mlAl1NAKeUnpOYCda2xWE5GN9", "22S7TO6w4Mh7NFYBixJec6TPED3PNrH6", "a7QfqQHQQaI5zWlXrOyTOp0EtNyThqSI", "ozoBwIBELwWrctslmOXn4gjwUsH4fTnQ", "h8UdMTTftvA"};
        A01();
        AbstractC05630o r3 = new C0W();
        A02 = r3;
        return;
    L6:
        e = move-exception;
        ClassLoader r6 = r3.getClass().getClassLoader();
        ClassLoader r5 = C1n.class.getClassLoader();
        if (C1g.A0C(r6, r5) == false) goto L10;
        throw e;
    L10:
        throw new ClassNotFoundException(A00(25, 56, 34) + r6 + A00(0, 25, 82) + r5, e);
    }
}
