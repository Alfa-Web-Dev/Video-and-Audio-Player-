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
public final class EventGDTLogger_Factory implements Factory<EventGDTLogger> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f44782a;

    public EventGDTLogger_Factory(Provider r3) {
        this.f44782a = r3;
    }

    public static EventGDTLogger_Factory a(Provider r3) {
        return new EventGDTLogger_Factory(r3);
    }

    public static EventGDTLogger c(com.google.firebase.inject.Provider r3) {
        return new EventGDTLogger(r3);
    }

    public EventGDTLogger b() {
        return c((com.google.firebase.inject.Provider) this.f44782a.get());
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
