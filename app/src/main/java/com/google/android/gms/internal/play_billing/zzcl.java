package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzcl extends zzcf {
    private final transient zzcd zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    zzcl(zzcd r3, Object[] r4, int r5, int r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r6;
    }

    static /* bridge */ /* synthetic */ int zzm(zzcl r3) {
        return r3.zzc;
    }

    static /* bridge */ /* synthetic */ Object[] zzn(zzcl r3) {
        return r3.zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object r4) {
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

    @Override // com.google.android.gms.internal.play_billing.zzcf, com.google.android.gms.internal.play_billing.zzbx, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzd().zzn(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final int zza(Object[] r3, int r4) {
        return zzd().zza(r3, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzcf, com.google.android.gms.internal.play_billing.zzbx
    public final zzcs zze() {
        return zzd().zzn(0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final boolean zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcf
    final zzca zzi() {
        return new zzck(this);
    }
}
