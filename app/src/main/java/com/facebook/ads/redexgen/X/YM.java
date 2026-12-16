package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum YM extends Enum<YM> {
    public static byte[] A01;
    public static final /* synthetic */ YM[] A02 = null;
    public static final YM A03 = null;
    public static final YM A04 = null;
    public String A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 95);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-22, -19, -16, -16, -70, -75, -87, -90, -71, -86, -35, -32, -29, -29, 64, 59, 47, 44, 63, 48};
    }

    static {
        A01();
        String r3 = A00(10, 4, 24);
        A03 = new YM(A00(0, 4, 69), 0, r3);
        String r4 = A00(14, 6, 108);
        A04 = new YM(A00(4, 6, 6), 1, r4);
        A02 = A02();
    }

    public YM(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ YM[] A02() {
        return new YM[]{A03, A04};
    }

    public final String A03() {
        return this.A00;
    }

    public static YM valueOf(String r3) {
        return (YM) Enum.valueOf(YM.class, r3);
    }

    public static YM[] values() {
        return (YM[]) A02.clone();
    }
}
