package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.sessions.api.SessionSubscriber;

/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsAppQualitySessionsSubscriber implements SessionSubscriber {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataCollectionArbiter f42052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CrashlyticsAppQualitySessionsStore f42053b;

    public CrashlyticsAppQualitySessionsSubscriber(DataCollectionArbiter r3, FileStore r4) {
        this.f42052a = r3;
        this.f42053b = new CrashlyticsAppQualitySessionsStore(r4);
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    public boolean a() {
        return this.f42052a.d();
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    public SessionSubscriber.Name b() {
        return SessionSubscriber.Name.f44962a;
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    public void c(SessionSubscriber.SessionDetails r4) {
        Logger.f().b("App Quality Sessions session changed: " + r4);
        this.f42053b.f(r4.a());
    }

    public String d(String r3) {
        return this.f42053b.c(r3);
    }

    public void e(String r3) {
        this.f42053b.g(r3);
    }
}
