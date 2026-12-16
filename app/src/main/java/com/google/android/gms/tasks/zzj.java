package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class zzj implements zzq {
    private final Executor zza;
    private final Object zzb;

    @Nullable
    private OnCompleteListener zzc;

    public zzj(@NonNull Executor r3, @NonNull OnCompleteListener r4) {
        this.zzb = new Object();
        this.zza = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zza(@NonNull Task r3) {
        Object r4 = this.zzb;
        monitor-enter(r4);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc != null) goto L10;
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L10:
        monitor-exit(r4);     // Catch: Throwable -> L8
        this.zza.execute(new zzi(this, r3));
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

    final /* synthetic */ OnCompleteListener zzd() {
        return this.zzc;
    }
}
