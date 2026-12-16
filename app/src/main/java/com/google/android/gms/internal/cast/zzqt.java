package com.google.android.gms.internal.cast;

import androidx.documentfile.provider.b;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzqt extends zzqq implements ScheduledExecutorService, zzqp, AutoCloseable {
    final ScheduledExecutorService zza;

    zzqt(ScheduledExecutorService r3) {
        super(r3);
        r3.getClass();
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.cast.zzqd, com.google.android.gms.internal.cast.zzqp, java.lang.AutoCloseable
    public /* synthetic */ void close() {
        b.a(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Runnable r3, long r4, TimeUnit r5) {
        zzqw r6 = zzqw.zzn(r3, null);
        return new zzqr(r6, this.zza.schedule(r6, r4, r5));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable r8, long r9, long r11, TimeUnit r13) {
        zzqs r3 = new zzqs(r8);
        return new zzqr(r3, this.zza.scheduleAtFixedRate(r3, r9, r11, r13));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable r8, long r9, long r11, TimeUnit r13) {
        zzqs r3 = new zzqs(r8);
        return new zzqr(r3, this.zza.scheduleWithFixedDelay(r3, r9, r11, r13));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable r3, long r4, TimeUnit r5) {
        zzqw r6 = new zzqw(r3);
        return new zzqr(r6, this.zza.schedule(r6, r4, r5));
    }
}
