package org.hamcrest.internal;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class ArrayIterator implements Iterator<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f98731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f98732b;

    public ArrayIterator(Object r3) {
        this.f98732b = 0;
        if (r3.getClass().isArray() == false) goto L7;
        this.f98731a = r3;
        return;
    L7:
        throw new IllegalArgumentException("not an array");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f98732b >= Array.getLength(this.f98731a)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        Object r3 = this.f98731a;
        int r4 = this.f98732b;
        this.f98732b = r4 + 1;
        return Array.get(r3, r4);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("cannot remove items from an array");
    }
}
