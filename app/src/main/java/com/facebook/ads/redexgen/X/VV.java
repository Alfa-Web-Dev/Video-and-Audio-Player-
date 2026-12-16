package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class VV {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 91);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{12, 25, 77, 4, 3, 9, 8, 21, 77};
    }

    public static Object A00(@CheckForNull Object element, int index) {
        if (element == null) goto L5;
        return element;
    L5:
        throw new NullPointerException(A01(0, 9, 54) + index);
    }

    public static Object[] A03(Object... array) {
        A04(array, array.length);
        return array;
    }

    public static Object[] A04(Object[] array, int length) {
        int r3 = 0;
    L3:
        if (r3 >= length) goto L5;
        A00(array[r3], r3);
        r3 = r3 + 1;
        goto L3
    L5:
        return array;
    }

    public static <T> T[] A05(T[] r3, int r4) {
        return (T[]) VS.A01(r3, r4);
    }
}
