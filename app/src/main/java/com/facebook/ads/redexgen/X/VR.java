package com.facebook.ads.redexgen.X;

import java.util.AbstractSet;
import java.util.Collection;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class VR<E> extends AbstractSet<E> {
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VR != com.google.common.collect.Sets$ImprovedAbstractSet<E> */
    public VR() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VR != com.google.common.collect.Sets$ImprovedAbstractSet<E> */
    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> c3) {
        return VO.A0A(this, c3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VR != com.google.common.collect.Sets$ImprovedAbstractSet<E> */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> c3) {
        return super.retainAll((Collection) WZ.A04(c3));
    }
}
