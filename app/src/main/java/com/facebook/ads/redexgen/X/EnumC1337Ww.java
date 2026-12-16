package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ww, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1337Ww extends Enum<EnumC1337Ww> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC1337Ww[] A02 = null;
    public static final EnumC1337Ww A03 = null;
    public static final EnumC1337Ww A04 = null;
    public static final EnumC1337Ww A05 = null;
    public static final EnumC1337Ww A06 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 70);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-29, -18, -19, -28, -16, -21, -13, -10, -17, -18, -15, -14, -9, 2, -11, -24, -28, -25, -4, -1, -14, -18, -15, 6};
    }

    static {
        A01 = new String[]{"9eunqI2YabPp0vh8oGYf0ea4ClI", "9sUHz8AeQ2lABOvzc8rUQJgMJYUEiQiN", "RKMpSx", "XWdqZlP6", "5IaO5P06Tu6YQcFAtPo9c5ctUC", "oOeiD4EsRl1HbgWVw2W16i1wPfjr6GBP", "dA0XKL4W", "CcPSU"};
        A01();
        A06 = new EnumC1337Ww(A00(19, 5, 103), 0);
        A05 = new EnumC1337Ww(A00(10, 9, 93), 1);
        A03 = new EnumC1337Ww(A00(0, 4, 89), 2);
        A04 = new EnumC1337Ww(A00(4, 6, 100), 3);
        A02 = A02();
    }

    public EnumC1337Ww(String $enum$name, int $enum$ordinal) {
        super($enum$name, $enum$ordinal);
    }

    public static /* synthetic */ EnumC1337Ww[] A02() {
        EnumC1337Ww[] r3 = new EnumC1337Ww[4];
        r3[0] = A06;
        r3[1] = A05;
        r3[2] = A03;
        if (A01[7].length() == 2) goto L7;
        A01[2] = "qjxD1b";
        r3[3] = A04;
        return r3;
    L7:
        throw new RuntimeException();
    }

    public static EnumC1337Ww valueOf(String name) {
        return (EnumC1337Ww) Enum.valueOf(EnumC1337Ww.class, name);
    }

    public static EnumC1337Ww[] values() {
        return (EnumC1337Ww[]) A02.clone();
    }
}
