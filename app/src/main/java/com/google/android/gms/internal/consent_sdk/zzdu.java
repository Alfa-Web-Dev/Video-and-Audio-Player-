package com.google.android.gms.internal.consent_sdk;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzdu extends zzdv {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzdv zzc;

    zzdu(zzdv r3, int r4, int r5) {
        Objects.requireNonNull(r3);
        this.zzc = r3;
        this.zza = r4;
        this.zzb = r5;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzdj.zza(r3, this.zzb, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return this.zzc.get(r3 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdv, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r3, int r4) {
        return zzf(r3, r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    final int zzb() {
        return (this.zzc.zzc() + this.zza) + this.zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdv
    public final zzdv zzf(int r3, int r4) {
        zzdj.zzc(r3, r4, this.zzb);
        int r5 = this.zza;
        return this.zzc.zzf(r3 + r5, r4 + r5);
    }
}
