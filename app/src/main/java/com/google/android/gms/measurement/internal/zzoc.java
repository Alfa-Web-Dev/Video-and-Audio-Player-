package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes4.dex */
public final class zzoc extends zzg {
    protected final zzob zza;
    protected final zzoa zzb;
    protected final zzny zzc;
    private Handler zzd;
    private boolean zze;

    zzoc(zzic r3) {
        super(r3);
        this.zze = true;
        this.zza = new zzob(this);
        this.zzb = new zzoa(this);
        this.zzc = new zzny(this);
    }

    @WorkerThread
    private final void zzn() {
        zzg();
        if (this.zzd != null) goto L6;
        this.zzd = new com.google.android.gms.internal.measurement.zzcn(Looper.getMainLooper());
        return;
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    protected final boolean zze() {
        return false;
    }

    @WorkerThread
    final void zzh(boolean r3) {
        zzg();
        this.zze = r3;
    }

    @WorkerThread
    final boolean zzi() {
        zzg();
        return this.zze;
    }

    final /* synthetic */ void zzj() {
        zzn();
    }

    final /* synthetic */ void zzk(long r5) {
        zzg();
        zzn();
        zzic r3 = this.zzu;
        r3.zzaV().zzk().zzb("Activity resumed, time", Long.valueOf(r5));
        if (r3.zzc().zzp(null, zzfy.zzaU) == false) goto L10;
        if (r3.zzc().zzv() == false) goto L7;
    L8:
        this.zzb.zza(r5);
    L14:
        this.zzc.zza();
        zzob r6 = this.zza;
        zzoc r7 = r6.zza;
        r7.zzg();
        if (r7.zzu.zzB() == true) goto L17;
        return;
    L17:
        r6.zzb(r7.zzu.zzaZ().currentTimeMillis(), false);
        return;
    L7:
        if (this.zze == false) goto L14;
    L10:
        if (r3.zzc().zzv() == false) goto L12;
    L13:
        this.zzb.zza(r5);
        goto L14
    L12:
        if (r3.zzd().zzn.zza() == false) goto L14;
        goto L13
    }

    final /* synthetic */ void zzl(long r5) {
        zzg();
        zzn();
        zzic r3 = this.zzu;
        r3.zzaV().zzk().zzb("Activity paused, time", Long.valueOf(r5));
        this.zzc.zzb(r5);
        if (r3.zzc().zzv() == false) goto L6;
        this.zzb.zzb(r5);
        return;
    }

    final /* synthetic */ Handler zzm() {
        return this.zzd;
    }
}
