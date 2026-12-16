package dagger.hilt.android.internal.lifecycle;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class HiltViewModelFactory implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CreationExtras.Key f81551d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f81552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewModelProvider.Factory f81553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ViewModelProvider.Factory f81554c;

    @EntryPoint
    @InstallIn
    interface ActivityCreatorEntryPoint {
    }

    @EntryPoint
    @InstallIn
    public interface ViewModelFactoriesEntryPoint {
        Map a();

        Map b();
    }

    @Module
    @InstallIn
    interface ViewModelModule {
    }

    static {
        f81551d = new AnonymousClass1();
    }

    public HiltViewModelFactory(Map r3, ViewModelProvider.Factory r4, final ViewModelComponentBuilder r5) {
        this.f81552a = r3;
        this.f81553b = r4;
        this.f81554c = new AnonymousClass2(this, r5);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class r3, CreationExtras r4) {
        if (this.f81552a.containsKey(r3) == false) goto L7;
        return this.f81554c.create(r3, r4);
    L7:
        return this.f81553b.create(r3, r4);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class r3) {
        if (this.f81552a.containsKey(r3) == false) goto L7;
        return this.f81554c.create(r3);
    L7:
        return this.f81553b.create(r3);
    }
}
