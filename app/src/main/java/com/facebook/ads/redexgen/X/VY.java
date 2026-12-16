package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class VY<K0, V0> {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 75);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{-44, -25, -33, -44, -46, -29, -44, -45, -70, -44, -24, -30};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VY != com.google.common.collect.MultimapBuilder<K0, V0> */
    public VY() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VY != com.google.common.collect.MultimapBuilder<K0, V0> */
    public /* synthetic */ VY(C07449b r3) {
        this();
    }

    public static VZ<Object> A00(final int expectedKeys) {
        AbstractC1316Vz.A00(expectedKeys, A03(0, 12, 36));
        return new C07449b(expectedKeys);
    }

    public static <K0> VZ<K0> A01(final Comparator<K0> comparator) {
        WZ.A04(comparator);
        return new C07439a(comparator);
    }

    public static VZ<Comparable> A02() {
        return A01(VU.A03());
    }
}
