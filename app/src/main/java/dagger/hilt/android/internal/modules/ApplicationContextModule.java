package dagger.hilt.android.internal.modules;

import android.app.Application;
import android.content.Context;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.Contexts;

/* JADX INFO: loaded from: classes6.dex */
@Module
@InstallIn
public final class ApplicationContextModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f81595a;

    public ApplicationContextModule(Context r3) {
        this.f81595a = r3;
    }

    Application a() {
        return Contexts.a(this.f81595a);
    }

    Context b() {
        return this.f81595a;
    }
}
