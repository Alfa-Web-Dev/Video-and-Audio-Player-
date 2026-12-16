package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1480b3 {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 26);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{-69, -34, -34, -45, -84, -33, -38, -40, -64, -33, -44, -41, -98, -73, -68, -66, -71, -71, -72, -69, -67, -82, -83, 105, -71, -68, -68, -79, 105, -65, -82, -69, -68, -78, -72, -73, -125, 105};
    }

    static {
        A01 = new String[]{"bWm4MdcTIwBOXnaA6gk00N", "2egpmu6QICmDaEoNAGV4KoEhrE", "VtNQfL8fGYouF2P2CY5m8Tg7KTaoXEyS", "IqrQCDQ5grOO7J3jMUqBT8WUSgZM", "ViQjihdRfJv4dSHacOdgHgP3pHJs", "AeQb7kz", "g7oQuvQq3H7nw7Ugglblr7aD13p3MdPF", "WiM2hEomy3K"};
        A03();
    }

    public static C1479b2 A00(byte[] r9) {
        C1084Mk r7 = new C1084Mk(r9);
        if (r7.A0A() >= 32) goto L5;
        return null;
    L5:
        r7.A0f(0);
        if (r7.A0C() == (r7.A07() + 4)) goto L9;
        return null;
    L9:
        if (r7.A0C() == 1886614376) goto L11;
        return null;
    L11:
        int dataSize = AbstractC1457ag.A03(r7.A0C());
        if (dataSize <= 1) goto L15;
        MV.A07(A01(0, 12, 81), A01(12, 26, 47) + dataSize);
        return null;
    L15:
        UUID r3 = new UUID(r7.A0P(), r7.A0P());
        if (dataSize != 1) goto L22;
        int atomType = r7.A0L() * 16;
        if (A01[4].length() != 28) goto L20;
        A01[4] = "8kunImGG1Wvt4Tl8nInnCvkZmBXs";
        r7.A0g(atomType);
        goto L22
    L20:
        throw new RuntimeException();
    L22:
        int atomSize = r7.A0L();
        if (atomSize == r7.A07()) goto L25;
        return null;
    L25:
        byte[] r4 = new byte[atomSize];
        r7.A0k(r4, 0, atomSize);
        return new C1479b2(r3, dataSize, r4);
    }

    public static UUID A02(byte[] r3) {
        C1479b2 parsedAtom = A00(r3);
        if (parsedAtom != null) goto L7;
        return null;
    L7:
        return C1479b2.A00(parsedAtom);
    }
}
