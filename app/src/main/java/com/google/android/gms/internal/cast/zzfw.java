package com.google.android.gms.internal.cast;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfw extends zzfl {
    final transient Object zza;

    zzfw(Object r3) {
        r3.getClass();
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.cast.zzfd, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object r3) {
        return this.zza.equals(r3);
    }

    @Override // com.google.android.gms.internal.cast.zzfl, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // com.google.android.gms.internal.cast.zzfl, com.google.android.gms.internal.cast.zzfd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzfm(this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.zza.toString() + "]";
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final int zza(Object[] r3, int r4) {
        r3[0] = this.zza;
        return 1;
    }

    @Override // com.google.android.gms.internal.cast.zzfl, com.google.android.gms.internal.cast.zzfd
    public final zzfh zzd() {
        Object r3 = this.zza;
        int r4 = zzfh.zzd;
        Object[] r5 = {r3};
        zzfn.zzb(r5, 1);
        return zzfh.zzi(r5, 1);
    }

    @Override // com.google.android.gms.internal.cast.zzfl, com.google.android.gms.internal.cast.zzfd
    public final zzfx zze() {
        return new zzfm(this.zza);
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final boolean zzf() {
        throw null;
    }
}
