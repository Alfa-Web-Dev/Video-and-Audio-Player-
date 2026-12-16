package com.facebook.ads.redexgen.X;

import com.google.common.collect.ParametricNullness;
import java.util.ListIterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C07679y<V> extends AbstractC06344e<K, V>.WrappedCollection.WrappedIterator implements ListIterator<V> {
    public final /* synthetic */ C07669x A00;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9y != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList$WrappedListIterator */
    public C07679y(final C07669x this$1) {
        this.A00 = this$1;
        super(this$1);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9y != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList$WrappedListIterator */
    public C07679y(final C07669x this$1, int index) {
        this.A00 = this$1;
        super(this$1, this$1.A06().listIterator(index));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9y != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList$WrappedListIterator */
    private ListIterator<V> A00() {
        return (ListIterator) A02();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9y != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList$WrappedListIterator */
    @Override // java.util.ListIterator
    public final void add(@ParametricNullness V value) {
        boolean r3 = this.A00.isEmpty();
        A00().add(value);
        AbstractC06344e.A00(this.A00.A00);
        if (r3 == false) goto L6;
        this.A00.A03();
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9y != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList$WrappedListIterator */
    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return A00().hasPrevious();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9y != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList$WrappedListIterator */
    @Override // java.util.ListIterator
    public final int nextIndex() {
        return A00().nextIndex();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9y != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList$WrappedListIterator */
    @Override // java.util.ListIterator
    @ParametricNullness
    public final V previous() {
        return A00().previous();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9y != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList$WrappedListIterator */
    @Override // java.util.ListIterator
    public final int previousIndex() {
        return A00().previousIndex();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9y != com.google.common.collect.AbstractMapBasedMultimap<K, V>$WrappedList$WrappedListIterator */
    @Override // java.util.ListIterator
    public final void set(@ParametricNullness V value) {
        A00().set(value);
    }
}
