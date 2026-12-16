package com.google.android.gms.internal.fido;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzas extends zzat {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzat zzc;

    zzas(zzat r3, int r4, int r5) {
        this.zzc = r3;
        this.zza = r4;
        this.zzb = r5;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzam.zza(r3, this.zzb, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return this.zzc.get(r3 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.fido.zzat, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r3, int r4) {
        return zzf(r3, r4);
    }

    @Override // com.google.android.gms.internal.fido.zzaq
    final int zzb() {
        return (this.zzc.zzc() + this.zza) + this.zzb;
    }

    @Override // com.google.android.gms.internal.fido.zzaq
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.fido.zzaq
    @CheckForNull
    final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.fido.zzat
    public final zzat zzf(int r3, int r4) {
        zzam.zze(r3, r4, this.zzb);
        zzat r5 = this.zzc;
        int r6 = this.zza;
        return r5.zzf(r3 + r6, r4 + r6);
    }
}
