package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2459r7 extends Enum<EnumC2459r7> {
    public static byte[] A05;
    public static final /* synthetic */ EnumC2459r7[] A06 = null;
    public static final EnumC2459r7 A07 = null;
    public static final EnumC2459r7 A08 = null;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Integer A03;
    public final boolean A04;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 106);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A05 = new byte[]{35, 44, 61, 32, 33, 108, 102, 101, 107, 126};
    }

    static {
        A01();
        Integer r6 = C0916Fs.A01();
        A07 = new EnumC2459r7(A00(0, 5, 15), 0, r6, -1, -15986668, 858468406, true);
        Integer r7 = C0916Fs.A02();
        A08 = new EnumC2459r7(A00(5, 5, 64), 1, r7, Integer.MIN_VALUE, -1, 452984831, false);
        A06 = A02();
    }

    public EnumC2459r7(String r3, int r4, Integer r5, int r6, int r7, int r8, boolean r9) {
        super(r3, r4);
        this.A03 = r5;
        this.A00 = r6;
        this.A01 = r7;
        this.A02 = r8;
        this.A04 = r9;
    }

    public static /* synthetic */ EnumC2459r7[] A02() {
        return new EnumC2459r7[]{A07, A08};
    }

    public static EnumC2459r7 valueOf(String r3) {
        return (EnumC2459r7) Enum.valueOf(EnumC2459r7.class, r3);
    }

    public static EnumC2459r7[] values() {
        return (EnumC2459r7[]) A06.clone();
    }
}
