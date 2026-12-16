package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class EnumBiMap<K extends Enum<K>, V extends Enum<V>> extends AbstractBiMap<K, V> {

    @GwtIncompatible
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    transient Class f36306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    transient Class f36307i;

    @GwtIncompatible
    private void readObject(ObjectInputStream r4) throws IOException, ClassNotFoundException {
        r4.defaultReadObject();
        Object r3 = r4.readObject();
        Objects.requireNonNull(r3);
        this.f36306h = (Class) r3;
        Object r5 = r4.readObject();
        Objects.requireNonNull(r5);
        this.f36307i = (Class) r5;
        j1(new EnumMap(this.f36306h), new EnumMap(this.f36307i));
        Serialization.b(this, r4);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.defaultWriteObject();
        r3.writeObject(this.f36306h);
        r3.writeObject(this.f36307i);
        Serialization.i(this, r3);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.BiMap
    public /* bridge */ /* synthetic */ BiMap X() {
        return super.X();
    }

    @Override // com.google.common.collect.AbstractBiMap
    /* bridge */ /* synthetic */ Object c1(Object r3) {
        return m1((Enum) r3);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ boolean containsValue(Object r3) {
        return super.containsValue(r3);
    }

    @Override // com.google.common.collect.AbstractBiMap
    /* bridge */ /* synthetic */ Object d1(Object r3) {
        return n1((Enum) r3);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    Enum m1(Enum r3) {
        return (Enum) Preconditions.t(r3);
    }

    Enum n1(Enum r3) {
        return (Enum) Preconditions.t(r3);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
        return super.put(r3, r4);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ void putAll(Map r3) {
        super.putAll(r3);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
    public /* bridge */ /* synthetic */ Object remove(Object r3) {
        return super.remove(r3);
    }

    @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
    public /* bridge */ /* synthetic */ Set values() {
        return super.values();
    }
}
