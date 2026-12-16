package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMapEntry<K, V> extends ForwardingObject implements Map.Entry<K, V> {
    protected ForwardingMapEntry() {
    }

    protected abstract Map.Entry Y0();

    @Override // com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Y0();
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object r3) {
        return Y0().equals(r3);
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return Y0().getKey();
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return Y0().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return Y0().hashCode();
    }

    public Object setValue(Object r3) {
        return Y0().setValue(r3);
    }

    protected boolean standardEquals(Object r4) {
        if ((r4 instanceof Map.Entry) == false) goto L10;
        Map.Entry r5 = (Map.Entry) r4;
        if (Objects.a(getKey(), r5.getKey()) == false) goto L10;
        if (Objects.a(getValue(), r5.getValue()) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
