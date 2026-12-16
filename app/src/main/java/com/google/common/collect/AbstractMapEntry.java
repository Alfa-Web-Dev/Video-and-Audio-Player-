package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMapEntry<K, V> implements Map.Entry<K, V> {
    AbstractMapEntry() {
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object r4) {
        if ((r4 instanceof Map.Entry) == false) goto L10;
        Map.Entry r5 = (Map.Entry) r4;
        if (Objects.a(getKey(), r5.getKey()) == false) goto L10;
        if (Objects.a(getValue(), r5.getValue()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.util.Map.Entry
    public abstract Object getKey();

    @Override // java.util.Map.Entry
    public abstract Object getValue();

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object r3 = getKey();
        Object r4 = getValue();
        int r5 = 0;
        if (r3 != null) goto L5;
        int r6 = 0;
    L6:
        if (r4 == null) goto L10;
        r5 = r4.hashCode();
    L10:
        return r6 ^ r5;
    L5:
        r6 = r3.hashCode();
        goto L6
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object r3) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return getKey() + "=" + getValue();
    }
}
