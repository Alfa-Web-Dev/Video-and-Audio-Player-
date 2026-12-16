package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingTable<R, C, V> extends ForwardingObject implements Table<R, C, V> {
    protected ForwardingTable() {
    }

    @Override // com.google.common.collect.Table
    public Set F0() {
        return Y0().F0();
    }

    protected abstract Table Y0();

    @Override // com.google.common.collect.Table
    public void clear() {
        Y0().clear();
    }

    @Override // com.google.common.collect.Table
    public boolean containsValue(Object r3) {
        return Y0().containsValue(r3);
    }

    @Override // com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Y0();
    }

    @Override // com.google.common.collect.Table
    public boolean equals(Object r3) {
        if (r3 != this) goto L4;
        return true;
    L4:
        if (Y0().equals(r3) == true) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // com.google.common.collect.Table
    public int hashCode() {
        return Y0().hashCode();
    }

    @Override // com.google.common.collect.Table
    public Map k() {
        return Y0().k();
    }

    @Override // com.google.common.collect.Table
    public Map p() {
        return Y0().p();
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return Y0().size();
    }

    @Override // com.google.common.collect.Table
    public Collection values() {
        return Y0().values();
    }
}
