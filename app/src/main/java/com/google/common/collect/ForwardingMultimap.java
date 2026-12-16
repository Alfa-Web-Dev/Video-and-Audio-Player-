package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMultimap<K, V> extends ForwardingObject implements Multimap<K, V> {
    protected ForwardingMultimap() {
    }

    @Override // com.google.common.collect.Multimap
    public Multiset I() {
        return Y0().I();
    }

    @Override // com.google.common.collect.Multimap
    public Map P0() {
        return Y0().P0();
    }

    @Override // com.google.common.collect.Multimap
    public boolean R0(Object r3, Object r4) {
        return Y0().R0(r3, r4);
    }

    protected abstract Multimap Y0();

    public Collection a(Object r3) {
        return Y0().a(r3);
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        Y0().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object r3) {
        return Y0().containsKey(r3);
    }

    @Override // com.google.common.collect.Multimap
    public Collection d() {
        return Y0().d();
    }

    @Override // com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Y0();
    }

    @Override // com.google.common.collect.Multimap
    public boolean equals(Object r3) {
        if (r3 != this) goto L4;
        return true;
    L4:
        if (Y0().equals(r3) == true) goto L10;
        return false;
    L10:
        return true;
    }

    public Collection get(Object r3) {
        return Y0().get(r3);
    }

    @Override // com.google.common.collect.Multimap
    public int hashCode() {
        return Y0().hashCode();
    }

    @Override // com.google.common.collect.Multimap
    public boolean isEmpty() {
        return Y0().isEmpty();
    }

    @Override // com.google.common.collect.Multimap
    public Set keySet() {
        return Y0().keySet();
    }

    @Override // com.google.common.collect.Multimap
    public boolean put(Object r3, Object r4) {
        return Y0().put(r3, r4);
    }

    @Override // com.google.common.collect.Multimap
    public boolean remove(Object r3, Object r4) {
        return Y0().remove(r3, r4);
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return Y0().size();
    }

    @Override // com.google.common.collect.Multimap
    public Collection values() {
        return Y0().values();
    }
}
