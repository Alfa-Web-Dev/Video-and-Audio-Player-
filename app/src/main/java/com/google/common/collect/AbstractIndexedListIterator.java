package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractIndexedListIterator<E> extends UnmodifiableListIterator<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f36089b;

    protected AbstractIndexedListIterator(int r3) {
        this(r3, 0);
    }

    protected abstract Object a(int r3);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.f36089b >= this.f36088a) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f36089b <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        int r3 = this.f36089b;
        this.f36089b = r3 + 1;
        return a(r3);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f36089b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious() == false) goto L7;
        int r3 = this.f36089b - 1;
        this.f36089b = r3;
        return a(r3);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f36089b - 1;
    }

    protected AbstractIndexedListIterator(int r3, int r4) {
        Preconditions.w(r4, r3);
        this.f36088a = r3;
        this.f36089b = r4;
    }
}
