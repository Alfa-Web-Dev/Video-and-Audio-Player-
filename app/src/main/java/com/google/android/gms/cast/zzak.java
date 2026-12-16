package com.google.android.gms.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzak implements Runnable {
    final /* synthetic */ CastRemoteDisplayLocalService.NotificationSettings zza;
    final /* synthetic */ CastRemoteDisplayLocalService zzb;

    zzak(CastRemoteDisplayLocalService r3, CastRemoteDisplayLocalService.NotificationSettings r4) {
        this.zzb = r3;
        this.zza = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CastRemoteDisplayLocalService.zzq(this.zzb, this.zza);
    }
}
