package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import com.google.firebase.analytics.connector.AnalyticsConnector;

/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsOriginAnalyticsEventLogger implements AnalyticsEventLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AnalyticsConnector f42007a;

    public CrashlyticsOriginAnalyticsEventLogger(AnalyticsConnector r3) {
        this.f42007a = r3;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void a(String r3, Bundle r4) {
        this.f42007a.a("clx", r3, r4);
    }
}
