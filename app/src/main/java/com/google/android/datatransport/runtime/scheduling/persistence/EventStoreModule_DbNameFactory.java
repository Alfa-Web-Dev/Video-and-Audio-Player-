package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class EventStoreModule_DbNameFactory implements Factory<String> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final EventStoreModule_DbNameFactory f33309a = null;

        static {
            f33309a = new EventStoreModule_DbNameFactory();
        }

        static /* synthetic */ EventStoreModule_DbNameFactory a() {
            return f33309a;
        }
    }

    public EventStoreModule_DbNameFactory() {
    }

    public static EventStoreModule_DbNameFactory a() {
        return InstanceHolder.a();
    }

    public static String b() {
        return (String) Preconditions.d(EventStoreModule.a());
    }

    public String c() {
        return b();
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }
}
