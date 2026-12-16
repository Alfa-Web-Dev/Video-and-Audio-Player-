package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1488bB {
    public static byte[] A05;
    public static String[] A06;
    public final int A00;
    public final ZN A01;
    public final String A02;
    public final boolean A03;
    public final byte[] A04;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A06[1].charAt(8) == 'R') goto L11;
        A06[5] = "x7aa6QcfJq1EkYVNe9ozivRcPlo0CTfd";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] ^ r6) ^ 104);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A05 = new byte[]{63, 54, 56, 89, 107, 107, 109, 117, 113, 118, 127, 56, 89, 93, 75, 53, 91, 76, 74, 56, 123, 106, 97, 104, 108, 119, 56, 117, 119, 124, 125, 54, 66, 100, 119, 117, 125, 83, 120, 117, 100, 111, 102, 98, 127, 121, 120, 84, 121, 110, 76, 119, 106, 108, 105, 105, 118, 107, 109, 124, 125, 57, 105, 107, 118, 109, 124, 122, 109, 112, 118, 119, 57, 106, 122, 113, 124, 116, 124, 57, 109, 96, 105, 124, 57, 62, 7, 6, 7, 85, 100, 101, 100, 116, 42, 44, 39, 42, 60, 58, 49, 44};
    }

    static {
        A06 = new String[]{"mmPErTj", "K9ExEazTZ3WFv6SCxncreKjwLXjXCyhb", "Q3fPujAXV", "AGUF", "Y2zUmeLwNLvMuBvxTcvoXmc", "rVtHJBkiJVUXSrbBDtFS9pwh6Ga5B6g8", "l1pzjmR", "KMLDpJ7cXvrz4OGxqZ4RWojRY2dvT9L"};
        A02();
    }

    public C1488bB(boolean r3, String r4, int r5, byte[] r6, int r7, int r8, byte[] r9) {
        boolean r10 = true;
        if (r5 != 0) goto L9;
        boolean r11 = true;
    L5:
        if (r9 != null) goto L8;
    L6:
        AbstractC1062Ln.A07(r10 ^ r11);
        this.A03 = r3;
        this.A02 = r4;
        this.A00 = r5;
        this.A04 = r9;
        this.A01 = new ZN(A00(r4), r6, r7, r8);
        return;
    L8:
        r10 = false;
        goto L6
    L9:
        r11 = false;
        goto L5
    }

    public static int A00(String r5) {
        if (r5 != null) goto L6;
        return 1;
    L6:
        switch(r5.hashCode()) {
            case 3046605: goto L21;
            case 3046671: goto L18;
            case 3049879: goto L15;
            case 3049895: goto L12;
            default: goto L7;
        };
    L7:
        byte r3 = -1;
    L8:
        switch(r3) {
            case 0: goto L24;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L23;
            default: goto L9;
        };
    L9:
        MV.A07(A01(32, 18, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE), A01(50, 36, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) + r5 + A01(0, 32, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE));
        return 1;
    L23:
        return 2;
    L24:
        return 1;
    L12:
        if (r5.equals(A01(98, 4, 55)) == false) goto L7;
        r3 = 1;
        goto L8
    L15:
        if (r5.equals(A01(94, 4, 33)) == false) goto L7;
        r3 = 0;
        goto L8
    L18:
        if (r5.equals(A01(90, 4, 111)) == false) goto L7;
        r3 = 3;
        goto L8
    L21:
        if (r5.equals(A01(86, 4, 12)) == false) goto L7;
        r3 = 2;
        goto L8
    }
}
