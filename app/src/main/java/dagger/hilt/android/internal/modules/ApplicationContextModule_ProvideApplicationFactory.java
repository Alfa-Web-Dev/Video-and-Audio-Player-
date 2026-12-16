package dagger.hilt.android.internal.modules;

import android.app.Application;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationContextModule_ProvideApplicationFactory implements Factory<Application> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ApplicationContextModule f81596a;

    public static Application b(ApplicationContextModule r3) {
        return (Application) Preconditions.d(r3.a());
    }

    public Application a() {
        return b(this.f81596a);
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
