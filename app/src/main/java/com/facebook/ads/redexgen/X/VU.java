package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class VU<T> implements Comparator<T> {
    @Override // java.util.Comparator
    public abstract int compare(@ParametricNullness T left, @ParametricNullness T right);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VU != com.google.common.collect.Ordering<T> */
    public VU() {
    }

    public static <C extends Comparable> VU<C> A03() {
        return C9X.A01;
    }

    public static <T> VU<T> A04(Comparator<T> comparator) {
        if ((comparator instanceof VU) == false) goto L7;
        return (VU) comparator;
    L7:
        return new C07599q(comparator);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VU != com.google.common.collect.Ordering<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wg != com.google.common.base.Function<F, ? extends T> */
    public final <F> VU<F> A05(InterfaceC1322Wg<F, ? extends T> function) {
        return new C07649v(function, this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VU != com.google.common.collect.Ordering<T> */
    public <S extends T> VU<S> A06() {
        return new C9U(this);
    }
}
