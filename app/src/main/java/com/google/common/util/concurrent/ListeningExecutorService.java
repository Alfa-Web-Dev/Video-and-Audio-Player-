package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public interface ListeningExecutorService extends ExecutorService, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() {
        androidx.documentfile.provider.b.a(this);
    }

    ListenableFuture submit(Runnable r3);

    ListenableFuture submit(Runnable r3, Object r4);

    ListenableFuture submit(Callable r3);

    /* bridge */ /* synthetic */ default Future submit(Runnable r3) {
        return submit(r3);
    }

    /* bridge */ /* synthetic */ default Future submit(Runnable r3, Object r4) {
        return submit(r3, r4);
    }

    /* bridge */ /* synthetic */ default Future submit(Callable r3) {
        return submit(r3);
    }
}
