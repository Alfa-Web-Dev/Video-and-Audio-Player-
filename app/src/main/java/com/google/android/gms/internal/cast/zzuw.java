package com.google.android.gms.internal.cast;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzuw extends AbstractList implements RandomAccess, zzsx {
    private final zzsx zza;

    public zzuw(zzsx r3) {
        this.zza = r3;
    }

    static /* bridge */ /* synthetic */ zzsx zza(zzuw r3) {
        return r3.zza;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        return ((zzsw) this.zza).zzf(r3);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new zzuv(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int r3) {
        return new zzuu(this, r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.cast.zzsx
    public final zzsx zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.cast.zzsx
    public final Object zze(int r3) {
        return this.zza.zze(r3);
    }

    @Override // com.google.android.gms.internal.cast.zzsx
    public final List zzh() {
        return this.zza.zzh();
    }
}
