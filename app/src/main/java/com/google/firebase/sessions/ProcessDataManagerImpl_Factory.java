package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProcessDataManagerImpl_Factory implements Factory<ProcessDataManagerImpl> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f44831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f44832b;

    public ProcessDataManagerImpl_Factory(Provider r3, Provider r4) {
        this.f44831a = r3;
        this.f44832b = r4;
    }

    public static ProcessDataManagerImpl_Factory a(Provider r3, Provider r4) {
        return new ProcessDataManagerImpl_Factory(r3, r4);
    }

    public static ProcessDataManagerImpl c(Context r3, UuidGenerator r4) {
        return new ProcessDataManagerImpl(r3, r4);
    }

    public ProcessDataManagerImpl b() {
        return c((Context) this.f44831a.get(), (UuidGenerator) this.f44832b.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
