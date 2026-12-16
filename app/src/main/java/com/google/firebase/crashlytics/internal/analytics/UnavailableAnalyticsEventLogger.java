package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class UnavailableAnalyticsEventLogger implements AnalyticsEventLogger {
    public UnavailableAnalyticsEventLogger() {
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void a(String r3, Bundle r4) {
        Logger.f().b("Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
    }
}
