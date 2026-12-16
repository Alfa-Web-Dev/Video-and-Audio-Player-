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
public final class SessionGenerator_Factory implements Factory<SessionGenerator> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f44881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f44882b;

    public SessionGenerator_Factory(Provider r3, Provider r4) {
        this.f44881a = r3;
        this.f44882b = r4;
    }

    public static SessionGenerator_Factory a(Provider r3, Provider r4) {
        return new SessionGenerator_Factory(r3, r4);
    }

    public static SessionGenerator c(TimeProvider r3, UuidGenerator r4) {
        return new SessionGenerator(r3, r4);
    }

    public SessionGenerator b() {
        return c((TimeProvider) this.f44881a.get(), (UuidGenerator) this.f44882b.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
