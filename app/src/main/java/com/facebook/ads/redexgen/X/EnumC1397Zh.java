package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract enum EnumC1397Zh extends Enum<EnumC1397Zh> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC1397Zh[] A02 = null;
    public static final EnumC1397Zh A03 = null;
    public static final EnumC1397Zh A04 = null;
    public static final EnumC1397Zh A05 = null;
    public static final EnumC1397Zh A06 = null;
    public static final EnumC1397Zh A07 = null;
    public static final EnumC1397Zh A08 = null;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 4);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{-82, -33, -33, -50, -26, 110, -101, -101, -104, -111, -115, -102, -103, -60, -54, -73, -63, -70, 127, -92, -86, 101, 120, -128, 123, 121, -118, 123, -100, -102, -111, -106, -113, -99, -74, -77, -74, -73, -65, -74, 104, -68, -63, -72, -83, 104, -73, -82, 104, -78, -69, -73, -74, 104, -73, -86, -78, -83, -85, -68, 104, -77, -83, -63};
    }

    public abstract boolean A05(JSONArray r3, int r4);

    public abstract boolean A06(JSONArray r3, JSONArray r4, int r5);

    public abstract boolean A07(JSONObject r3, String r4);

    public abstract boolean A08(JSONObject r3, JSONObject r4, String r5);

    static {
        A01 = new String[]{"nA8fLeyOwVmNwvq6aIqKxCaagHA5eYr", "8Z3ODqLNUnEAqB2P3Amw9Ur1PSsugik5", "YRmdf", "zIg3Ob9eurpeZ06C2uEHUxbrUPW1iO5", "DwODnBhAs5I9lGAPLwBjllp42Gjp41Mv", "6IL6kP5nz", "IHg6IZuYXxuMxytmBHiV", "YXmTZGEBqQ8NuPQvZDB03"};
        A03();
        final String r3 = A02(0, 5, 105);
        final int r4 = 0;
        A03 = new AP(r3, r4);
        final String r5 = A02(5, 7, 40);
        final int r6 = 1;
        A04 = new AO(r5, r6);
        final String r7 = A02(12, 6, 81);
        final int r8 = 2;
        A05 = new AN(r7, r8);
        final String r9 = A02(18, 3, 50);
        final int r10 = 3;
        A06 = new AM(r9, r10);
        final String r11 = A02(21, 6, 18);
        final int r12 = 4;
        A07 = new AL(r11, r12);
        final String r13 = A02(27, 6, 36);
        final int r14 = 5;
        A08 = new AK(r13, r14);
        A02 = A04();
    }

    public EnumC1397Zh(String r3, int r4) {
        super(r3, r4);
    }

    public /* synthetic */ EnumC1397Zh(String r3, int r4, C1399Zj r5) {
        this(r3, r4);
    }

    public static EnumC1397Zh A00(JSONArray r7, int r8) {
        EnumC1397Zh[] r6 = values();
        int r5 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r5) goto L13;
        EnumC1397Zh type = r6[r4];
        if (A01[1].charAt(14) != '2') goto L7;
        A01[4] = "PUsgFaltT51mxPXWqnHKjq6lqfkoVDea";
        if (type.A05(r7, r8) == true) goto L10;
        r4 = r4 + 1;
        goto L3
    L10:
        return type;
    L7:
        throw new RuntimeException();
    L13:
        throw new AssertionError(A02(33, 31, 68));
    }

    public static EnumC1397Zh A01(JSONObject r8, String r9) {
        EnumC1397Zh[] r7 = values();
        int r6 = r7.length;
        int r5 = 0;
    L3:
        if (r5 >= r6) goto L13;
        EnumC1397Zh r4 = r7[r5];
        boolean r3 = r4.A07(r8, r9);
        if (A01[5].length() != 9) goto L7;
        A01[6] = "GmRRmI3tzaTgoS0GQtjO0";
        if (r3 == true) goto L10;
        r5 = r5 + 1;
        goto L3
    L10:
        return r4;
    L7:
        throw new RuntimeException();
    L13:
        throw new AssertionError(A02(33, 31, 68));
    }

    public static /* synthetic */ EnumC1397Zh[] A04() {
        return new EnumC1397Zh[]{A03, A04, A05, A06, A07, A08};
    }

    public static EnumC1397Zh valueOf(String r3) {
        return (EnumC1397Zh) Enum.valueOf(EnumC1397Zh.class, r3);
    }

    public static EnumC1397Zh[] values() {
        return (EnumC1397Zh[]) A02.clone();
    }
}
