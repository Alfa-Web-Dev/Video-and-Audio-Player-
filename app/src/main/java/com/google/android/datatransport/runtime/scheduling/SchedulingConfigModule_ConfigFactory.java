package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class SchedulingConfigModule_ConfigFactory implements Factory<SchedulerConfig> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f33213a;

    public SchedulingConfigModule_ConfigFactory(Provider r3) {
        this.f33213a = r3;
    }

    public static SchedulerConfig a(Clock r3) {
        return (SchedulerConfig) Preconditions.d(SchedulingConfigModule.a(r3));
    }

    public static SchedulingConfigModule_ConfigFactory b(Provider r3) {
        return new SchedulingConfigModule_ConfigFactory(r3);
    }

    public SchedulerConfig c() {
        return a((Clock) this.f33213a.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }
}
