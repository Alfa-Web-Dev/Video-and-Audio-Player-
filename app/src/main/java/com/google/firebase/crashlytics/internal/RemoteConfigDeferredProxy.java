package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.google.firebase.remoteconfig.interop.FirebaseRemoteConfigInterop;

/* JADX INFO: loaded from: classes4.dex */
public class RemoteConfigDeferredProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deferred f41995a;

    public RemoteConfigDeferredProxy(Deferred r3) {
        this.f41995a = r3;
    }

    public static /* synthetic */ void a(CrashlyticsRemoteConfigListener r3, Provider r4) {
        ((FirebaseRemoteConfigInterop) r4.get()).a("firebase", r3);
        Logger.f().b("Registering RemoteConfig Rollouts subscriber");
    }

    public void b(UserMetadata r3) {
        if (r3 != null) goto L5;
        Logger.f().k("Didn't successfully register with UserMetadata for rollouts listener");
        return;
    L5:
        final CrashlyticsRemoteConfigListener r4 = new CrashlyticsRemoteConfigListener(r3);
        this.f41995a.a(new d(r4));
    }
}
