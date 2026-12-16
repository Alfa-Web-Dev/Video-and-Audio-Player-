package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class DefaultScheduler_Factory implements Factory<DefaultScheduler> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f33208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f33209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f33210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f33211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f33212e;

    public DefaultScheduler_Factory(Provider r3, Provider r4, Provider r5, Provider r6, Provider r7) {
        this.f33208a = r3;
        this.f33209b = r4;
        this.f33210c = r5;
        this.f33211d = r6;
        this.f33212e = r7;
    }

    public static DefaultScheduler_Factory a(Provider r6, Provider r7, Provider r8, Provider r9, Provider r10) {
        return new DefaultScheduler_Factory(r6, r7, r8, r9, r10);
    }

    public static DefaultScheduler c(Executor r6, BackendRegistry r7, WorkScheduler r8, EventStore r9, SynchronizationGuard r10) {
        return new DefaultScheduler(r6, r7, r8, r9, r10);
    }

    public DefaultScheduler b() {
        return c((Executor) this.f33208a.get(), (BackendRegistry) this.f33209b.get(), (WorkScheduler) this.f33210c.get(), (EventStore) this.f33211d.get(), (SynchronizationGuard) this.f33212e.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
