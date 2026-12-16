package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC1306Vn {
    public static int A00(int hashCode) {
        return (int) (((long) Integer.rotateLeft((int) (((long) hashCode) * (-862048943)), 15)) * 461845907);
    }

    public static int A01(int expectedEntries, double loadFactor) {
        int r4 = Math.max(expectedEntries, 2);
        int r3 = Integer.highestOneBit(r4);
        if (r4 <= ((int) (((double) r3) * loadFactor))) goto L8;
        int tableSize = r3 << 1;
        if (tableSize <= 0) goto L7;
        return tableSize;
    L7:
        return 1073741824;
    L8:
        return r3;
    }

    public static int A02(@CheckForNull Object o3) {
        if (o3 != null) goto L6;
        int r3 = 0;
    L5:
        return A00(r3);
    L6:
        r3 = o3.hashCode();
        goto L5
    }
}
