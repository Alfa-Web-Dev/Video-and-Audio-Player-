package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class Lv {
    public static byte[] A00;
    public static final byte[] A01 = null;
    public static final String[] A02 = null;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 62);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{-115, -124, -113, -111, -73, -32, -109, -101, 22, 43, 24, -26, -29, -38, -27, -25, 13, -38, -27, -25, 13, -38, -27, -25, 13, 21, 35, 16, -34, -37, -46, 32, -46, 17, -37, -46, 5, -37, -46, 16, -46, 17};
    }

    static {
        A05();
        A01 = new byte[]{0, 0, 0, 1};
        String r5 = A02(6, 1, 19);
        String r4 = A02(7, 1, 26);
        A02 = new String[]{A02(0, 0, 67), A02(5, 1, 97), r5, r4};
    }

    public static Pair<Integer, Integer> A00(byte[] r3) {
        C1084Mk r4 = new C1084Mk(r3);
        r4.A0f(9);
        int sampleRate = r4.A0I();
        r4.A0f(20);
        return Pair.create(Integer.valueOf(r4.A0L()), Integer.valueOf(sampleRate));
    }

    public static String A01(int r4, int r5, int r6) {
        return String.format(A02(8, 17, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)});
    }

    public static String A03(int r6, boolean r7, int r8, int r9, int[] r10, int r11) {
        String r12 = A02[r6];
        Integer r5 = Integer.valueOf(r8);
        Integer r4 = Integer.valueOf(r9);
        if (r7 == false) goto L10;
        char r3 = 'H';
    L5:
        StringBuilder r13 = new StringBuilder(N1.A0n(A02(25, 17, 111), new Object[]{r12, r5, r4, Character.valueOf(r3), Integer.valueOf(r11)}));
        int r14 = r10.length;
    L6:
        if (r14 <= 0) goto L11;
        if (r10[r14 - 1] != 0) goto L11;
        r14 = r14 - 1;
    L11:
        int r15 = 0;
    L12:
        if (r15 >= r14) goto L15;
        r13.append(String.format(A02(0, 5, 33), new Object[]{Integer.valueOf(r10[r15])}));
        r15 = r15 + 1;
        goto L12
    L15:
        return r13.toString();
    L10:
        r3 = 'L';
        goto L5
    }

    public static List<byte[]> A04(boolean r3) {
        byte[] r4 = new byte[1];
        if (r3 == false) goto L7;
        r4[0] = 1;
    L6:
        return Collections.singletonList(r4);
    L7:
        r4[0] = 0;
        goto L6
    }

    public static boolean A06(List<byte[]> initializationData) {
        if (initializationData.size() == 1) goto L5;
        return false;
    L5:
        if (initializationData.get(0).length == 1) goto L7;
        return false;
    L7:
        if (initializationData.get(0)[0] != 1) goto L12;
        return true;
    L12:
        return false;
    }

    public static byte[] A07(byte[] r4, int r5, int r6) {
        byte[] r3 = new byte[A01.length + r6];
        byte[] r7 = A01;
        byte[] nalUnit = A01;
        System.arraycopy(r7, 0, r3, 0, nalUnit.length);
        byte[] nalUnit2 = A01;
        System.arraycopy(r4, r5, r3, nalUnit2.length, r6);
        return r3;
    }
}
