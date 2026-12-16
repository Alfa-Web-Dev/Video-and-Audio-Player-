package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface SetMultimap<K, V> extends Multimap<K, V> {
    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    /* bridge */ /* synthetic */ default Collection a(Object r3) {
        return a(r3);
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    Set a(Object r3);

    @Override // com.google.common.collect.Multimap
    /* bridge */ /* synthetic */ default Collection d() {
        return d();
    }

    @Override // com.google.common.collect.Multimap
    Set d();

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    /* bridge */ /* synthetic */ default Collection get(Object r3) {
        return get(r3);
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    Set get(Object r3);
}
