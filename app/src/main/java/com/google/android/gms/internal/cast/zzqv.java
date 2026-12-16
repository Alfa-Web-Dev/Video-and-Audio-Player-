package com.google.android.gms.internal.cast;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zzqv extends zzqo {
    final /* synthetic */ zzqw zza;
    private final Callable zzb;

    zzqv(zzqw r3, Callable r4) {
        this.zza = r3;
        r4.getClass();
        this.zzb = r4;
    }

    @Override // com.google.android.gms.internal.cast.zzqo
    final Object zza() throws Exception {
        return this.zzb.call();
    }

    @Override // com.google.android.gms.internal.cast.zzqo
    final String zzb() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.cast.zzqo
    final void zzc(Throwable r3) {
        this.zza.zzl(r3);
    }

    @Override // com.google.android.gms.internal.cast.zzqo
    final void zzd(Object r3) {
        this.zza.zzk(r3);
    }

    @Override // com.google.android.gms.internal.cast.zzqo
    final boolean zzf() {
        return this.zza.isDone();
    }
}
