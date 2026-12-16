package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class WorkInitializer_Factory implements Factory<WorkInitializer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f33262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f33263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f33264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f33265d;

    public WorkInitializer_Factory(Provider r3, Provider r4, Provider r5, Provider r6) {
        this.f33262a = r3;
        this.f33263b = r4;
        this.f33264c = r5;
        this.f33265d = r6;
    }

    public static WorkInitializer_Factory a(Provider r3, Provider r4, Provider r5, Provider r6) {
        return new WorkInitializer_Factory(r3, r4, r5, r6);
    }

    public static WorkInitializer c(Executor r3, EventStore r4, WorkScheduler r5, SynchronizationGuard r6) {
        return new WorkInitializer(r3, r4, r5, r6);
    }

    public WorkInitializer b() {
        return c((Executor) this.f33262a.get(), (EventStore) this.f33263b.get(), (WorkScheduler) this.f33264c.get(), (SynchronizationGuard) this.f33265d.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
