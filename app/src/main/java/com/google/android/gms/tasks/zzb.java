package com.google.android.gms.tasks;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
final class zzb extends CancellationToken {
    private final zzw zza;

    zzb() {
        this.zza = new zzw();
    }

    @Override // com.google.android.gms.tasks.CancellationToken
    public final boolean isCancellationRequested() {
        return this.zza.isComplete();
    }

    @Override // com.google.android.gms.tasks.CancellationToken
    public final CancellationToken onCanceledRequested(@NonNull OnTokenCanceledListener r3) {
        zza r4 = new zza(this, r3);
        this.zza.addOnSuccessListener(TaskExecutors.MAIN_THREAD, r4);
        return this;
    }

    public final void zza() {
        this.zza.zzb(null);
    }
}
