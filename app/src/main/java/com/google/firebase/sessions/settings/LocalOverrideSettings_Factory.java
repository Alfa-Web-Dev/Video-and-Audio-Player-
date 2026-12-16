package com.google.firebase.sessions.settings;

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
public final class LocalOverrideSettings_Factory implements Factory<LocalOverrideSettings> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f44983a;

    public LocalOverrideSettings_Factory(Provider r3) {
        this.f44983a = r3;
    }

    public static LocalOverrideSettings_Factory a(Provider r3) {
        return new LocalOverrideSettings_Factory(r3);
    }

    public static LocalOverrideSettings c(Context r3) {
        return new LocalOverrideSettings(r3);
    }

    public LocalOverrideSettings b() {
        return c((Context) this.f44983a.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
