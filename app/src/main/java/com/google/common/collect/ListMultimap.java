package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface ListMultimap<K, V> extends Multimap<K, V> {
    /* bridge */ /* synthetic */ default Collection a(Object r3) {
        return a(r3);
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    List a(Object r3);

    /* bridge */ /* synthetic */ default Collection get(Object r3) {
        return get(r3);
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    List get(Object r3);
}
