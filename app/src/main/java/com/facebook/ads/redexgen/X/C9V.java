package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9V, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public final class C9V extends VU<Comparable<?>> implements Serializable {
    public static byte[] A00;
    public static final C9V A01 = null;
    public static final long serialVersionUID = 0;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 56);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{68, 121, 111, 110, 121, 98, 101, 108, 37, 101, 106, 127, 126, 121, 106, 103, 35, 34, 37, 121, 110, 125, 110, 121, 120, 110, 35, 34};
    }

    static {
        A02();
        A01 = new C9V();
    }

    public C9V() {
    }

    private final int A00(Comparable<?> left, Comparable<?> right) {
        WZ.A04(left);
        if (left != right) goto L7;
        return 0;
    L7:
        return right.compareTo(left);
    }

    @Override // com.facebook.ads.redexgen.X.VU
    public final <S extends Comparable<?>> VU<S> A06() {
        return VU.A03();
    }

    @Override // com.facebook.ads.redexgen.X.VU, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object left, Object right) {
        return A00((Comparable) left, (Comparable) right);
    }

    public final String toString() {
        return A01(0, 28, 51);
    }
}
