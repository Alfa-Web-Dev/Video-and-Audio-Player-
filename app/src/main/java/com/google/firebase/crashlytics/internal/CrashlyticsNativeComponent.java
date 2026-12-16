package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.model.StaticSessionData;

/* JADX INFO: loaded from: classes4.dex */
public interface CrashlyticsNativeComponent {
    void a(String r3, String r4, long r5, StaticSessionData r6);

    NativeSessionFileProvider b(String r3);

    boolean c();

    boolean d(String r3);
}
