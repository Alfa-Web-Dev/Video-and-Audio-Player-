package com.facebook.ads.redexgen.X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: Add missing generic type declarations: [K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1849h3<K> implements Set<K> {
    public final /* synthetic */ AbstractC1852h6 A00;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    public C1849h3(AbstractC1852h6 r3) {
        this.A00 = r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean add(@Nullable K object) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends K> collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.A00.A0D();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean contains(@Nullable Object r3) {
        if (this.A00.A05(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        return AbstractC1852h6.A00(this.A00.A07(), collection);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object r3) {
        return AbstractC1852h6.A03(this, r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        int r3 = 0;
        int result = this.A00.A04();
        int r4 = result - 1;
    L3:
        if (r4 < 0) goto L8;
        int i3 = 0;
        Object r5 = this.A00.A0B(r4, 0);
        if (r5 == null) goto L6;
        i3 = r5.hashCode();
    L6:
        r3 = r3 + i3;
        r4 = r4 - 1;
        goto L3
    L8:
        return r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        if (this.A00.A04() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<K> iterator() {
        return new C1847h1(this.A00, 0);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object r3) {
        int r4 = this.A00.A05(r3);
        if (r4 < 0) goto L6;
        this.A00.A0E(r4);
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        return AbstractC1852h6.A01(this.A00.A07(), collection);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return AbstractC1852h6.A02(this.A00.A07(), collection);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.A00.A04();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return this.A00.A0G(0);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h3 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$KeySet */
    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] r3) {
        return (T[]) this.A00.A0H(r3, 0);
    }
}
