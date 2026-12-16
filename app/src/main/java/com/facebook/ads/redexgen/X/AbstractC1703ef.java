package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1703ef {
    public static byte[] A04;
    public static String[] A05;
    public InterfaceC1701ed A00;
    public final C0952Hc A01;
    public final InterfaceC2226nG A02;
    public final String A03;

    public static String A0D(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 4);
        if (A05[3].length() != 7) goto L8;
        String[] r8 = A05;
        r8[0] = "aufIPJgKJ4HaFI8w";
        r8[6] = "trPirB4HX7kF0W7G";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A0F() {
        A04 = new byte[]{-126, -111, -111, -128, -126, -123, -38, -41, -36, -39, -51, -47, -38, -41, -47, -39, -128, 106, 125, 108, 113, 104, 106, 119, 109, 104, 107, 123, 120, -128, 124, 110};
    }

    public abstract EnumC1700ec A0G(String r3);

    static {
        A05 = new String[]{"1rpqzMoQPEd3EHTy", "IijlYjxUhlQ6PevMfYRhYV7WfLROcFkT", "dB1UvEzmowJDDyIJQtC", "Y16LfJ4", "bBkzI77rkxWR3W5jJ6r", "5uBInXd6C4n2aG1XSy1EsoMIhhWhzvVD", "qxy12m4DqJTCc2OP", "vMu6B29f41r3aRkKMkBlS2SukisJI3wS"};
        A0F();
    }

    public AbstractC1703ef(C0952Hc r3, InterfaceC2226nG r4, String r5) {
        this.A01 = r3;
        this.A02 = r4;
        this.A03 = r5;
    }

    public static String A0C() {
        return A0D(16, 16, 5);
    }

    public static String A0E(AbstractC1703ef r3) {
        if ((r3 instanceof C07277t) == false) goto L7;
        return A0D(6, 10, 106);
    L7:
        return A0D(0, 6, 29);
    }

    public final InterfaceC1701ed A0H() {
        return this.A00;
    }

    public final void A0I(InterfaceC1701ed r3) {
        this.A00 = r3;
    }
}
