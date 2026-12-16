package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9n, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC07569n<K, V> extends AbstractC1307Vo implements Map<K, V> {
    public abstract Map<K, V> A05();

    public abstract boolean containsValue(@CheckForNull Object value);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    public AbstractC07569n() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    public final int A04() {
        return VO.A00(entrySet());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    public final boolean A06(@CheckForNull Object value) {
        return AbstractC1294Vb.A0A(this, value);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    public final boolean A07(@CheckForNull Object object) {
        return AbstractC1294Vb.A0B(this, object);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    @Override // java.util.Map
    public void clear() {
        A05().clear();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    public boolean containsKey(@CheckForNull Object key) {
        return A05().containsKey(key);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    public Set<Map.Entry<K, V>> entrySet() {
        return A05().entrySet();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    @CheckForNull
    public V get(@CheckForNull Object key) {
        return A05().get(key);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    public boolean isEmpty() {
        return A05().isEmpty();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    public Set<K> keySet() {
        return A05().keySet();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    @Override // java.util.Map
    @CheckForNull
    public V put(@ParametricNullness K key, @ParametricNullness V value) {
        return A05().put(key, value);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        A05().putAll(map);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    @Override // java.util.Map
    @CheckForNull
    public V remove(@CheckForNull Object key) {
        return A05().remove(key);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    public int size() {
        return A05().size();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9n != com.google.common.collect.ForwardingMap<K, V> */
    @Override // java.util.Map
    public Collection<V> values() {
        return A05().values();
    }
}
