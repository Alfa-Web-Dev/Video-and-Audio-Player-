package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface Multimap<K, V> {
    Multiset I();

    Map P0();

    boolean R0(Object r3, Object r4);

    Collection a(Object r3);

    void clear();

    boolean containsKey(Object r3);

    boolean containsValue(Object r3);

    Collection d();

    boolean equals(Object r3);

    Collection get(Object r3);

    int hashCode();

    boolean isEmpty();

    Set keySet();

    boolean put(Object r3, Object r4);

    boolean remove(Object r3, Object r4);

    int size();

    Collection values();
}
