package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class zzae<T> implements zzab<T> {
    private final Object zza;
    private final int zzb;
    private final zzw zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private Exception zzg;
    private boolean zzh;

    public zzae(int r3, zzw r4) {
        this.zza = new Object();
        this.zzb = r3;
        this.zzc = r4;
    }

    private final void zza() {
        int r3 = (this.zzd + this.zze) + this.zzf;
        int r4 = this.zzb;
        if (r3 == r4) goto L5;
        return;
    L5:
        if (this.zzg == null) goto L9;
        zzw r5 = this.zzc;
        int r6 = this.zze;
        int r7 = String.valueOf(r6).length();
        StringBuilder r8 = new StringBuilder(((r7 + 8) + String.valueOf(r4).length()) + 24);
        r8.append(r6);
        r8.append(" out of ");
        r8.append(r4);
        r8.append(" underlying tasks failed");
        r5.zzc(new ExecutionException(r8.toString(), this.zzg));
        return;
    L9:
        if (this.zzh == false) goto L12;
        this.zzc.zze();
        return;
    L12:
        this.zzc.zza(null);
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        Object r3 = this.zza;
        monitor-enter(r3);
        this.zzf++;     // Catch: Throwable -> L7
        this.zzh = true;     // Catch: Throwable -> L7
        zza();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(@NonNull Exception r3) {
        Object r4 = this.zza;
        monitor-enter(r4);
        this.zze++;     // Catch: Throwable -> L7
        this.zzg = r3;     // Catch: Throwable -> L7
        zza();     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(T r3) {
        Object r4 = this.zza;
        monitor-enter(r4);
        this.zzd++;     // Catch: Throwable -> L7
        zza();     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
