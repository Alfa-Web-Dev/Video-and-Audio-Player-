package com.google.android.gms.internal.cast;

import androidx.documentfile.provider.b;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public interface zzqp extends ExecutorService, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() {
        b.a(this);
    }
}
