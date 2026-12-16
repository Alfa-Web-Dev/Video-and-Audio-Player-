package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1602d1 extends Enum<EnumC1602d1> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC1602d1[] A02 = null;
    public static final EnumC1602d1 A03 = null;
    public static final EnumC1602d1 A04 = null;
    public static final EnumC1602d1 A05 = null;
    public static final EnumC1602d1 A06 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 76);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {41, 38, 33, 37, 41, 60, 45, 44, 85, 90, 93, 89, 85, 64, 93, 90, 83, 70, 81, 66, 81, 70, 71, 81, 75, 85, 90, 93, 89, 85, 64, 81, 80, 81, 70, 85, 70, 81, 80, 70, 92, 66, 77, 74, 78, 66, 87, 74, 77, 68};
        String[] r4 = A01;
        String r5 = r4[3];
        String r6 = r4[7];
        if (r5.length() != r6.length()) goto L5;
        String[] r7 = A01;
        r7[3] = "Z";
        r7[7] = "Z";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"DteKWBudESjDtqSUyoTC5E", "I5FSM6v9D3qkRXnarws6dVsmQqtQoJdF", "2aIeIMdS22Kqsjw8nHnHH5KV6oj1373E", "g", "GOJ9oRRABJfcwjAA770tm42MgykplS5Q", "ccCRkU4tJU1cPhlyS12s2rOBaxNg0sA2", "PEuaDw0tTVC0zIT2D0mW6", "B"};
        A01();
        A04 = new EnumC1602d1(A00(8, 9, 88), 0);
        A03 = new EnumC1602d1(A00(0, 8, 36), 1);
        A06 = new EnumC1602d1(A00(33, 17, 79), 2);
        A05 = new EnumC1602d1(A00(17, 16, 88), 3);
        A02 = A02();
    }

    public EnumC1602d1(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC1602d1[] A02() {
        return new EnumC1602d1[]{A04, A03, A06, A05};
    }

    public static EnumC1602d1 valueOf(String r3) {
        return (EnumC1602d1) Enum.valueOf(EnumC1602d1.class, r3);
    }

    public static EnumC1602d1[] values() {
        return (EnumC1602d1[]) A02.clone();
    }
}
