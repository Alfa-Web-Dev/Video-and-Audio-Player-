package com.google.android.gms.internal.cast;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzul extends AbstractSet {
    final /* synthetic */ zzun zza;

    /* synthetic */ zzul(zzun r3, zzuk r4) {
        this.zza = r3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        Map.Entry r4 = (Map.Entry) r3;
        if (contains(r4) == true) goto L6;
        this.zza.zze((Comparable) r4.getKey(), r4.getValue());
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object r4) {
        Map.Entry r5 = (Map.Entry) r4;
        Object r3 = this.zza.get(r5.getKey());
        Object r6 = r5.getValue();
        if (r3 != r6) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
    L9:
        return false;
    L7:
        if (r3.equals(r6) == false) goto L9;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzuj(this.zza, null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object r3) {
        Map.Entry r4 = (Map.Entry) r3;
        if (contains(r4) == false) goto L6;
        this.zza.remove(r4.getKey());
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }
}
