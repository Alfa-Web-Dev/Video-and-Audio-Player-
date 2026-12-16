package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzp<TResult, TContinuationResult> implements OnSuccessListener<TContinuationResult>, OnFailureListener, OnCanceledListener, zzq {
    private final Executor zza;
    private final SuccessContinuation zzb;
    private final zzw zzc;

    public zzp(@NonNull Executor r3, @NonNull SuccessContinuation r4, @NonNull zzw r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.zzc.zze();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(@NonNull Exception r3) {
        this.zzc.zzc(r3);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(TContinuationResult r3) {
        this.zzc.zza(r3);
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zza(@NonNull Task r3) {
        zzo r4 = new zzo(this, r3);
        this.zza.execute(r4);
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzb() {
        throw new UnsupportedOperationException();
    }

    final /* synthetic */ SuccessContinuation zzc() {
        return this.zzb;
    }
}
