package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public final class C9X extends VU<Comparable<?>> implements Serializable {
    public static byte[] A00;
    public static final C9X A01 = null;
    public static final long serialVersionUID = 0;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 27);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{123, -98, -112, -111, -98, -107, -102, -109, 90, -102, -115, -96, -95, -98, -115, -104, 84, 85};
    }

    static {
        A02();
        A01 = new C9X();
    }

    public C9X() {
    }

    private final int A00(Comparable<?> left, Comparable<?> right) {
        WZ.A04(left);
        WZ.A04(right);
        return left.compareTo(right);
    }

    @Override // com.facebook.ads.redexgen.X.VU
    public final <S extends Comparable<?>> VU<S> A06() {
        return C9V.A01;
    }

    @Override // com.facebook.ads.redexgen.X.VU, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object left, Object right) {
        return A00((Comparable) left, (Comparable) right);
    }

    public final String toString() {
        return A01(0, 18, 17);
    }
}
