package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class WrappingScheduledExecutorService extends WrappingExecutorService implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ScheduledExecutorService f38356b;

    @Override // com.google.common.util.concurrent.WrappingExecutorService, java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.documentfile.provider.b.a(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable r3, long r4, TimeUnit r5) {
        return this.f38356b.schedule(b(r3), r4, r5);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable r8, long r9, long r11, TimeUnit r13) {
        return this.f38356b.scheduleAtFixedRate(b(r8), r9, r11, r13);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable r8, long r9, long r11, TimeUnit r13) {
        return this.f38356b.scheduleWithFixedDelay(b(r8), r9, r11, r13);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable r3, long r4, TimeUnit r5) {
        return this.f38356b.schedule(c(r3), r4, r5);
    }
}
