package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfq extends zzfl {
    private final transient zzfk zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    zzfq(zzfk r3, Object[] r4, int r5, int r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r6;
    }

    static /* bridge */ /* synthetic */ int zzm(zzfq r3) {
        return r3.zzc;
    }

    static /* bridge */ /* synthetic */ Object[] zzn(zzfq r3) {
        return r3.zzb;
    }

    @Override // com.google.android.gms.internal.cast.zzfd, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object r4) {
        if ((r4 instanceof Map.Entry) == false) goto L10;
        Map.Entry r5 = (Map.Entry) r4;
        Object r3 = r5.getKey();
        Object r6 = r5.getValue();
        if (r6 == null) goto L10;
        if (r6.equals(this.zza.get(r3)) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.cast.zzfl, com.google.android.gms.internal.cast.zzfd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzd().zzl(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final int zza(Object[] r3, int r4) {
        return zzd().zza(r3, 0);
    }

    @Override // com.google.android.gms.internal.cast.zzfl, com.google.android.gms.internal.cast.zzfd
    public final zzfx zze() {
        return zzd().zzl(0);
    }

    @Override // com.google.android.gms.internal.cast.zzfd
    final boolean zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.cast.zzfl
    final zzfh zzi() {
        return new zzfp(this);
    }
}
