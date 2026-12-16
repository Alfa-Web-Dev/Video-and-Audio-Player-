package com.facebook.ads.redexgen.X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C07689z<K, V> extends AbstractC1295Vc<K, Collection<V>> {
    public static String[] A02;
    public final transient Map<K, Collection<V>> A00;
    public final /* synthetic */ AbstractC06344e A01;

    static {
        A02 = new String[]{"1zW1u388zuzGyhMuMzs3oivw7wochIWY", "jnUfZ58N5wHVQnYSRb", "g", "9tzpVYV6coB4HDeDmOKgWYaPOfRBTrER", "x6ru3GW0ey7gIsLkoWFiPV2pltA863QY", "1RvHULj5Fnt35CqaccWf9yltGIitj2uw", "D8UCDKgUWClzfEB1azVrkyvbFoEj9kF8", "XnO6jOZJ79d9MfY79AgITZOyNOx"};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    public C07689z(final AbstractC06344e this$0, Map<K, Collection<V>> submap) {
        this.A01 = this$0;
        this.A00 = submap;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @CheckForNull
    private final Collection<V> A07(@CheckForNull Object key) {
        Collection<V> r3 = (Collection) AbstractC1294Vb.A05(this.A00, key);
        if (r3 != null) goto L6;
        return null;
    L6:
        Collection<V> collection = this.A01.A0F(key, r3);
        return collection;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @CheckForNull
    private final Collection<V> A08(@CheckForNull Object key) {
        Collection<V> r4 = this.A00.remove(key);
        if (r4 != null) goto L6;
        return null;
    L6:
        AbstractC06344e r3 = this.A01;
        if (A02[4].charAt(7) != '0') goto L9;
        A02[3] = "eLCmSzstXWgN5PgJDOx4epK2D7opO4DE";
        Collection<V> r5 = r3.A0D();
        r5.addAll(r4);
        AbstractC06344e.A03(this.A01, r4.size());
        r4.clear();
        return r5;
    L9:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @Override // com.facebook.ads.redexgen.X.AbstractC1295Vc
    public final Set<Map.Entry<K, Collection<V>>> A09() {
        return new C06384i(this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    public final Map.Entry<K, Collection<V>> A0A(Map.Entry<K, Collection<V>> entry) {
        K r3 = entry.getKey();
        return AbstractC1294Vb.A01(r3, this.A01.A0F(r3, entry.getValue()));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (this.A00 != AbstractC06344e.A07(this.A01)) goto L8;
        AbstractC06344e r3 = this.A01;
        String[] r4 = A02;
        String r5 = r4[0];
        String r6 = r4[6];
        if (r5.charAt(12) == r6.charAt(12)) goto L10;
        String[] r7 = A02;
        r7[0] = "m6HJJRfAGZhiIxyke3hlcjdWYhHcU4vo";
        r7[6] = "5qDNUyxtlCQ6d2lWPTkfAZ6v5z79leRg";
        r3.clear();
        return;
    L10:
        throw new RuntimeException();
    L8:
        AbstractC1298Vf.A09(new W6(this));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@CheckForNull Object key) {
        return AbstractC1294Vb.A0C(this.A00, key);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(@CheckForNull Object object) {
        if (this != object) goto L4;
    L5:
        return true;
    L4:
        if (this.A00.equals(object) == true) goto L5;
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final /* bridge */ /* synthetic */ Object get(@CheckForNull Object key) {
        return A07(key);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.A00.hashCode();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        return this.A01.A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final /* bridge */ /* synthetic */ Object remove(@CheckForNull Object key) {
        return A08(key);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.A00.size();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9z != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap */
    @Override // java.util.AbstractMap
    public final String toString() {
        return this.A00.toString();
    }
}
