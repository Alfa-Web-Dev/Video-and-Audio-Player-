package com.google.common.graph;

import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class MultiEdgesConnecting<E> extends AbstractSet<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f37357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f37358b;

    static /* synthetic */ Object a(MultiEdgesConnecting r3) {
        return r3.f37358b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object r3) {
        return this.f37358b.equals(this.f37357a.get(r3));
    }

    public UnmodifiableIterator d() {
        final Iterator<E> r3 = this.f37357a.entrySet().iterator();
        return new AnonymousClass1(this, r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return d();
    }
}
