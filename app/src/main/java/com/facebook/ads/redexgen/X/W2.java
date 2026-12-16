package com.facebook.ads.redexgen.X;

import com.google.common.collect.ParametricNullness;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class W2<V> extends AbstractCollection<V> {
    public static String[] A05;
    public Collection<V> A00;

    /* JADX WARN: Incorrect inner types in field signature: Lcom/facebook/ads/redexgen/X/4e<TK;TV;>.WrappedCollection; */
    @CheckForNull
    public final W2 A01;

    @ParametricNullness
    public final K A02;

    @CheckForNull
    public final Collection<V> A03;
    public final /* synthetic */ AbstractC06344e A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends V> collection) {
        if (collection.isEmpty() == true) goto L5;
        int r3 = size();
        boolean r4 = this.A00.addAll(collection);
        if (r4 == false) goto L15;
        int r5 = this.A00.size();
        AbstractC06344e.A02(this.A04, r5 - r3);
        if (r3 != 0) goto L15;
        A03();
    L15:
        return r4;
    L5:
        if (A05[5].charAt(6) != 'l') goto L7;
        A05[5] = "x0OCRKlqzqKIlSwWVID68fWzrWPKd3Ke";
        return false;
    L7:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> c3) {
        if (c3.isEmpty() == false) goto L6;
        return false;
    L6:
        int r3 = size();
        boolean r4 = this.A00.removeAll(c3);
        if (r4 == false) goto L9;
        int r5 = this.A00.size();
        AbstractC06344e.A02(this.A04, r5 - r3);
        A05();
    L9:
        return r4;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> c3) {
        WZ.A04(c3);
        int r3 = size();
        boolean r4 = this.A00.retainAll(c3);
        if (r4 == false) goto L5;
        int r5 = this.A00.size();
        AbstractC06344e.A02(this.A04, r5 - r3);
        A05();
    L5:
        return r4;
    }

    static {
        A05 = new String[]{"hAKsIPREBwvb1ph2MU4g11phNTOhrko4", "fZHlxnJImuFrwRZMjWBgdoWYIrFojPHg", "C8ik00q", "cBq9Ux8kTvo4CGVS7gbnYEXe2xnQSvgt", "h1VWh76mYtGF9mOosL5WpzReHjb0yPxr", "vksan3l0tiq8e7QtqT31ToCQuT2wIfeJ", "GlsRgUvJdphSZxaGndpdzYK6LFAZFcf9", "WF39wDJVpxrezVU4gxWdxtxi"};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    /* JADX WARN: Incorrect inner types in method signature: (TK;Ljava/util/Collection<TV;>;Lcom/facebook/ads/redexgen/X/4e<TK;TV;>.WrappedCollection;)V */
    /* JADX WARN: Multi-variable type inference failed */
    public W2(@ParametricNullness final AbstractC06344e this$0, @CheckForNull Object key, Collection delegate, W2 ancestor) {
        this.A04 = this$0;
        this.A02 = key;
        this.A00 = delegate;
        this.A01 = ancestor;
        if (ancestor != null) goto L7;
        Collection<V> r3 = null;
    L5:
        this.A03 = r3;
        return;
    L7:
        r3 = ancestor.A02();
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    /* JADX WARN: Incorrect inner types in method signature: ()Lcom/facebook/ads/redexgen/X/4e<TK;TV;>.WrappedCollection; */
    @CheckForNull
    public final W2 A00() {
        return this.A01;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @ParametricNullness
    public final K A01() {
        return this.A02;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    public final Collection<V> A02() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    public final void A03() {
        if (this.A01 == null) goto L6;
        this.A01.A03();
        return;
    L6:
        AbstractC06344e.A07(this.A04).put(this.A02, this.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    public final void A04() {
        if (this.A01 == null) goto L8;
        this.A01.A04();
        if (this.A01.A02() != this.A03) goto L13;
        return;
    L13:
        throw new ConcurrentModificationException();
    L8:
        if (this.A00.isEmpty() == false) goto L14;
        Collection<V> newDelegate = (Collection) AbstractC06344e.A07(this.A04).get(this.A02);
        if (newDelegate == null) goto L15;
        this.A00 = newDelegate;
        return;
    L15:
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    public final void A05() {
        if (this.A01 == null) goto L7;
        this.A01.A05();
        return;
    L7:
        if (this.A00.isEmpty() == false) goto L9;
        AbstractC06344e.A07(this.A04).remove(this.A02);
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(@ParametricNullness V value) {
        A04();
        boolean r3 = this.A00.isEmpty();
        boolean changed = this.A00.add(value);
        if (changed == false) goto L7;
        AbstractC06344e.A00(this.A04);
        if (r3 == false) goto L7;
        A03();
    L7:
        return changed;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int r3 = size();
        if (r3 != 0) goto L5;
        return;
    L5:
        this.A00.clear();
        AbstractC06344e.A03(this.A04, r3);
        A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object o3) {
        A04();
        return this.A00.contains(o3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection<?> c3) {
        A04();
        return this.A00.containsAll(c3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @Override // java.util.Collection
    public final boolean equals(@CheckForNull Object object) {
        if (object != this) goto L5;
        return true;
    L5:
        A04();
        return this.A00.equals(object);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @Override // java.util.Collection
    public final int hashCode() {
        A04();
        return this.A00.hashCode();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        A04();
        return new W3(this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(@CheckForNull Object o3) {
        A04();
        boolean r3 = this.A00.remove(o3);
        if (r3 == false) goto L5;
        AbstractC06344e.A01(this.A04);
        A05();
    L5:
        return r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        A04();
        return this.A00.size();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    @Override // java.util.AbstractCollection
    public final String toString() {
        A04();
        return this.A00.toString();
    }
}
