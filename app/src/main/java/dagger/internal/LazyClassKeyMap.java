package dagger.internal;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class LazyClassKeyMap<V> implements Map<Class<?>, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f81606a;

    public static class MapFactory<V> implements Factory<Map<Class<?>, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Factory f81607a;

        public Map a() {
            return LazyClassKeyMap.a((Map) this.f81607a.get());
        }

        @Override // javax.inject.Provider
        public /* bridge */ /* synthetic */ Object get() {
            return a();
        }
    }

    public static class MapProviderFactory<V> implements Factory<Map<Class<?>, Provider<V>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Factory f81608a;

        public Map a() {
            return LazyClassKeyMap.a((Map) this.f81608a.get());
        }

        @Override // javax.inject.Provider
        public /* bridge */ /* synthetic */ Object get() {
            return a();
        }
    }

    private LazyClassKeyMap(Map r3) {
        this.f81606a = r3;
    }

    public static Map a(Map r3) {
        return new LazyClassKeyMap(r3);
    }

    public Object b(Class r3, Object r4) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public boolean containsKey(Object r3) {
        if ((r3 instanceof Class) == false) goto L7;
        return this.f81606a.containsKey(((Class) r3).getName());
    L7:
        throw new IllegalArgumentException("Key must be a class");
    }

    @Override // java.util.Map
    public boolean containsValue(Object r3) {
        return this.f81606a.containsValue(r3);
    }

    @Override // java.util.Map
    public Set entrySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of entrySet(). Consider @ClassKey instead.");
    }

    @Override // java.util.Map
    public Object get(Object r3) {
        if ((r3 instanceof Class) == false) goto L7;
        return this.f81606a.get(((Class) r3).getName());
    L7:
        throw new IllegalArgumentException("Key must be a class");
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f81606a.isEmpty();
    }

    @Override // java.util.Map
    public Set<Class<?>> keySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of keySet(). Consider @ClassKey instead.");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(Class<?> r3, Object r4) {
        return b(r3, r4);
    }

    @Override // java.util.Map
    public void putAll(Map r3) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public Object remove(Object r3) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override // java.util.Map
    public int size() {
        return this.f81606a.size();
    }

    @Override // java.util.Map
    public Collection values() {
        return this.f81606a.values();
    }
}
