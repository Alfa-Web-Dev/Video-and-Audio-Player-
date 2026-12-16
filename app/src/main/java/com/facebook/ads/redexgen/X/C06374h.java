package com.facebook.ads.redexgen.X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C06374h<K, V> extends C07459c<K, Collection<V>> {
    public final /* synthetic */ AbstractC06344e A00;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4h != com.google.common.collect.AbstractMapBasedMultimap<K, V>$KeySet */
    public C06374h(final AbstractC06344e this$0, final Map<K, Collection<V>> subMap) {
        this.A00 = this$0;
        super(subMap);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4h != com.google.common.collect.AbstractMapBasedMultimap<K, V>$KeySet */
    @Override // com.facebook.ads.redexgen.X.C07459c, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        AbstractC1298Vf.A09(iterator());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4h != com.google.common.collect.AbstractMapBasedMultimap<K, V>$KeySet */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> c3) {
        return A00().keySet().containsAll(c3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4h != com.google.common.collect.AbstractMapBasedMultimap<K, V>$KeySet */
    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object object) {
        if (this != object) goto L4;
    L5:
        return true;
    L4:
        if (A00().keySet().equals(object) == true) goto L5;
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4h != com.google.common.collect.AbstractMapBasedMultimap<K, V>$KeySet */
    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return A00().keySet().hashCode();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4h != com.google.common.collect.AbstractMapBasedMultimap<K, V>$KeySet */
    @Override // com.facebook.ads.redexgen.X.C07459c, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        return new W4(this, A00().entrySet().iterator());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4h != com.google.common.collect.AbstractMapBasedMultimap<K, V>$KeySet */
    @Override // com.facebook.ads.redexgen.X.C07459c, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(@CheckForNull Object key) {
        int r3 = 0;
        Collection r4 = (Collection) A00().remove(key);
        if (r4 == null) goto L5;
        r3 = r4.size();
        r4.clear();
        AbstractC06344e.A03(this.A00, r3);
    L5:
        if (r3 <= 0) goto L8;
        return true;
    L8:
        return false;
    }
}
