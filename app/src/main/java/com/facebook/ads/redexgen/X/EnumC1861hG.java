package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1861hG extends Enum<EnumC1861hG> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC1861hG[] A02 = null;
    public static final EnumC1861hG A03 = null;
    public static final EnumC1861hG A04 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 3);
        if (A01[7].length() != 9) goto L8;
        String[] r9 = A01;
        r9[6] = "4K3nSgRyXAG8o";
        r9[4] = "A3wHnoq4BiJ6LQy7c3XTOTZiL";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A00 = new byte[]{117, 114, 122, 115, 106, 122, 107, 124, 124, 119, 106, 113, 118, 109, 106};
    }

    static {
        A01 = new String[]{"5OO1eWJNP7Y3s5cQVhBQzuf4m1TAFPYu", "jypq8Huvx", "jrpdYYVceDk6A6K9eES7EYlVVXbr1rnB", "0AH7qFhs7PL8sRdpBGyIu3", "QWErYf377ArBGiXitK75JQXJw", "6gjozywHn1tStRqNZ4amJv", "kQUf5kbyDrtyo", "1dtSAN9pZ"};
        A01();
        A04 = new EnumC1861hG(A00(4, 11, 58), 0);
        A03 = new EnumC1861hG(A00(0, 4, 63), 1);
        A02 = A02();
    }

    public EnumC1861hG(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC1861hG[] A02() {
        EnumC1861hG[] r3 = new EnumC1861hG[2];
        r3[0] = A04;
        if (A01[3].length() != 22) goto L5;
        String[] r4 = A01;
        r4[5] = "JlDjy95TN7ugX9lllrmiZN";
        r4[1] = "bmzAisU8h";
        r3[1] = A03;
        return r3;
    L5:
        throw new RuntimeException();
    }

    public static EnumC1861hG valueOf(String r3) {
        return (EnumC1861hG) Enum.valueOf(EnumC1861hG.class, r3);
    }

    public static EnumC1861hG[] values() {
        return (EnumC1861hG[]) A02.clone();
    }
}
