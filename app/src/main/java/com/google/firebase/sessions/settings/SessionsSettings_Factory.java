package com.google.firebase.sessions.settings;

import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SessionsSettings_Factory implements Factory<SessionsSettings> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f45033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f45034b;

    public SessionsSettings_Factory(Provider r3, Provider r4) {
        this.f45033a = r3;
        this.f45034b = r4;
    }

    public static SessionsSettings_Factory a(Provider r3, Provider r4) {
        return new SessionsSettings_Factory(r3, r4);
    }

    public static SessionsSettings c(SettingsProvider r3, SettingsProvider r4) {
        return new SessionsSettings(r3, r4);
    }

    public SessionsSettings b() {
        return c((SettingsProvider) this.f45033a.get(), (SettingsProvider) this.f45034b.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
