package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class zzl implements zzq {
    private final Executor zza;
    private final Object zzb;

    @Nullable
    private OnFailureListener zzc;

    public zzl(@NonNull Executor r3, @NonNull OnFailureListener r4) {
        this.zzb = new Object();
        this.zza = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zza(@NonNull Task r3) {
        if (r3.isSuccessful() == false) goto L5;
        return;
    L5:
        if (r3.isCanceled() == true) goto L21;
        Object r4 = this.zzb;
        monitor-enter(r4);
    L12:
        th = move-exception;
        throw th;
    L9:
        if (this.zzc != null) goto L14;
        monitor-exit(r4);     // Catch: Throwable -> L12
        return;
    L14:
        monitor-exit(r4);     // Catch: Throwable -> L12
        this.zza.execute(new zzk(this, r3));
        return;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzb() {
        Object r3 = this.zzb;
        monitor-enter(r3);
        this.zzc = null;     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ Object zzc() {
        return this.zzb;
    }

    final /* synthetic */ OnFailureListener zzd() {
        return this.zzc;
    }
}
