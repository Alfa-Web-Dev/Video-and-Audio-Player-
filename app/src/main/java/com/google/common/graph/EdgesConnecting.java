package com.google.common.graph;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class EdgesConnecting<E> extends AbstractSet<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f37319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f37320b;

    private Object d() {
        return this.f37319a.get(this.f37320b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object r3) {
        Object r4 = d();
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public UnmodifiableIterator e() {
        Object r3 = d();
        if (r3 != null) goto L7;
        return ImmutableSet.F().o();
    L7:
        return Iterators.J(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return e();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        if (d() != null) goto L6;
        return 0;
    L6:
        return 1;
    }
}
