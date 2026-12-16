package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1762fd {
    public static byte[] A05;
    public static String[] A06;
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = r3[r7] ^ r6;
        String[] r9 = A06;
        String r10 = r9[0];
        String r11 = r9[6];
        if (r10.charAt(12) == r11.charAt(12)) goto L9;
        A06[4] = "2BwOjGeAIaA5UB4Iq2CqRfmCfiRplru";
        r3[r7] = (byte) (r8 ^ 106);
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A01() {
        A05 = new byte[]{9, 5, 14, 15};
    }

    static {
        A06 = new String[]{"WwEcR3foVF3js5OXi966KpoMNMHGvjSS", "ge7oMN1QO2mRMl0JRtTl1XSjQjwoqYKQ", "YIR3bGiCxH5f33jIoUexVYgz4NrVh5Xf", "BCyQzpjG8WPrfI0IHDaxEdL7xHet3Qxf", "PYzT2RZAF6XfBXLCuiPxaN2JPy1l2W3", "CR22Lw3h6LYZLAvi8hVx6jgsxvd765Kh", "y4tdfXpdl7xlTAqkRxRINNgRPv0ZWJJ5", "gSSRcUzOmzaPmPK4y5QvxMUe0Q2"};
        A01();
    }

    public C1762fd(String r4, String r5, String r6, String r7, String r8) {
        C1g.A09(r4, A00(0, 4, 0));
        this.A02 = r4;
        this.A04 = r5;
        this.A03 = r6;
        this.A01 = r7;
        this.A00 = r8;
    }
}
