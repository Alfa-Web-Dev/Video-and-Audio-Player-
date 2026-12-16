package com.google.android.gms.internal.play_billing;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
final class zzt implements zzdk {
    final WeakReference zza;
    private final zzo zzb;

    zzt(zzp r3) {
        this.zzb = new zzs(this);
        this.zza = new WeakReference(r3);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r3) {
        zzp r4 = (zzp) this.zza.get();
        boolean r5 = this.zzb.cancel(r3);
        if (r5 == false) goto L7;
        if (r4 == null) goto L8;
        r4.zza();
        return true;
    L8:
        return r5;
    L7:
        return r5;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException, ExecutionException {
        return this.zzb.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.zzb.zzc instanceof zze;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.zzb.isDone();
    }

    public final String toString() {
        return this.zzb.toString();
    }

    final boolean zza(Object r3) {
        return this.zzb.zzd(r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdk
    public final void zzb(@NonNull Runnable r3, @NonNull Executor r4) {
        this.zzb.zzb(r3, r4);
    }

    final boolean zzc(Throwable r4) {
        zzg r3 = new zzg(r4);
        zzd r5 = zzo.zzb;
        zzo r6 = this.zzb;
        if (r5.zzd(r6, null, r3) == false) goto L6;
        zzo.zzc(r6);
        return true;
    L6:
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long r3, @NonNull TimeUnit r4) throws InterruptedException, ExecutionException, TimeoutException {
        return this.zzb.get(r3, r4);
    }
}
