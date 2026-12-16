package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ys, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1382Ys {
    public static byte[] A03;
    public static String[] A04;
    public final int A00;
    public final int A01;
    public final String A02;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 12);
        if (A04[7].charAt(21) != 'm') goto L8;
        String[] r9 = A04;
        r9[5] = "dFWB2soWDPbDDNVpSYw8EbvcmaZh5iMl";
        r9[0] = "6qvQDYI8gJoFkmQKclqU8TmUGkIK5sJJ";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        A03 = new byte[]{-75, 107, 109, -95, -74, -93, 115, -126, -108, -122, -125, -76, -79, -62, 125};
    }

    static {
        A04 = new String[]{"7VvaHwX3tfphwfCLWQfrQKIRAGdyloOa", "8J30auRI6e038TEwYpLi3vH7bvlxUiQ6", "hSwdMRFRGycphylBAB70n5Da", "mznulLX5Ll5NodqEsyQUwgMWUzAXgmUY", "cmJhU1MVkapOcnBOb7oIhNV01KwpAY2D", "s5j3KKDYzXZlMJmqYI2ZAxCcnpSFLDi0", "BZcBgqNXmD5jA968wQAMFNVVLX5zvNJl", "HgNUdEvTYIarvHFndhWfWmSF8F1sTAhB"};
        A02();
    }

    public C1382Ys(int r3, int r4, String r5) {
        this.A01 = r3;
        this.A00 = r4;
        this.A02 = r5;
    }

    public static C1382Ys A00(C1084Mk r5) {
        r5.A0g(2);
        int profileData = r5.A0I();
        int r4 = profileData >> 1;
        int r3 = ((profileData & 1) << 5) | ((r5.A0I() >> 3) & 31);
        if (r4 == 4) goto L7;
        if (r4 == 5) goto L7;
        if (r4 == 7) goto L7;
        if (r4 != 8) goto L17;
        String r6 = A01(11, 4, 64);
    L8:
        StringBuilder r7 = new StringBuilder().append(r6);
        String r8 = A01(1, 2, 49);
        StringBuilder r9 = r7.append(r8).append(r4);
        if (r3 < 10) goto L11;
        r8 = A01(0, 1, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
    L11:
        return new C1382Ys(r4, r3, r9.append(r8).append(r3).toString());
    L17:
        if (r4 != 9) goto L19;
        r6 = A01(3, 4, 52);
        goto L8
    L19:
        return null;
    L7:
        r6 = A01(7, 4, 18);
        goto L8
    }
}
