package com.facebook.ads.redexgen.X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1848h2<K, V> implements Set<Map.Entry<K, V>> {
    public final /* synthetic */ AbstractC1852h6 A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends Map.Entry<K, V>> r6) {
        int r4 = this.A00.A04();
        Iterator<? extends Map.Entry<K, V>> r3 = r6.iterator();
    L4:
        if (r3.hasNext() == false) goto L7;
        Map.Entry<K, V> r5 = r3.next();
        this.A00.A0F(r5.getKey(), r5.getValue());
        goto L4
    L7:
        if (r4 == this.A00.A04()) goto L10;
        return true;
    L10:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    public C1848h2(AbstractC1852h6 r3) {
        this.A00 = r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    private final boolean A00(@Nullable Map.Entry<K, V> object) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(@Nullable Object r3) {
        A00((Map.Entry) r3);
        throw null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.A00.A0D();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean contains(@Nullable Object r5) {
        if ((r5 instanceof Map.Entry) == true) goto L5;
        return false;
    L5:
        Map.Entry r6 = (Map.Entry) r5;
        int index = this.A00.A05(r6.getKey());
        if (index >= 0) goto L8;
        return false;
    L8:
        Object foundVal = this.A00.A0B(index, 1);
        return AbstractC1845gz.A04(foundVal, r6.getValue());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        Iterator<?> r3 = collection.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (contains(r3.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object r3) {
        return AbstractC1852h6.A03(this, r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        int r6 = 0;
        int r5 = this.A00.A04() - 1;
    L3:
        if (r5 < 0) goto L11;
        int r3 = 0;
        Object r4 = this.A00.A0B(r5, 0);
        Object r7 = this.A00.A0B(r5, 1);
        if (r4 != null) goto L10;
        int result = 0;
    L7:
        if (r7 == null) goto L8;
        r3 = r7.hashCode();
    L8:
        r6 = r6 + (r3 ^ result);
        r5 = r5 - 1;
        goto L3
    L10:
        result = r4.hashCode();
        goto L7
    L11:
        return r6;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        if (this.A00.A04() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new C1850h4(this.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object r3) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.A00.A04();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h2 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$EntrySet */
    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] array) {
        throw new UnsupportedOperationException();
    }
}
