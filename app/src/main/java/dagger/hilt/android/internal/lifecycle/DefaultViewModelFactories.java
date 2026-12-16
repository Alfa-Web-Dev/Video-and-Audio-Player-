package dagger.hilt.android.internal.lifecycle;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.internal.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultViewModelFactories {

    @EntryPoint
    @InstallIn
    public interface ActivityEntryPoint {
        InternalFactoryFactory a();
    }

    @Module
    @InstallIn
    interface ActivityModule {
    }

    @EntryPoint
    @InstallIn
    public interface FragmentEntryPoint {
        InternalFactoryFactory a();
    }

    public static final class InternalFactoryFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f81547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ViewModelComponentBuilder f81548b;

        InternalFactoryFactory(Map r3, ViewModelComponentBuilder r4) {
            this.f81547a = r3;
            this.f81548b = r4;
        }

        private ViewModelProvider.Factory c(ViewModelProvider.Factory r4) {
            return new HiltViewModelFactory(this.f81547a, (ViewModelProvider.Factory) Preconditions.a(r4), this.f81548b);
        }

        ViewModelProvider.Factory a(ComponentActivity r3, ViewModelProvider.Factory r4) {
            return c(r4);
        }

        ViewModelProvider.Factory b(Fragment r3, ViewModelProvider.Factory r4) {
            return c(r4);
        }
    }

    public static ViewModelProvider.Factory a(ComponentActivity r3, ViewModelProvider.Factory r4) {
        return ((ActivityEntryPoint) EntryPoints.a(r3, ActivityEntryPoint.class)).a().a(r3, r4);
    }

    public static ViewModelProvider.Factory b(Fragment r3, ViewModelProvider.Factory r4) {
        return ((FragmentEntryPoint) EntryPoints.a(r3, FragmentEntryPoint.class)).a().b(r3, r4);
    }
}
