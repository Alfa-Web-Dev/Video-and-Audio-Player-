package com.google.firebase.concurrent;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public interface PausableExecutorService extends ExecutorService, PausableExecutor, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() {
        androidx.documentfile.provider.b.a(this);
    }
}
