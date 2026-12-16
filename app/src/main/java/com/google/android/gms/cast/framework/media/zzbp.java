package com.google.android.gms.cast.framework.media;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzbp {
    final /* synthetic */ RemoteMediaClient zza;
    private final Set zzb;
    private final long zzc;
    private final Runnable zzd;
    private boolean zze;

    public zzbp(RemoteMediaClient r3, long r4) {
        this.zza = r3;
        this.zzb = new HashSet();
        this.zzc = r4;
        this.zzd = new zzbo(this, r3);
    }

    static /* bridge */ /* synthetic */ long zza(zzbp r3) {
        return r3.zzc;
    }

    static /* bridge */ /* synthetic */ Set zzc(zzbp r3) {
        return r3.zzb;
    }

    public final long zzb() {
        return this.zzc;
    }

    public final void zzd(RemoteMediaClient.ProgressListener r3) {
        this.zzb.add(r3);
    }

    public final void zze(RemoteMediaClient.ProgressListener r3) {
        this.zzb.remove(r3);
    }

    public final void zzf() {
        RemoteMediaClient.zzb(this.zza).removeCallbacks(this.zzd);
        this.zze = true;
        RemoteMediaClient.zzb(this.zza).postDelayed(this.zzd, this.zzc);
    }

    public final void zzg() {
        RemoteMediaClient.zzb(this.zza).removeCallbacks(this.zzd);
        this.zze = false;
    }

    public final boolean zzh() {
        if (this.zzb.isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzi() {
        return this.zze;
    }
}
