package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_User extends CrashlyticsReport.Session.User {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42676a;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_User$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.User.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42677a;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder
        public CrashlyticsReport.Session.User a() {
            String r3 = this.f42677a;
            if (r3 == null) goto L7;
            return new AutoValue_CrashlyticsReport_Session_User(r3, null);
        L7:
            throw new IllegalStateException("Missing required properties: identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder
        public CrashlyticsReport.Session.User.Builder b(String r3) {
            if (r3 == null) goto L6;
            this.f42677a = r3;
            return this;
        L6:
            throw new NullPointerException("Null identifier");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_User(String r3, AnonymousClass1 r4) {
        this(r3);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User
    public String b() {
        return this.f42676a;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof CrashlyticsReport.Session.User) == true) goto L8;
        return false;
    L8:
        return this.f42676a.equals(((CrashlyticsReport.Session.User) r3).b());
    }

    public int hashCode() {
        return this.f42676a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.f42676a + "}";
    }

    private AutoValue_CrashlyticsReport_Session_User(String r3) {
        this.f42676a = r3;
    }
}
