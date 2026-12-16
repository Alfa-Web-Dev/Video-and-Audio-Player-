package com.google.android.datatransport.runtime.scheduling.persistence;

import androidx.annotation.WorkerThread;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
@WorkerThread
public interface EventStore extends Closeable {
    Iterable G0(TransportContext r3);

    PersistedEvent Q0(TransportContext r3, EventInternal r4);

    void d0(Iterable r3);

    Iterable j0();

    int u();

    void v(TransportContext r3, long r4);

    long x0(TransportContext r3);

    boolean y0(TransportContext r3);

    void z0(Iterable r3);
}
