package dagger.hilt.android.internal.managers;

import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.lifecycle.RetainedLifecycleImpl;
import dagger.hilt.internal.GeneratedComponentManager;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityRetainedComponentManager implements GeneratedComponentManager<ActivityRetainedComponent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewModelStoreOwner f81564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f81565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile ActivityRetainedComponent f81566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f81567d;

    @EntryPoint
    @InstallIn
    public interface ActivityRetainedComponentBuilderEntryPoint {
        ActivityRetainedComponentBuilder d();
    }

    static final class ActivityRetainedComponentViewModel extends ViewModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ActivityRetainedComponent f81570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SavedStateHandleHolder f81571b;

        ActivityRetainedComponentViewModel(ActivityRetainedComponent r3, SavedStateHandleHolder r4) {
            this.f81570a = r3;
            this.f81571b = r4;
        }

        @Override // androidx.lifecycle.ViewModel
        protected void onCleared() {
            super.onCleared();
            ((RetainedLifecycleImpl) ((ActivityRetainedLifecycleEntryPoint) EntryPoints.a(this.f81570a, ActivityRetainedLifecycleEntryPoint.class)).b()).a();
        }

        ActivityRetainedComponent t() {
            return this.f81570a;
        }

        SavedStateHandleHolder u() {
            return this.f81571b;
        }
    }

    @EntryPoint
    @InstallIn
    public interface ActivityRetainedLifecycleEntryPoint {
        ActivityRetainedLifecycle b();
    }

    @Module
    @InstallIn
    static abstract class LifecycleModule {
        static ActivityRetainedLifecycle a() {
            return new RetainedLifecycleImpl();
        }
    }

    ActivityRetainedComponentManager(ComponentActivity r3) {
        this.f81567d = new Object();
        this.f81564a = r3;
        this.f81565b = r3;
    }

    private ActivityRetainedComponent a() {
        return ((ActivityRetainedComponentViewModel) d(this.f81564a, this.f81565b).get(ActivityRetainedComponentViewModel.class)).t();
    }

    private ViewModelProvider d(ViewModelStoreOwner r3, final Context r4) {
        return new ViewModelProvider(r3, new AnonymousClass1(this, r4));
    }

    public ActivityRetainedComponent b() {
        if (this.f81566c != null) goto L16;
        Object r3 = this.f81567d;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (this.f81566c != null) goto L11;
        this.f81566c = a();     // Catch: Throwable -> L9
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
    L16:
        return this.f81566c;
    }

    public SavedStateHandleHolder c() {
        return ((ActivityRetainedComponentViewModel) d(this.f81564a, this.f81565b).get(ActivityRetainedComponentViewModel.class)).u();
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public /* bridge */ /* synthetic */ Object g3() {
        return b();
    }
}
