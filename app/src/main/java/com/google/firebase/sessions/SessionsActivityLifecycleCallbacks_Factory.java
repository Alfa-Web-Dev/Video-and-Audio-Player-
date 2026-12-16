package com.google.firebase.sessions;

import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SessionsActivityLifecycleCallbacks_Factory implements Factory<SessionsActivityLifecycleCallbacks> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f44892a;

    public SessionsActivityLifecycleCallbacks_Factory(Provider r3) {
        this.f44892a = r3;
    }

    public static SessionsActivityLifecycleCallbacks_Factory a(Provider r3) {
        return new SessionsActivityLifecycleCallbacks_Factory(r3);
    }

    public static SessionsActivityLifecycleCallbacks c(SharedSessionRepository r3) {
        return new SessionsActivityLifecycleCallbacks(r3);
    }

    public SessionsActivityLifecycleCallbacks b() {
        return c((SharedSessionRepository) this.f44892a.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
