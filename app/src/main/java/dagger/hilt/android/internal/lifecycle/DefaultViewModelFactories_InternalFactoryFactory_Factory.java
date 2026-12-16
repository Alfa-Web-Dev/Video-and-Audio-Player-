package dagger.hilt.android.internal.lifecycle;

import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DefaultViewModelFactories_InternalFactoryFactory_Factory implements Factory<DefaultViewModelFactories.InternalFactoryFactory> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f81549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f81550b;

    public static DefaultViewModelFactories.InternalFactoryFactory b(Map r3, ViewModelComponentBuilder r4) {
        return new DefaultViewModelFactories.InternalFactoryFactory(r3, r4);
    }

    public DefaultViewModelFactories.InternalFactoryFactory a() {
        return b((Map) this.f81549a.get(), (ViewModelComponentBuilder) this.f81550b.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
