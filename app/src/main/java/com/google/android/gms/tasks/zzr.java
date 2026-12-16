package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
final class zzr {
    private final Object zza;
    private Queue zzb;
    private boolean zzc;

    zzr() {
        this.zza = new Object();
    }

    public final void zza(@NonNull zzq r3) {
        Object r4 = this.zza;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb != null) goto L9;
        this.zzb = new ArrayDeque();     // Catch: Throwable -> L7
    L9:
        this.zzb.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
    }

    public final void zzb(@NonNull Task r3) {
        Object r4 = this.zza;
        monitor-enter(r4);
    L24:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb != null) goto L7;
    L26:
        monitor-exit(r4);     // Catch: Throwable -> L24
        return;
    L7:
        if (this.zzc == true) goto L26;
        this.zzc = true;     // Catch: Throwable -> L24
        monitor-exit(r4);     // Catch: Throwable -> L24
    L11:
        Object r5 = this.zza;
        monitor-enter(r5);
        zzq r6 = (zzq) this.zzb.poll();     // Catch: Throwable -> L18
        if (r6 == null) goto L15;
        monitor-exit(r5);     // Catch: Throwable -> L18
        r6.zza(r3);
        goto L11
    L15:
        this.zzc = false;     // Catch: Throwable -> L18
        monitor-exit(r5);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        throw th;
    }
}
