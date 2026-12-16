package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class VS {
    public static <K, V> Map<K, V> A00(int expectedSize) {
        return C1310Vs.A0B(expectedSize);
    }

    public static <T> T[] A01(T[] r3, int r4) {
        if (r3.length == 0) goto L5;
        r3 = (T[]) Arrays.copyOf(r3, 0);
    L5:
        return (T[]) Arrays.copyOf(r3, r4);
    }

    public static <T> T[] A02(Object[] r3, int r4, int r5, T[] r6) {
        return (T[]) Arrays.copyOfRange(r3, r4, r5, r6.getClass());
    }
}
