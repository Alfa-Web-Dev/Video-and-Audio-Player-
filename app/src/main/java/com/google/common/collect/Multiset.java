package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface Multiset<E> extends Collection<E> {

    public interface Entry<E> {
        int getCount();

        Object i();

        String toString();
    }

    int E0(Object r3, int r4);

    boolean K(Object r3, int r4, int r5);

    boolean contains(Object r3);

    @Override // java.util.Collection
    boolean containsAll(Collection r3);

    int count(Object r3);

    Set elementSet();

    Set entrySet();

    boolean equals(Object r3);

    int hashCode();

    int i0(Object r3, int r4);

    Iterator iterator();

    boolean remove(Object r3);

    int size();

    int t(Object r3, int r4);
}
