package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingConcurrentMap<K, V> extends ForwardingMap<K, V> implements ConcurrentMap<K, V> {
    protected ForwardingConcurrentMap() {
    }

    protected abstract ConcurrentMap Y0();

    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Y0();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object r3, Object r4) {
        return Y0().putIfAbsent(r3, r4);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object r3, Object r4) {
        return Y0().remove(r3, r4);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object r3, Object r4) {
        return Y0().replace(r3, r4);
    }

    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Map delegate() {
        return Y0();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object r3, Object r4, Object r5) {
        return Y0().replace(r3, r4, r5);
    }
}
