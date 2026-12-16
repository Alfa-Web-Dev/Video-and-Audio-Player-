package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.EventContext;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.Collections;
import java.util.Set;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class TransportRuntime implements TransportInternal {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile TransportRuntimeComponent f33118e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Clock f33119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Clock f33120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Scheduler f33121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Uploader f33122d;

    static {
    }

    TransportRuntime(Clock r3, Clock r4, Scheduler r5, Uploader r6, WorkInitializer r7) {
        this.f33119a = r3;
        this.f33120b = r4;
        this.f33121c = r5;
        this.f33122d = r6;
        r7.c();
    }

    private EventInternal b(SendRequest r5) {
        EventInternal.Builder r3 = EventInternal.a().i(this.f33119a.a()).o(this.f33120b.a()).n(r5.g()).h(new EncodedPayload(r5.b(), r5.d())).g(r5.c().a());
        if (r5.c().e() == null) goto L8;
        if (r5.c().e().a() == null) goto L8;
        r3.l(r5.c().e().a());
    L8:
        if (r5.c().b() == null) goto L19;
        EventContext r6 = r5.c().b();
        if (r6.c() == null) goto L13;
        r3.m(r6.c());
    L13:
        if (r6.a() == null) goto L16;
        r3.j(r6.a());
    L16:
        if (r6.b() == null) goto L19;
        r3.k(r6.b());
    L19:
        return r3.d();
    }

    public static TransportRuntime c() {
        TransportRuntimeComponent r3 = f33118e;
        if (r3 == null) goto L7;
        return r3.h();
    L7:
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(Destination r3) {
        if ((r3 instanceof EncodedDestination) == false) goto L7;
        return Collections.unmodifiableSet(((EncodedDestination) r3).a());
    L7:
        return Collections.singleton(Encoding.b("proto"));
    }

    public static void f(Context r3) {
        if (f33118e == null) goto L5;
        return;
    L5:
        monitor-enter(TransportRuntime.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f33118e != null) goto L11;
        f33118e = DaggerTransportRuntimeComponent.a().a(r3).build();     // Catch: Throwable -> L9
    L11:
        monitor-exit(TransportRuntime.class);     // Catch: Throwable -> L9
    }

    @Override // com.google.android.datatransport.runtime.TransportInternal
    public void a(SendRequest r4, TransportScheduleCallback r5) {
        this.f33121c.a(r4.f().f(r4.c().d()), b(r4), r5);
    }

    public Uploader e() {
        return this.f33122d;
    }

    public TransportFactory g(Destination r5) {
        return new TransportFactoryImpl(d(r5), TransportContext.a().b(r5.getName()).c(r5.getExtras()).a(), this);
    }
}
