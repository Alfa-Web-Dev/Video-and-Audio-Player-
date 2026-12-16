package com.facebook.ads.redexgen.X;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@DoNotMock
public abstract class AbstractC1305Vm<E> {
    public static byte[] A00;

    static {
        A05();
    }

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 76);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{5, 3, 16, 16, 17, 22, -62, 21, 22, 17, 20, 7, -62, 15, 17, 20, 7, -62, 22, 10, 3, 16, -62, -21, 16, 22, 7, 9, 7, 20, -48, -17, -29, -6, 1, -8, -29, -18, -9, -25, -62, 7, 14, 7, 15, 7, 16, 22, 21};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vm != com.google.common.collect.ImmutableCollection$Builder<E> */
    public AbstractC1305Vm() {
    }

    public static int A03(int oldCapacity, int minCapacity) {
        if (minCapacity < 0) goto L12;
        if (minCapacity > oldCapacity) goto L5;
        return oldCapacity;
    L5:
        int newCapacity = ((oldCapacity >> 1) + oldCapacity) + 1;
        if (newCapacity >= minCapacity) goto L8;
        newCapacity = Integer.highestOneBit(minCapacity - 1) << 1;
    L8:
        if (newCapacity >= 0) goto L13;
        return Integer.MAX_VALUE;
    L13:
        return newCapacity;
    L12:
        throw new IllegalArgumentException(A04(0, 49, 86));
    }
}
