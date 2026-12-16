package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzco extends zzct {
    private final AtomicReference zza;
    private boolean zzb;

    public zzco() {
        this.zza = new AtomicReference();
    }

    public static final Object zzf(Bundle r3, Class r4) {
        if (r3 == null) goto L11;
        Object r5 = r3.get("r");
        if (r5 == null) goto L11;
        return r4.cast(r5);
    L8:
        e = move-exception;
        Log.w("AM", String.format("Unexpected object type. Expected, Received: %s, %s", new Object[]{r4.getCanonicalName(), r5.getClass().getCanonicalName()}), e);
        throw e;
    L11:
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcu
    public final void zzb(Bundle r3) {
        AtomicReference r4 = this.zza;
        monitor-enter(r4);
        r4.set(r3);     // Catch: Throwable -> L10
        this.zzb = true;     // Catch: Throwable -> L10
        this.zza.notify();     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    L10:
        th = move-exception;
        this.zza.notify();     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    }

    public final String zzc(long r3) {
        return (String) zzf(zze(r3), String.class);
    }

    public final Long zzd(long r3) {
        return (Long) zzf(zze(r3), Long.class);
    }

    public final Bundle zze(long r3) {
        AtomicReference r4 = this.zza;
        monitor-enter(r4);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb == false) goto L18;
    L13:
        Bundle r5 = (Bundle) this.zza.get();     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        return r5;
    L18:
        r4.wait(r3);     // Catch: Throwable -> L8 InterruptedException -> L10
    L11:
        return null;
    }
}
