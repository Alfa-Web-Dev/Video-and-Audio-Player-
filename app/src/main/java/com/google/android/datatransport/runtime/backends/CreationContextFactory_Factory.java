package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class CreationContextFactory_Factory implements Factory<CreationContextFactory> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f33146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f33147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f33148c;

    public CreationContextFactory_Factory(Provider r3, Provider r4, Provider r5) {
        this.f33146a = r3;
        this.f33147b = r4;
        this.f33148c = r5;
    }

    public static CreationContextFactory_Factory a(Provider r3, Provider r4, Provider r5) {
        return new CreationContextFactory_Factory(r3, r4, r5);
    }

    public static CreationContextFactory c(Context r3, Clock r4, Clock r5) {
        return new CreationContextFactory(r3, r4, r5);
    }

    public CreationContextFactory b() {
        return c((Context) this.f33146a.get(), (Clock) this.f33147b.get(), (Clock) this.f33148c.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
