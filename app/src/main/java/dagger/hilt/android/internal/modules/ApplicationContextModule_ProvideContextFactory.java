package dagger.hilt.android.internal.modules;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationContextModule_ProvideContextFactory implements Factory<Context> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ApplicationContextModule f81597a;

    public static Context b(ApplicationContextModule r3) {
        return (Context) Preconditions.d(r3.b());
    }

    public Context a() {
        return b(this.f81597a);
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
