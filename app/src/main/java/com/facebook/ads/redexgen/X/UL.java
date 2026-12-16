package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class UL implements InterfaceC1018Jt {
    public static byte[] A00;
    public static String[] A01;
    public static final String A02 = null;
    public static final InterfaceC1017Js<UL> A03 = null;

    public static /* synthetic */ UL A05(Bundle r3) {
        return A04(r3);
    }

    public static String A06(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 108);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A00 = new byte[]{115, 72, 77, 72, 73, 81, 72, 6, 116, 71, 82, 79, 72, 65, 114, 95, 86, 67, 28, 6};
    }

    static {
        A01 = new String[]{"pxbE8CbVMn0HMd8pOLx5VEeSKVuz7J", "D9FyXhCgkpn33g7tQZQ87YSYkoJd0iI9", "1UcEAJz52eASMCajPdaYMls", "VDt96Ibt3zVaENrBDbwzrIItfvd0r", "neAX0skpviQ2Gn2VmiV44M", "G5YUYYJQD9C8dI2qfqy70SZ8y3X", "CX4CKJ54CnMQHf", "KHPPNLPletdgxiTXeDCRkAWzA0TCW"};
        A07();
        A02 = N1.A0h(0);
        A03 = new UM();
    }

    public UL() {
    }

    public static UL A04(Bundle r5) {
        int r4 = r5.getInt(A02, -1);
        switch(r4) {
            case 0: goto L20;
            case 1: goto L19;
            case 2: goto L12;
            case 3: goto L6;
            default: goto L5;
        };
    L6:
        InterfaceC1017Js<C9L> r3 = C9L.A02;
        if (A01[1].charAt(29) == 'U') goto L11;
        A01[6] = "MKj3bQleDVjGTl";
        return (UL) r3.A7F(r5);
    L11:
        throw new RuntimeException();
    L12:
        InterfaceC1018Jt r6 = C9M.A04.A7F(r5);
        if (A01[1].charAt(29) == 'U') goto L17;
        A01[6] = "vasSaGLceCci1P";
        return (UL) r6;
    L17:
        throw new RuntimeException();
    L20:
        UL r7 = (UL) C9P.A02.A7F(r5);
        String[] r8 = A01;
        String r9 = r8[7];
        String r10 = r8[3];
        int r11 = r9.length();
        int ratingType = r10.length();
        if (r11 != ratingType) goto L23;
        A01[4] = "6";
        return r7;
    L23:
        throw new RuntimeException();
    L5:
        throw new IllegalArgumentException(A06(0, 20, 74) + r4);
    L19:
        return (UL) C9N.A03.A7F(r5);
    }
}
