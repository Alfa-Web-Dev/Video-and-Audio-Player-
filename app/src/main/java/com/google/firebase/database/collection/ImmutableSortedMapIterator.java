package com.google.firebase.database.collection;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public class ImmutableSortedMapIterator<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f42958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f42959b;

    ImmutableSortedMapIterator(LLRBNode r3, Object r4, Comparator r5, boolean r6) {
        this.f42958a = new ArrayDeque();
        this.f42959b = r6;
    L4:
        if (r3.isEmpty() == true) goto L21;
        if (r4 == null) goto L9;
        if (r6 == false) goto L8;
        int r7 = r5.compare(r4, r3.getKey());
    L10:
        if (r7 < 0) goto L11;
        if (r7 == 0) goto L15;
        this.f42958a.push((LLRBValueNode) r3);
        if (r6 == true) goto L19;
        r3 = r3.c();
        goto L4
    L19:
        r3 = r3.b();
        goto L4
    L15:
        this.f42958a.push((LLRBValueNode) r3);
        return;
    L11:
        if (r6 == true) goto L12;
        r3 = r3.b();
        goto L4
    L12:
        r3 = r3.c();
        goto L4
    L8:
        r7 = r5.compare(r3.getKey(), r4);
        goto L10
    L9:
        r7 = 1;
        goto L10
    }

    public Map.Entry b() {
        LLRBValueNode r3 = (LLRBValueNode) this.f42958a.pop();     // Catch: EmptyStackException -> L14
        AbstractMap.SimpleEntry r4 = new AbstractMap.SimpleEntry(r3.getKey(), r3.getValue());     // Catch: EmptyStackException -> L14
        if (this.f42959b == false) goto L8;
        LLRBNode r5 = r3.c();     // Catch: EmptyStackException -> L14
    L6:
        if (r5.isEmpty() == true) goto L13;
        this.f42958a.push((LLRBValueNode) r5);     // Catch: EmptyStackException -> L14
        r5 = r5.b();     // Catch: EmptyStackException -> L14
    L13:
        return r4;
    L8:
        LLRBNode r6 = r3.b();     // Catch: EmptyStackException -> L14
    L10:
        if (r6.isEmpty() == true) goto L13;
        this.f42958a.push((LLRBValueNode) r6);     // Catch: EmptyStackException -> L14
        r6 = r6.c();     // Catch: EmptyStackException -> L14
        goto L10
    L15:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f42958a.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return b();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove called on immutable collection");
    }
}
