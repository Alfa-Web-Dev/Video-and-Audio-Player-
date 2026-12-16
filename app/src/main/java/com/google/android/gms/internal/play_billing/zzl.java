package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzl extends zzd {
    zzl() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzd
    final void zza(zzm r3, zzm r4) {
        r3.zzc = r4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzd
    final void zzb(zzm r3, Thread r4) {
        r3.zzb = r4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzd
    final boolean zzc(zzo r3, zzh r4, zzh r5) {
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (r3.zzd != r4) goto L11;
        r3.zzd = r5;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return true;
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.zzd
    final boolean zzd(zzo r3, Object r4, Object r5) {
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (r3.zzc != r4) goto L11;
        r3.zzc = r5;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return true;
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.zzd
    final boolean zze(zzo r3, zzm r4, zzm r5) {
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (r3.zze != r4) goto L11;
        r3.zze = r5;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return true;
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return false;
    }
}
