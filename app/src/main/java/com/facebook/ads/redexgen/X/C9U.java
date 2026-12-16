package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public final class C9U<T> extends VU<T> implements Serializable {
    public static byte[] A01;
    public static final long serialVersionUID = 0;
    public final VU<? super T> A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 49);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{33, 125, 106, 121, 106, 125, 124, 106, 39, 38};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9U != com.google.common.collect.ReverseOrdering<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VU != com.google.common.collect.Ordering<? super T> */
    public C9U(VU<? super T> forwardOrder) {
        this.A00 = (VU) WZ.A04(forwardOrder);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9U != com.google.common.collect.ReverseOrdering<T> */
    @Override // com.facebook.ads.redexgen.X.VU
    public final <S extends T> VU<S> A06() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9U != com.google.common.collect.ReverseOrdering<T> */
    @Override // com.facebook.ads.redexgen.X.VU, java.util.Comparator
    public final int compare(@ParametricNullness T a3, @ParametricNullness T b3) {
        return this.A00.compare(b3, a3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9U != com.google.common.collect.ReverseOrdering<?> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9U != com.google.common.collect.ReverseOrdering<T> */
    @Override // java.util.Comparator
    public final boolean equals(@CheckForNull Object object) {
        if (object != this) goto L6;
        return true;
    L6:
        if ((object instanceof C9U) == true) goto L8;
        return false;
    L8:
        return this.A00.equals(((C9U) object).A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9U != com.google.common.collect.ReverseOrdering<T> */
    public final int hashCode() {
        return -this.A00.hashCode();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9U != com.google.common.collect.ReverseOrdering<T> */
    public final String toString() {
        return this.A00 + A00(0, 10, 62);
    }
}
