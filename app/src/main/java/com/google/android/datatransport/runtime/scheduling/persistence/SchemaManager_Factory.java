package com.google.android.datatransport.runtime.scheduling.persistence;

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
public final class SchemaManager_Factory implements Factory<SchemaManager> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f33338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f33339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f33340c;

    public SchemaManager_Factory(Provider r3, Provider r4, Provider r5) {
        this.f33338a = r3;
        this.f33339b = r4;
        this.f33340c = r5;
    }

    public static SchemaManager_Factory a(Provider r3, Provider r4, Provider r5) {
        return new SchemaManager_Factory(r3, r4, r5);
    }

    public static SchemaManager c(Context r3, String r4, int r5) {
        return new SchemaManager(r3, r4, r5);
    }

    public SchemaManager b() {
        return c((Context) this.f33338a.get(), (String) this.f33339b.get(), ((Integer) this.f33340c.get()).intValue());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
