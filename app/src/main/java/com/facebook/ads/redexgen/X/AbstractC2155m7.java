package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.m7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2155m7 {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] ^ r6) ^ 31;
        if (A01[0].charAt(17) == 'S') goto L9;
        A01[0] = "5vWxIODTobtAshUzPXWGHOLgD2JZewLd";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A04() {
        A00 = new byte[]{105, 105, 100, 120, 116, 117, 125, 114, 124, 100, 111, 104, 100, 118, 104, 46, 46, 35, 47, 57, 46, 42, 53, 63, 57, 35, 57, 36, 40, 46, 61, 47, 38, 38, 43, 39, 49, 38, 34, 61, 55, 49, 43, 39, 48, 63, 43, 34, 49, 38, 39, 61, 59, 58};
    }

    static {
        A01 = new String[]{"y8PCDKtn8ucpWGHfqNdB7sz1AvxWDZl3", "5Uq5Tef01e5KR7nT6LwcHl3Vg4tg40ar", "x9FTdDf00FrCnddkCjcdWeA", "gJiYN9ifTBNONuuvPUf8ziVgoR00vK3d", "v3Miu0NURb4uLk241XhX4ihrJ8pIqCRx", "uSiAXhU6isZ", "cMhUI2Br8Brps1bGyIGx9oWkH3OZduaS", "WInOHqHvpegDLpa6TzR108vL1QbKC1c7"};
        A04();
    }

    public static String A01(C0951Hb r3) {
        return AbstractC2299oU.A00(r3).getString(A00(0, 15, 36), null);
    }

    public static String A02(C0951Hb r3) {
        return AbstractC2299oU.A00(r3).getString(A00(15, 17, 99), null);
    }

    public static String A03(C0951Hb r3) {
        return AbstractC2299oU.A00(r3).getString(A00(32, 22, 107), null);
    }

    public static void A05(C0951Hb r3) {
        AbstractC2299oU.A00(r3).edit().remove(A00(32, 22, 107)).apply();
    }

    public static void A06(C0951Hb r3, String r4, String r5) {
        SharedPreferences.Editor r6 = AbstractC2299oU.A00(r3).edit().putString(A00(32, 22, 107), r4).putString(A00(15, 17, 99), r5);
        String r7 = C2418qS.A07(C2418qS.A00());
        r6.putString(A00(0, 15, 36), r7).apply();
    }
}
