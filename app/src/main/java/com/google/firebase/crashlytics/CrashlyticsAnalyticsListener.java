package com.google.firebase.crashlytics;

import android.os.Bundle;
import com.facebook.internal.NativeProtocol;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
class CrashlyticsAnalyticsListener implements AnalyticsConnector.AnalyticsConnectorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AnalyticsEventReceiver f41972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AnalyticsEventReceiver f41973b;

    CrashlyticsAnalyticsListener() {
    }

    private static void b(AnalyticsEventReceiver r3, String r4, Bundle r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.onEvent(r4, r5);
    }

    private void c(String r3, Bundle r4) {
        if ("clx".equals(r4.getString("_o")) == false) goto L5;
        AnalyticsEventReceiver r5 = this.f41972a;
    L6:
        b(r5, r3, r4);
        return;
    L5:
        r5 = this.f41973b;
        goto L6
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector.AnalyticsConnectorListener
    public void a(int r4, Bundle r5) {
        Logger.f().i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", new Object[]{Integer.valueOf(r4), r5}));
        if (r5 == null) goto L13;
        String r6 = r5.getString("name");
        if (r6 == null) goto L12;
        Bundle r7 = r5.getBundle(NativeProtocol.WEB_DIALOG_PARAMS);
        if (r7 != null) goto L10;
        r7 = new Bundle();
    L10:
        c(r6, r7);
        return;
    L12:
        return;
    }

    public void d(AnalyticsEventReceiver r3) {
        this.f41973b = r3;
    }

    public void e(AnalyticsEventReceiver r3) {
        this.f41972a = r3;
    }
}
