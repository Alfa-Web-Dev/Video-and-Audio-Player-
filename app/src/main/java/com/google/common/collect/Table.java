package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public interface Table<R, C, V> {

    public interface Cell<R, C, V> {
        Object d();

        Object g();

        Object getValue();
    }

    Set F0();

    void clear();

    boolean containsValue(Object r3);

    boolean equals(Object r3);

    int hashCode();

    Map k();

    Map p();

    int size();

    Collection values();
}
