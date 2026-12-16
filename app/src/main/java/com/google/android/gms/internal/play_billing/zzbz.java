package com.google.android.gms.internal.play_billing;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzbz extends zzca {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzca zzc;

    zzbz(zzca r3, int r4, int r5) {
        Objects.requireNonNull(r3);
        this.zzc = r3;
        this.zza = r4;
        this.zzb = r5;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzbl.zza(r3, this.zzb, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return this.zzc.get(r3 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzca, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r3, int r4) {
        return zzh(r3, r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final int zzb() {
        return (this.zzc.zzc() + this.zza) + this.zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    final Object[] zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.gms.internal.play_billing.zzca
    public final zzca zzh(int r3, int r4) {
        zzbl.zzd(r3, r4, this.zzb);
        int r5 = this.zza;
        return this.zzc.zzh(r3 + r5, r4 + r5);
    }
}
