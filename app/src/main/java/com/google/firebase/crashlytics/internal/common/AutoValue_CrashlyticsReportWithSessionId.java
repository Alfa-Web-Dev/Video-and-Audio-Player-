package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReportWithSessionId extends CrashlyticsReportWithSessionId {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CrashlyticsReport f42017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f42019c;

    AutoValue_CrashlyticsReportWithSessionId(CrashlyticsReport r3, String r4, File r5) {
        if (r3 == null) goto L15;
        this.f42017a = r3;
        if (r4 == null) goto L13;
        this.f42018b = r4;
        if (r5 == null) goto L11;
        this.f42019c = r5;
        return;
    L11:
        throw new NullPointerException("Null reportFile");
    L13:
        throw new NullPointerException("Null sessionId");
    L15:
        throw new NullPointerException("Null report");
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    public CrashlyticsReport b() {
        return this.f42017a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    public File c() {
        return this.f42019c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    public String d() {
        return this.f42018b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReportWithSessionId) == false) goto L14;
        CrashlyticsReportWithSessionId r6 = (CrashlyticsReportWithSessionId) r5;
        if (this.f42017a.equals(r6.b()) == false) goto L14;
        if (this.f42018b.equals(r6.d()) == false) goto L14;
        if (this.f42019c.equals(r6.c()) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        return ((((this.f42017a.hashCode() ^ 1000003) * 1000003) ^ this.f42018b.hashCode()) * 1000003) ^ this.f42019c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f42017a + ", sessionId=" + this.f42018b + ", reportFile=" + this.f42019c + "}";
    }
}
