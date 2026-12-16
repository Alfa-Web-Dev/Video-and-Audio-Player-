package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class TaskCompletionSource<TResult> {
    private final zzw zza;

    public TaskCompletionSource() {
        this.zza = new zzw();
    }

    @NonNull
    public Task<TResult> getTask() {
        return this.zza;
    }

    public void setException(@NonNull Exception r3) {
        this.zza.zzc(r3);
    }

    public void setResult(@Nullable TResult r3) {
        this.zza.zza(r3);
    }

    public boolean trySetException(@NonNull Exception r3) {
        return this.zza.zzd(r3);
    }

    public boolean trySetResult(@Nullable TResult r3) {
        return this.zza.zzb(r3);
    }

    final /* synthetic */ zzw zza() {
        return this.zza;
    }

    public TaskCompletionSource(@NonNull CancellationToken r3) {
        this.zza = new zzw();
        r3.onCanceledRequested(new zzs(this));
    }
}
