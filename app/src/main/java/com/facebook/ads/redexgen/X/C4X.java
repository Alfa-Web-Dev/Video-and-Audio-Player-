package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.Objects;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public final class C4X<E> extends AbstractC07539k<E> {
    public static final AbstractC07539k<Object> A02 = null;
    public final transient Object[] A00;
    public final transient int A01;

    static {
        A02 = new C4X(new Object[0], 0);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4X != com.google.common.collect.RegularImmutableList<E> */
    public C4X(Object[] array, int size) {
        this.A00 = array;
        this.A01 = size;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4X != com.google.common.collect.RegularImmutableList<E> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1304Vl
    public final int A0G() {
        return this.A01;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4X != com.google.common.collect.RegularImmutableList<E> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1304Vl
    public final int A0H() {
        return 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4X != com.google.common.collect.RegularImmutableList<E> */
    @Override // com.facebook.ads.redexgen.X.AbstractC07539k, com.facebook.ads.redexgen.X.AbstractC1304Vl
    public final int A0I(Object[] dst, int dstOff) {
        System.arraycopy(this.A00, 0, dst, dstOff, this.A01);
        return this.A01 + dstOff;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4X != com.google.common.collect.RegularImmutableList<E> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1304Vl
    public final boolean A0K() {
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4X != com.google.common.collect.RegularImmutableList<E> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1304Vl
    public final Object[] A0L() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4X != com.google.common.collect.RegularImmutableList<E> */
    @Override // java.util.List
    public final E get(int r3) {
        WZ.A00(r3, this.A01);
        return (E) Objects.requireNonNull(this.A00[r3]);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4X != com.google.common.collect.RegularImmutableList<E> */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
