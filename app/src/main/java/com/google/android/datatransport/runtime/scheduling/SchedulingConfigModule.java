package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class SchedulingConfigModule {
    static SchedulerConfig a(Clock r3) {
        return SchedulerConfig.f(r3);
    }
}
