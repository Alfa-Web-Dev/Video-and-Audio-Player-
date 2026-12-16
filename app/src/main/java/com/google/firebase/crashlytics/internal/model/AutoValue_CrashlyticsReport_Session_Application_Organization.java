package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Application_Organization extends CrashlyticsReport.Session.Application.Organization {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42525a;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Application_Organization$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Application.Organization.Builder {
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization
    public String a() {
        return this.f42525a;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof CrashlyticsReport.Session.Application.Organization) == true) goto L8;
        return false;
    L8:
        return this.f42525a.equals(((CrashlyticsReport.Session.Application.Organization) r3).a());
    }

    public int hashCode() {
        return this.f42525a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Organization{clsId=" + this.f42525a + "}";
    }
}
