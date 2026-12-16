package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class VM<E> implements Iterator<E> {
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VM != com.google.common.collect.UnmodifiableIterator<E> */
    public VM() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VM != com.google.common.collect.UnmodifiableIterator<E> */
    @Override // java.util.Iterator
    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
