package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class EventStoreModule_PackageNameFactory implements Factory<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f33310a;

    public EventStoreModule_PackageNameFactory(Provider r3) {
        this.f33310a = r3;
    }

    public static EventStoreModule_PackageNameFactory a(Provider r3) {
        return new EventStoreModule_PackageNameFactory(r3);
    }

    public static String c(Context r3) {
        return (String) Preconditions.d(EventStoreModule.b(r3));
    }

    public String b() {
        return c((Context) this.f33310a.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
