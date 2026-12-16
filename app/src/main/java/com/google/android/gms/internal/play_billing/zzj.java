package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
final class zzj extends zzd {
    final AtomicReferenceFieldUpdater zza;
    final AtomicReferenceFieldUpdater zzb;
    final AtomicReferenceFieldUpdater zzc;
    final AtomicReferenceFieldUpdater zzd;
    final AtomicReferenceFieldUpdater zze;

    zzj(AtomicReferenceFieldUpdater r3, AtomicReferenceFieldUpdater r4, AtomicReferenceFieldUpdater r5, AtomicReferenceFieldUpdater r6, AtomicReferenceFieldUpdater r7) {
        super(null);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
    }

    @Override // com.google.android.gms.internal.play_billing.zzd
    final void zza(zzm r3, zzm r4) {
        this.zzb.lazySet(r3, r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzd
    final void zzb(zzm r3, Thread r4) {
        this.zza.lazySet(r3, r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzd
    final boolean zzc(zzo r3, zzh r4, zzh r5) {
        return zzi.zza(this.zzd, r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.play_billing.zzd
    final boolean zzd(zzo r3, Object r4, Object r5) {
        return zzi.zza(this.zze, r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.play_billing.zzd
    final boolean zze(zzo r3, zzm r4, zzm r5) {
        return zzi.zza(this.zzc, r3, r4, r5);
    }
}
