package com.facebook.ads.redexgen.X;

import com.google.common.collect.ParametricNullness;
import java.util.Collection;
import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3a, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C3a<K> extends AbstractC06344e<K, V>.KeySet implements SortedSet<K> {
    public final /* synthetic */ AbstractC06344e A00;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3a != com.google.common.collect.AbstractMapBasedMultimap<K, V>$SortedKeySet */
    public C3a(final AbstractC06344e this$0, SortedMap<K, Collection<V>> subMap) {
        this.A00 = this$0;
        super(this$0, subMap);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3a != com.google.common.collect.AbstractMapBasedMultimap<K, V>$SortedKeySet */
    public SortedMap<K, Collection<V>> A04() {
        return (SortedMap) super.A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3a != com.google.common.collect.AbstractMapBasedMultimap<K, V>$SortedKeySet */
    @Override // java.util.SortedSet
    @CheckForNull
    public final Comparator<? super K> comparator() {
        return A04().comparator();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3a != com.google.common.collect.AbstractMapBasedMultimap<K, V>$SortedKeySet */
    @Override // java.util.SortedSet
    @ParametricNullness
    public final K first() {
        return A04().firstKey();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3a != com.google.common.collect.AbstractMapBasedMultimap<K, V>$SortedKeySet */
    @Override // java.util.SortedSet
    public SortedSet<K> headSet(@ParametricNullness K toElement) {
        return new C3a(this.A00, A04().headMap(toElement));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3a != com.google.common.collect.AbstractMapBasedMultimap<K, V>$SortedKeySet */
    @Override // java.util.SortedSet
    @ParametricNullness
    public final K last() {
        return A04().lastKey();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3a != com.google.common.collect.AbstractMapBasedMultimap<K, V>$SortedKeySet */
    @Override // java.util.SortedSet
    public SortedSet<K> subSet(@ParametricNullness K fromElement, @ParametricNullness K toElement) {
        return new C3a(this.A00, A04().subMap(fromElement, toElement));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.3a != com.google.common.collect.AbstractMapBasedMultimap<K, V>$SortedKeySet */
    @Override // java.util.SortedSet
    public SortedSet<K> tailSet(@ParametricNullness K fromElement) {
        return new C3a(this.A00, A04().tailMap(fromElement));
    }
}
