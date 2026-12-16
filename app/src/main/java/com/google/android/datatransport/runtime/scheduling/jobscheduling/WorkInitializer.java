package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class WorkInitializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f33258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventStore f33259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WorkScheduler f33260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SynchronizationGuard f33261d;

    WorkInitializer(Executor r3, EventStore r4, WorkScheduler r5, SynchronizationGuard r6) {
        this.f33258a = r3;
        this.f33259b = r4;
        this.f33260c = r5;
        this.f33261d = r6;
    }

    public static /* synthetic */ Object a(WorkInitializer r4) {
        Iterator r3 = r4.f33259b.j0().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        TransportContext r5 = (TransportContext) r3.next();
        r4.f33260c.b(r5, 1);
        goto L4
    L6:
        return null;
    }

    public static /* synthetic */ void b(final WorkInitializer r3) {
        r3.f33261d.a(new o(r3));
    }

    public void c() {
        this.f33258a.execute(new n(this));
    }
}
