package com.google.android.gms.internal.location;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzew extends zzex {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzex zzc;

    zzew(zzex r3, int r4, int r5) {
        this.zzc = r3;
        this.zza = r4;
        this.zzb = r5;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzer.zzc(r3, this.zzb, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return this.zzc.get(r3 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.location.zzex, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r3, int r4) {
        return zzh(r3, r4);
    }

    @Override // com.google.android.gms.internal.location.zzeu
    @CheckForNull
    final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.location.zzeu
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    final int zzd() {
        return (this.zzc.zzc() + this.zza) + this.zzb;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.location.zzex
    public final zzex zzh(int r3, int r4) {
        zzer.zze(r3, r4, this.zzb);
        int r5 = this.zza;
        return this.zzc.zzh(r3 + r5, r4 + r5);
    }
}
