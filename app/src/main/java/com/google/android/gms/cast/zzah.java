package com.google.android.gms.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzah implements Runnable {
    final /* synthetic */ CastRemoteDisplayLocalService zza;

    zzah(CastRemoteDisplayLocalService r3) {
        this.zza = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CastRemoteDisplayLocalService r3 = this.zza;
        CastRemoteDisplayLocalService.zzm(r3, "onCreate after delay. The local service been started: " + CastRemoteDisplayLocalService.zzs(r3));
        CastRemoteDisplayLocalService r4 = this.zza;
        if (CastRemoteDisplayLocalService.zzs(r4) == true) goto L6;
        CastRemoteDisplayLocalService.zzn(r4, "The local service has not been been started, stopping it");
        this.zza.stopSelf();
        return;
    }
}
