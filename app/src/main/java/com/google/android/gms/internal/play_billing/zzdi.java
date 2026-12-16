package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
final class zzdi implements zzdk {
    private static final zzdj zza = null;
    private final Object zzb;

    static {
        zza = new zzdj(zzdi.class);
    }

    zzdi(Object r3) {
        this.zzb = r3;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r3) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.zzb;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        Object r3 = this.zzb;
        return super.toString() + "[status=SUCCESS, result=[" + r3.toString() + "]]";
    }

    @Override // com.google.android.gms.internal.play_billing.zzdk
    public final void zzb(Runnable r8, Executor r9) {
        zzbl.zzc(r9, "Executor was null.");
        r9.execute(r8);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        zza.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", "RuntimeException while executing runnable " + r8.toString() + " with executor " + String.valueOf(r9), e);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long r3, TimeUnit r4) throws ExecutionException {
        r4.getClass();
        return this.zzb;
    }
}
