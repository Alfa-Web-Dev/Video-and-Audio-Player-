package com.facebook.ads.redexgen.X;

import com.google.common.collect.ParametricNullness;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C07669x<V> extends AbstractC06344e<K, V>.WrappedCollection implements List<V> {
    public static String[] A01;
    public final /* synthetic */ AbstractC06344e A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // java.util.List
    public final boolean addAll(int index, Collection<? extends V> c3) {
        if (c3.isEmpty() == false) goto L10;
        String[] r3 = A01;
        String r4 = r3[5];
        String r5 = r3[7];
        if (r4.length() != r5.length()) goto L7;
        String[] r6 = A01;
        r6[5] = "3Anz8TE5XMZeXm";
        r6[7] = "28afxSHAwq7bUv";
        return false;
    L7:
        throw new RuntimeException();
    L10:
        int r7 = size();
        boolean r8 = A06().addAll(index, c3);
        if (r8 == false) goto L15;
        int r9 = A02().size();
        AbstractC06344e.A02(this.A00, r9 - r7);
        if (r7 != 0) goto L15;
        A03();
    L15:
        return r8;
    }

    static {
        A01 = new String[]{"yqiMvUs1v7eVluXRUxsEyPEsBjsKjM5l", "OXPfcqd4GeIxC6iUCtvWyfUHbt36pBie", "sM6yaTXzMiDSK7ONVrY0vOid0gAsyXBa", "A8UY2RcLB4Vmv23vg0I8MPnUhN", "EQDms4pnRjFW6iPAffoEoOHe6uiWZ", "1OXOubA3adqIwS", "7KHC7W8Of3", "P6tltmPTrk6wEN"};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W2 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedCollection */
    /* JADX WARN: Incorrect inner types in method signature: (TK;Ljava/util/List<TV;>;Lcom/facebook/ads/redexgen/X/4e<TK;TV;>.WrappedCollection;)V */
    public C07669x(@ParametricNullness final AbstractC06344e this$0, @CheckForNull Object key, List delegate, W2 ancestor) {
        this.A00 = this$0;
        super(this$0, key, delegate, ancestor);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    public final List<V> A06() {
        return (List) A02();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    @Override // java.util.List
    public final void add(@ParametricNullness int index, V element) {
        A04();
        boolean r3 = A02().isEmpty();
        A06().add(index, element);
        AbstractC06344e.A00(this.A00);
        if (r3 == false) goto L6;
        A03();
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    @Override // java.util.List
    @ParametricNullness
    public final V get(int index) {
        A04();
        return A06().get(index);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    @Override // java.util.List
    public final int indexOf(@CheckForNull Object o3) {
        A04();
        return A06().indexOf(o3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object o3) {
        A04();
        return A06().lastIndexOf(o3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    @Override // java.util.List
    public final ListIterator<V> listIterator() {
        A04();
        return new C07679y(this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    @Override // java.util.List
    public final ListIterator<V> listIterator(int index) {
        A04();
        return new C07679y(this, index);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    @Override // java.util.List
    @ParametricNullness
    public final V remove(int index) {
        A04();
        V r3 = A06().remove(index);
        AbstractC06344e.A01(this.A00);
        A05();
        return r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    @Override // java.util.List
    @ParametricNullness
    public final V set(@ParametricNullness int index, V element) {
        A04();
        return A06().set(index, element);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9x != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList */
    @Override // java.util.List
    public final List<V> subList(int fromIndex, int toIndex) {
        A04();
        AbstractC06344e r3 = this.A00;
        Object r4 = A01();
        List<V> r5 = A06().subList(fromIndex, toIndex);
        if (A00() != null) goto L7;
        W2 r6 = this;
    L6:
        return r3.A0H(r4, r5, r6);
    L7:
        r6 = A00();
        goto L6
    }
}
