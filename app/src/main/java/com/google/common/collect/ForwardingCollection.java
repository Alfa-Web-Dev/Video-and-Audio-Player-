package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingCollection<E> extends ForwardingObject implements Collection<E> {
    protected ForwardingCollection() {
    }

    public boolean add(Object r3) {
        return delegate().add(r3);
    }

    @CanIgnoreReturnValue
    public boolean addAll(Collection<? extends E> r3) {
        return delegate().addAll(r3);
    }

    public void clear() {
        delegate().clear();
    }

    public boolean contains(Object r3) {
        return delegate().contains(r3);
    }

    public boolean containsAll(Collection<?> r3) {
        return delegate().containsAll(r3);
    }

    @Override // com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.ForwardingObject
    protected abstract Collection delegate();

    @Override // java.util.Collection
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Iterator<E> iterator() {
        return delegate().iterator();
    }

    public boolean remove(Object r3) {
        return delegate().remove(r3);
    }

    @CanIgnoreReturnValue
    public boolean removeAll(Collection<?> r3) {
        return delegate().removeAll(r3);
    }

    @CanIgnoreReturnValue
    public boolean retainAll(Collection<?> r3) {
        return delegate().retainAll(r3);
    }

    @Override // java.util.Collection
    public int size() {
        return delegate().size();
    }

    protected boolean standardAddAll(Collection<? extends E> r3) {
        return Iterators.a(this, r3.iterator());
    }

    protected boolean standardContainsAll(Collection<?> r3) {
        return Collections2.b(this, r3);
    }

    protected boolean standardRetainAll(Collection<?> r3) {
        return Iterators.I(iterator(), r3);
    }

    protected Object[] standardToArray() {
        return toArray(new Object[size()]);
    }

    protected String standardToString() {
        return Collections2.i(this);
    }

    public Object[] toArray() {
        return delegate().toArray();
    }

    @CanIgnoreReturnValue
    public <T> T[] toArray(T[] r3) {
        return (T[]) delegate().toArray(r3);
    }

    protected <T> T[] standardToArray(T[] r3) {
        return (T[]) ObjectArrays.i(this, r3);
    }
}
