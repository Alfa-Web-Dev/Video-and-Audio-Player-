package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.Component;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import java.io.Closeable;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Component
abstract class TransportRuntimeComponent implements Closeable {

    @Component.Builder
    interface Builder {
        Builder a(Context r3);

        TransportRuntimeComponent build();
    }

    TransportRuntimeComponent() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        d().close();
    }

    abstract EventStore d();

    abstract TransportRuntime h();
}
