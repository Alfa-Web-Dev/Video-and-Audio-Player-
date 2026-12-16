package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingListIterator<E> extends ForwardingIterator<E> implements ListIterator<E> {
    @Override // com.google.common.collect.ForwardingIterator
    protected /* bridge */ /* synthetic */ Iterator Y0() {
        return Z0();
    }

    protected abstract ListIterator Z0();

    @Override // java.util.ListIterator
    public void add(Object r3) {
        Z0().add(r3);
    }

    @Override // com.google.common.collect.ForwardingIterator, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Z0();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return Z0().hasPrevious();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return Z0().nextIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return Z0().previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return Z0().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object r3) {
        Z0().set(r3);
    }
}
