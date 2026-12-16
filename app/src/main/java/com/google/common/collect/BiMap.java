package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface BiMap<K, V> extends Map<K, V> {
    BiMap X();

    /* bridge */ /* synthetic */ default Collection values() {
        return values();
    }

    @Override // java.util.Map
    Set values();
}
