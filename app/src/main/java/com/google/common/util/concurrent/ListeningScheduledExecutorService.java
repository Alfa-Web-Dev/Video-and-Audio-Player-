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
public interface ListeningScheduledExecutorService extends ScheduledExecutorService, ListeningExecutorService, AutoCloseable {
    @Override // com.google.common.util.concurrent.ListeningExecutorService, java.lang.AutoCloseable
    /* synthetic */ default void close() {
        androidx.documentfile.provider.b.a(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    ListenableScheduledFuture schedule(Runnable r3, long r4, TimeUnit r5);

    @Override // java.util.concurrent.ScheduledExecutorService
    ListenableScheduledFuture schedule(Callable r3, long r4, TimeUnit r5);

    @Override // java.util.concurrent.ScheduledExecutorService
    /* bridge */ /* synthetic */ default ScheduledFuture schedule(Runnable r3, long r4, TimeUnit r5) {
        return schedule(r3, r4, r5);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    ListenableScheduledFuture scheduleAtFixedRate(Runnable r3, long r4, long r5, TimeUnit r6);

    @Override // java.util.concurrent.ScheduledExecutorService
    /* bridge */ /* synthetic */ default ScheduledFuture scheduleAtFixedRate(Runnable r3, long r4, long r5, TimeUnit r6) {
        return scheduleAtFixedRate(r3, r4, r5, r6);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    ListenableScheduledFuture scheduleWithFixedDelay(Runnable r3, long r4, long r5, TimeUnit r6);

    @Override // java.util.concurrent.ScheduledExecutorService
    /* bridge */ /* synthetic */ default ScheduledFuture scheduleWithFixedDelay(Runnable r3, long r4, long r5, TimeUnit r6) {
        return scheduleWithFixedDelay(r3, r4, r5, r6);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* bridge */ /* synthetic */ default ScheduledFuture schedule(Callable r3, long r4, TimeUnit r5) {
        return schedule(r3, r4, r5);
    }
}
