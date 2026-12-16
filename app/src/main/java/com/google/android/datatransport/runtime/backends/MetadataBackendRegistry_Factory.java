package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class MetadataBackendRegistry_Factory implements Factory<MetadataBackendRegistry> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f33154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f33155b;

    public MetadataBackendRegistry_Factory(Provider r3, Provider r4) {
        this.f33154a = r3;
        this.f33155b = r4;
    }

    public static MetadataBackendRegistry_Factory a(Provider r3, Provider r4) {
        return new MetadataBackendRegistry_Factory(r3, r4);
    }

    public static MetadataBackendRegistry c(Context r3, Object r4) {
        return new MetadataBackendRegistry(r3, (CreationContextFactory) r4);
    }

    public MetadataBackendRegistry b() {
        return c((Context) this.f33154a.get(), this.f33155b.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
