package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import z.a;
import z.b;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultScheduler implements Scheduler {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f33202f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WorkScheduler f33203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f33204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BackendRegistry f33205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final EventStore f33206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SynchronizationGuard f33207e;

    static {
        f33202f = Logger.getLogger(TransportRuntime.class.getName());
    }

    public DefaultScheduler(Executor r3, BackendRegistry r4, WorkScheduler r5, EventStore r6, SynchronizationGuard r7) {
        this.f33204b = r3;
        this.f33205c = r4;
        this.f33203a = r5;
        this.f33206d = r6;
        this.f33207e = r7;
    }

    public static /* synthetic */ Object b(DefaultScheduler r3, TransportContext r4, EventInternal r5) {
        r3.f33206d.Q0(r4, r5);
        r3.f33203a.b(r4, 1);
        return null;
    }

    public static /* synthetic */ void c(final DefaultScheduler r3, final TransportContext r4, TransportScheduleCallback r5, EventInternal r6) {
        r3.getClass();
        TransportBackend r7 = r3.f33205c.get(r4.b());     // Catch: Exception -> L7
        if (r7 != null) goto L9;
        String r8 = String.format("Transport backend '%s' is not registered", new Object[]{r4.b()});     // Catch: Exception -> L7
        f33202f.warning(r8);     // Catch: Exception -> L7
        r5.a(new IllegalArgumentException(r8));     // Catch: Exception -> L7
        return;
    L9:
        final EventInternal r9 = r7.a(r6);     // Catch: Exception -> L7
        r3.f33207e.a(new b(r3, r4, r9));     // Catch: Exception -> L7
        r5.a(null);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        f33202f.warning("Error scheduling event " + e.getMessage());
        r5.a(e);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.Scheduler
    public void a(final TransportContext r3, final EventInternal r4, final TransportScheduleCallback r5) {
        this.f33204b.execute(new a(this, r3, r5, r4));
    }
}
