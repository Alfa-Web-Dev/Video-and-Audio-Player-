package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Objects;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class CompactHashing {
    static Object a(int r3) {
        if (r3 < 2) goto L19;
        if (r3 > 1073741824) goto L19;
        if (Integer.highestOneBit(r3) != r3) goto L19;
        if (r3 > 256) goto L13;
        return new byte[r3];
    L13:
        if (r3 > 65536) goto L17;
        return new short[r3];
    L17:
        return new int[r3];
    L19:
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + r3);
    }

    static int b(int r3, int r4) {
        return r3 & (~r4);
    }

    static int c(int r3, int r4) {
        return r3 & r4;
    }

    static int d(int r3, int r4, int r5) {
        return (r3 & (~r5)) | (r4 & r5);
    }

    static int e(int r3) {
        if (r3 >= 32) goto L5;
        int r4 = 4;
    L7:
        return r4 * (r3 + 1);
    L5:
        r4 = 2;
        goto L7
    }

    static int f(Object r8, Object r9, int r10, Object r11, int[] r12, Object[] r13, Object[] r14) {
        int r3 = Hashing.d(r8);
        int r4 = r3 & r10;
        int r5 = h(r11, r4);
        if (r5 != 0) goto L5;
        return -1;
    L5:
        int r6 = b(r3, r10);
        int r7 = -1;
    L6:
        int r15 = r5 - 1;
        int r16 = r12[r15];
        if (b(r16, r10) == r6) goto L9;
    L19:
        int r17 = c(r16, r10);
        if (r17 == 0) goto L21;
        r7 = r15;
        r5 = r17;
        goto L6
    L21:
        return -1;
    L9:
        if (Objects.a(r8, r13[r15]) == false) goto L19;
        if (r14 == null) goto L13;
        if (Objects.a(r9, r14[r15]) == false) goto L19;
    L13:
        int r18 = c(r16, r10);
        if (r7 != (-1)) goto L17;
        i(r11, r4, r18);
        return r15;
    L17:
        r12[r7] = d(r12[r7], r18, r10);
        return r15;
    }

    static void g(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L7;
        Arrays.fill((byte[]) r3, (byte) 0);
        return;
    L7:
        if ((r3 instanceof short[]) == false) goto L10;
        Arrays.fill((short[]) r3, 0);
        return;
    L10:
        Arrays.fill((int[]) r3, 0);
    }

    static int h(Object r3, int r4) {
        if ((r3 instanceof byte[]) == false) goto L7;
        return ((byte[]) r3)[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L7:
        if ((r3 instanceof short[]) == false) goto L11;
        return ((short[]) r3)[r4] & 65535;
    L11:
        return ((int[]) r3)[r4];
    }

    static void i(Object r3, int r4, int r5) {
        if ((r3 instanceof byte[]) == false) goto L7;
        ((byte[]) r3)[r4] = (byte) r5;
        return;
    L7:
        if ((r3 instanceof short[]) == false) goto L10;
        ((short[]) r3)[r4] = (short) r5;
        return;
    L10:
        ((int[]) r3)[r4] = r5;
    }

    static int j(int r3) {
        return Math.max(4, Hashing.a(r3 + 1, 1.0d));
    }
}
