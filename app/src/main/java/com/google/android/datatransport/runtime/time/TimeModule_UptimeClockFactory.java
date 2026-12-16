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
public final class TimeModule_UptimeClockFactory implements Factory<Clock> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final TimeModule_UptimeClockFactory f33378a = null;

        static {
            f33378a = new TimeModule_UptimeClockFactory();
        }

        static /* synthetic */ TimeModule_UptimeClockFactory a() {
            return f33378a;
        }
    }

    public TimeModule_UptimeClockFactory() {
    }

    public static TimeModule_UptimeClockFactory a() {
        return InstanceHolder.a();
    }

    public static Clock c() {
        return (Clock) Preconditions.d(TimeModule.b());
    }

    public Clock b() {
        return c();
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
