package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum W7 extends Enum<W7> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ W7[] A02 = null;
    public static final W7 A03 = null;
    public static final W7 A04 = null;
    public static final W7 A05 = null;
    public static final W7 A06 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A01[2].length() != 3) goto L8;
        String[] r9 = A01;
        r9[3] = "FzgbUWhLNbUHvl8GDpek";
        r9[0] = "ENmn6kUqmcwiXfqHpBcLPkyZm1dbr";
        r7[r8] = (byte) (r3 ^ 107);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A00 = new byte[]{12, 7, 6, 13, 64, 71, 79, 74, 67, 66, 59, 58, 33, 42, 39, 48, 52, 49, 44, 105, 126, 122, 127, 98};
    }

    static {
        A01 = new String[]{"GnEGE3XjLwbxwAmRpdWASVqKG4Smx", "plI8PicwewIJtRtyv2IqP0GXldiY4", "o3n", "9eWKpKv4vmnywefoMbH0", "deojqeyxO2EAIOfEwQVuoaU1K", "64E7HD0YOv2PKNEGwfkEaZx2cCnWSJ", "m7Sd4EcrD2bRnM1eivqFU48itzjejbo", "TwPWkL7XoCgAPsTRDziz0AXOA"};
        A01();
        A06 = new W7(A00(19, 5, 80), 0);
        A05 = new W7(A00(10, 9, 30), 1);
        A03 = new W7(A00(0, 4, 35), 2);
        A04 = new W7(A00(4, 6, 109), 3);
        A02 = A02();
    }

    public W7(String $enum$name, int $enum$ordinal) {
        super($enum$name, $enum$ordinal);
    }

    public static /* synthetic */ W7[] A02() {
        return new W7[]{A06, A05, A03, A04};
    }

    public static W7 valueOf(String name) {
        return (W7) Enum.valueOf(W7.class, name);
    }

    public static W7[] values() {
        return (W7[]) A02.clone();
    }
}
