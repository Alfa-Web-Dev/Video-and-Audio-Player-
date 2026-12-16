package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class EventStoreModule_SchemaVersionFactory implements Factory<Integer> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final EventStoreModule_SchemaVersionFactory f33311a = null;

        static {
            f33311a = new EventStoreModule_SchemaVersionFactory();
        }

        static /* synthetic */ EventStoreModule_SchemaVersionFactory a() {
            return f33311a;
        }
    }

    public EventStoreModule_SchemaVersionFactory() {
    }

    public static EventStoreModule_SchemaVersionFactory a() {
        return InstanceHolder.a();
    }

    public static int c() {
        return EventStoreModule.c();
    }

    public Integer b() {
        return Integer.valueOf(c());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
