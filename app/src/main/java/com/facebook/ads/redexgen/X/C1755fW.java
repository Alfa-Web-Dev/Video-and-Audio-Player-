package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1755fW implements Serializable {
    public static byte[] A04 = null;
    public static String[] A05 = null;
    public static final long serialVersionUID = 351643298236575729L;
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 77);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A04 = new byte[]{121, -7, -31, -13, -16, -16, -29, -20, -31, -9, -5, -23, -33, -29, -49, -36, -30, -41, -30, -25, -21};
    }

    static {
        A05 = new String[]{"fMgCBjwnSPLlGmCQgsSLupdT7pqDzyp4", "yUS8gRlB2MWxUDhPAJrAYtkWaSt8qz4B", "dBasyOwTmlOZTCbIWWmvB1g7E", "RqaXhgYUvoqEq", "F0nm8JPdbdm", "Y401XUNRFDrr9SfWxNZZjZ9oz", "LA5HjnpgcUFB3", "MK9sfwjFqBk"};
        A02();
    }

    public C1755fW(C1754fV r3) {
        this.A02 = C1754fV.A00(r3);
        this.A03 = C1754fV.A01(r3);
        this.A00 = C1754fV.A02(r3);
        this.A01 = C1754fV.A03(r3);
    }

    public /* synthetic */ C1755fW(C1754fV r3, C1753fU r4) {
        this(r3);
    }

    public static String A01(String r3, String r4, int r5) {
        String r6 = r3.replace(A00(1, 10, 49), r4);
        String r7 = A00(0, 0, 15);
        if (r5 <= 0) goto L5;
        StringBuilder r8 = new StringBuilder().append(r5);
        String updatedString = A00(0, 1, 12);
        r7 = r8.append(updatedString).toString();
    L5:
        String updatedString2 = A00(11, 10, 33);
        String r9 = r6.replace(updatedString2, r7);
        String updatedString3 = A05[7];
        if (updatedString3.length() == 29) goto L10;
        A05[4] = "HwfJGa76I4tQ";
        return r9;
    L10:
        throw new RuntimeException();
    }

    public final String A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A01;
    }

    public final String A05() {
        return this.A02;
    }

    public final String A06(String r3, int r4) {
        return A01(this.A03, r3, r4);
    }
}
