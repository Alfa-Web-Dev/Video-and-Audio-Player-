package com.google.firebase.crashlytics.internal.common;

import com.google.auto.value.AutoValue;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class CrashlyticsReportWithSessionId {
    public CrashlyticsReportWithSessionId() {
    }

    public static CrashlyticsReportWithSessionId a(CrashlyticsReport r3, String r4, File r5) {
        return new AutoValue_CrashlyticsReportWithSessionId(r3, r4, r5);
    }

    public abstract CrashlyticsReport b();

    public abstract File c();

    public abstract String d();
}
