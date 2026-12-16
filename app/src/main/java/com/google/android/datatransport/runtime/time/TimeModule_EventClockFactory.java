package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class TimeModule_EventClockFactory implements Factory<Clock> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final TimeModule_EventClockFactory f33377a = null;

        static {
            f33377a = new TimeModule_EventClockFactory();
        }

        static /* synthetic */ TimeModule_EventClockFactory a() {
            return f33377a;
        }
    }

    public TimeModule_EventClockFactory() {
    }

    public static TimeModule_EventClockFactory a() {
        return InstanceHolder.a();
    }

    public static Clock b() {
        return (Clock) Preconditions.d(TimeModule.a());
    }

    public Clock c() {
        return b();
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }
}
