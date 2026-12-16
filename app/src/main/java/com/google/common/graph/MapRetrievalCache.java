package com.google.common.graph;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class MapRetrievalCache<K, V> extends MapIteratorCache<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile transient CacheEntry f37353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile transient CacheEntry f37354d;

    private static final class CacheEntry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f37355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f37356b;

        CacheEntry(Object r3, Object r4) {
            this.f37355a = r3;
            this.f37356b = r4;
        }
    }

    private void h(CacheEntry r3) {
        this.f37354d = this.f37353c;
        this.f37353c = r3;
    }

    private void i(Object r3, Object r4) {
        h(new CacheEntry(r3, r4));
    }

    @Override // com.google.common.graph.MapIteratorCache
    Object d(Object r3) {
        Preconditions.t(r3);
        Object r4 = e(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        Object r5 = f(r3);
        if (r5 == null) goto L8;
        i(r3, r5);
    L8:
        return r5;
    }

    @Override // com.google.common.graph.MapIteratorCache
    Object e(Object r3) {
        Object r4 = super.e(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        CacheEntry r5 = this.f37353c;
        if (r5 != null) goto L8;
    L11:
        CacheEntry r6 = this.f37354d;
        if (r6 != null) goto L14;
        return null;
    L14:
        if (r6.f37355a != r3) goto L19;
        h(r6);
        return r6.f37356b;
    L19:
        return null;
    L8:
        if (r5.f37355a != r3) goto L11;
        return r5.f37356b;
    }
}
