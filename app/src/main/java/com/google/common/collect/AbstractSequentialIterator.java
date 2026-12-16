package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class AbstractSequentialIterator<T> extends UnmodifiableIterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f36153a;

    protected AbstractSequentialIterator(Object r3) {
        this.f36153a = r3;
    }

    protected abstract Object a(Object r3);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f36153a == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object r3 = this.f36153a;
        if (r3 == null) goto L7;
        this.f36153a = a(r3);
        return r3;
    L7:
        throw new NoSuchElementException();
    }
}
