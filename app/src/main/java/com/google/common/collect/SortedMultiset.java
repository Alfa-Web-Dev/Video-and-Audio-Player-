package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface SortedMultiset<E> extends SortedMultisetBridge<E>, SortedIterable<E> {
    SortedMultiset B();

    SortedMultiset C0(Object r3, BoundType r4, Object r5, BoundType r6);

    SortedMultiset M0(Object r3, BoundType r4);

    SortedMultiset O(Object r3, BoundType r4);

    Comparator comparator();

    @Override // com.google.common.collect.SortedMultisetBridge, com.google.common.collect.Multiset
    NavigableSet elementSet();

    @Override // com.google.common.collect.SortedMultisetBridge, com.google.common.collect.Multiset
    /* bridge */ /* synthetic */ default Set elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.Multiset
    Set entrySet();

    Multiset.Entry firstEntry();

    Multiset.Entry lastEntry();

    Multiset.Entry pollFirstEntry();

    Multiset.Entry pollLastEntry();

    @Override // com.google.common.collect.SortedMultisetBridge, com.google.common.collect.Multiset
    /* bridge */ /* synthetic */ default SortedSet elementSet() {
        return elementSet();
    }
}
