package com.bumptech.glide.util;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes2.dex */
public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25576a;

    public CachedHashCodeArrayMap() {
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public void clear() {
        this.f25576a = 0;
        super.clear();
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public int hashCode() {
        if (this.f25576a != 0) goto L6;
        this.f25576a = super.hashCode();
    L6:
        return this.f25576a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public Object put(Object r3, Object r4) {
        this.f25576a = 0;
        return super.put(r3, r4);
    }

    @Override // androidx.collection.SimpleArrayMap
    public void putAll(SimpleArrayMap r3) {
        this.f25576a = 0;
        super.putAll(r3);
    }

    @Override // androidx.collection.SimpleArrayMap
    public Object removeAt(int r3) {
        this.f25576a = 0;
        return super.removeAt(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.SimpleArrayMap
    public Object setValueAt(int r3, Object r4) {
        this.f25576a = 0;
        return super.setValueAt(r3, r4);
    }
}
