package dagger.hilt.android.internal.managers;

import android.app.Application;
import android.app.Service;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class ServiceComponentManager implements GeneratedComponentManager<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Service f81583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f81584b;

    @EntryPoint
    @InstallIn
    public interface ServiceComponentBuilderEntryPoint {
        ServiceComponentBuilder a();
    }

    private Object a() {
        Application r3 = this.f81583a.getApplication();
        Preconditions.c(r3 instanceof GeneratedComponentManager, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s", new Object[]{r3.getClass()});
        return ((ServiceComponentBuilderEntryPoint) EntryPoints.a(r3, ServiceComponentBuilderEntryPoint.class)).a().a(this.f81583a).build();
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public Object g3() {
        if (this.f81584b != null) goto L6;
        this.f81584b = a();
    L6:
        return this.f81584b;
    }
}
