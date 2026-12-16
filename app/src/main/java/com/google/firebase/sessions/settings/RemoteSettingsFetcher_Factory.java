package com.google.firebase.sessions.settings;

import com.google.firebase.sessions.ApplicationInfo;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class RemoteSettingsFetcher_Factory implements Factory<RemoteSettingsFetcher> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f45011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f45012b;

    public RemoteSettingsFetcher_Factory(Provider r3, Provider r4) {
        this.f45011a = r3;
        this.f45012b = r4;
    }

    public static RemoteSettingsFetcher_Factory a(Provider r3, Provider r4) {
        return new RemoteSettingsFetcher_Factory(r3, r4);
    }

    public static RemoteSettingsFetcher c(ApplicationInfo r3, CoroutineContext r4) {
        return new RemoteSettingsFetcher(r3, r4);
    }

    public RemoteSettingsFetcher b() {
        return c((ApplicationInfo) this.f45011a.get(), (CoroutineContext) this.f45012b.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
