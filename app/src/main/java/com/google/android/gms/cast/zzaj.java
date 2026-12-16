package com.google.android.gms.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzaj implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ CastRemoteDisplayLocalService zzb;

    zzaj(CastRemoteDisplayLocalService r3, boolean r4) {
        this.zzb = r3;
        this.zza = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CastRemoteDisplayLocalService.zzp(this.zzb, this.zza);
    }
}
