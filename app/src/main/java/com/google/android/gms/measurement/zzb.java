package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzjp;
import com.google.android.gms.measurement.internal.zzjq;
import com.google.android.gms.measurement.internal.zzlk;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzb extends zzc {
    private final zzlk zza;

    public zzb(zzlk r3) {
        super(null);
        Preconditions.checkNotNull(r3);
        this.zza = r3;
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zza(String r3, String r4, Bundle r5) {
        this.zza.zza(r3, r4, r5);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzb(String r7, String r8, Bundle r9, long r10) {
        this.zza.zzb(r7, r8, r9, r10);
    }

    @Override // com.google.android.gms.measurement.zzc
    public final Map zzc(boolean r3) {
        return this.zza.zzd(null, null, r3);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final Map zzd(String r3, String r4, boolean r5) {
        return this.zza.zzd(r3, r4, r5);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zze(zzjp r3) {
        this.zza.zze(r3);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzf(zzjq r3) {
        this.zza.zzf(r3);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzg(zzjq r3) {
        this.zza.zzg(r3);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final String zzh() {
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final String zzi() {
        return this.zza.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final String zzj() {
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final String zzk() {
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final long zzl() {
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzm(String r3) {
        this.zza.zzm(r3);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzn(String r3) {
        this.zza.zzn(r3);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzo(Bundle r3) {
        this.zza.zzo(r3);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzp(String r3, String r4, Bundle r5) {
        this.zza.zzp(r3, r4, r5);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final List zzq(String r3, String r4) {
        return this.zza.zzq(r3, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final int zzr(String r3) {
        return this.zza.zzr(r3);
    }

    @Override // com.google.android.gms.measurement.zzc
    public final Boolean zzs() {
        return (Boolean) this.zza.zzx(4);
    }

    @Override // com.google.android.gms.measurement.zzc
    public final Integer zzt() {
        return (Integer) this.zza.zzx(3);
    }

    @Override // com.google.android.gms.measurement.zzc
    public final String zzu() {
        return (String) this.zza.zzx(0);
    }

    @Override // com.google.android.gms.measurement.zzc
    public final Long zzv() {
        return (Long) this.zza.zzx(1);
    }

    @Override // com.google.android.gms.measurement.zzc
    public final Double zzw() {
        return (Double) this.zza.zzx(2);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final Object zzx(int r3) {
        return this.zza.zzx(r3);
    }
}
