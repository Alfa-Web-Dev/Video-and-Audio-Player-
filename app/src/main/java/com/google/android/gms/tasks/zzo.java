package com.google.android.gms.tasks;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzo implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzp zzb;

    zzo(zzp r3, Task r4) {
        this.zza = r4;
        Objects.requireNonNull(r3);
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Task r3 = this.zzb.zzc().then(this.zza.getResult());     // Catch: Exception -> L8 RuntimeExecutionException -> L10 CancellationException -> L14
        if (r3 != null) goto L6;
        this.zzb.onFailure(new NullPointerException("Continuation returned null"));
        return;
    L6:
        zzp r4 = this.zzb;
        Executor r5 = TaskExecutors.zza;
        r3.addOnSuccessListener(r5, r4);
        r3.addOnFailureListener(r5, r4);
        r3.addOnCanceledListener(r5, r4);
        return;
    L10:
        e = move-exception;
        if ((e.getCause() instanceof Exception) == false) goto L20;
        this.zzb.onFailure((Exception) e.getCause());
        return;
    L20:
        this.zzb.onFailure(e);
        return;
    L14:
        this.zzb.onCanceled();
        return;
    L8:
        e = move-exception;
        this.zzb.onFailure(e);
    }
}
