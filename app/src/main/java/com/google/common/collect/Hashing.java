package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Hashing {
    static int a(int r3, double r4) {
        int r5 = Math.max(r3, 2);
        int r6 = Integer.highestOneBit(r5);
        if (r5 <= ((int) (r4 * ((double) r6)))) goto L9;
        int r7 = r6 << 1;
        if (r7 <= 0) goto L7;
        return r7;
    L7:
        return 1073741824;
    L9:
        return r6;
    }

    static boolean b(int r4, int r5, double r6) {
        if (r4 > (r6 * ((double) r5))) goto L5;
        return false;
    L5:
        if (r5 >= 1073741824) goto L10;
        return true;
    L10:
        return false;
    }

    static int c(int r4) {
        return (int) (((long) Integer.rotateLeft((int) (((long) r4) * (-862048943)), 15)) * 461845907);
    }

    static int d(Object r3) {
        if (r3 != null) goto L4;
        int r4 = 0;
    L6:
        return c(r4);
    L4:
        r4 = r3.hashCode();
        goto L6
    }
}
