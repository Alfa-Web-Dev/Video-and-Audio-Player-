package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class TransformedIterator<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f37140a;

    TransformedIterator(Iterator r3) {
        this.f37140a = (Iterator) Preconditions.t(r3);
    }

    abstract Object a(Object r3);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f37140a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f37140a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f37140a.remove();
    }
}
