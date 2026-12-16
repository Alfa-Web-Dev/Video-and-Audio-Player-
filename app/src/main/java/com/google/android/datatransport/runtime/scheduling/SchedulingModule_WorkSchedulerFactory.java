package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class SchedulingModule_WorkSchedulerFactory implements Factory<WorkScheduler> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f33214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f33215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f33216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f33217d;

    public SchedulingModule_WorkSchedulerFactory(Provider r3, Provider r4, Provider r5, Provider r6) {
        this.f33214a = r3;
        this.f33215b = r4;
        this.f33216c = r5;
        this.f33217d = r6;
    }

    public static SchedulingModule_WorkSchedulerFactory a(Provider r3, Provider r4, Provider r5, Provider r6) {
        return new SchedulingModule_WorkSchedulerFactory(r3, r4, r5, r6);
    }

    public static WorkScheduler c(Context r3, EventStore r4, SchedulerConfig r5, Clock r6) {
        return (WorkScheduler) Preconditions.d(SchedulingModule.a(r3, r4, r5, r6));
    }

    public WorkScheduler b() {
        return c((Context) this.f33214a.get(), (EventStore) this.f33215b.get(), (SchedulerConfig) this.f33216c.get(), (Clock) this.f33217d.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
