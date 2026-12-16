package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C3Z<E> extends AbstractC06394j<E> {
    public final AbstractC07539k<E> A00;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3Z != com.google.common.collect.ImmutableList$Itr<E> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<E> */
    public C3Z(AbstractC07539k<E> list, final int index) {
        final int r3 = list.size();
        super(r3, index);
        this.A00 = list;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3Z != com.google.common.collect.ImmutableList$Itr<E> */
    @Override // com.facebook.ads.redexgen.X.AbstractC06394j
    public final E A00(int index) {
        return this.A00.get(index);
    }
}
