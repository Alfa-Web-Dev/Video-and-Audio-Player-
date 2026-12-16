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
public final class EventStoreModule_StoreConfigFactory implements Factory<EventStoreConfig> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final EventStoreModule_StoreConfigFactory f33312a = null;

        static {
            f33312a = new EventStoreModule_StoreConfigFactory();
        }

        static /* synthetic */ EventStoreModule_StoreConfigFactory a() {
            return f33312a;
        }
    }

    public EventStoreModule_StoreConfigFactory() {
    }

    public static EventStoreModule_StoreConfigFactory a() {
        return InstanceHolder.a();
    }

    public static EventStoreConfig c() {
        return (EventStoreConfig) Preconditions.d(EventStoreModule.d());
    }

    public EventStoreConfig b() {
        return c();
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
