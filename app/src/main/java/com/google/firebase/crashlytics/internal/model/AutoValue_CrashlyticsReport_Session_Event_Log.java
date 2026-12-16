package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Log extends CrashlyticsReport.Session.Event.Log {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42650a;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Log$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Log.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42651a;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder
        public CrashlyticsReport.Session.Event.Log a() {
            String r3 = this.f42651a;
            if (r3 == null) goto L7;
            return new AutoValue_CrashlyticsReport_Session_Event_Log(r3, null);
        L7:
            throw new IllegalStateException("Missing required properties: content");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder
        public CrashlyticsReport.Session.Event.Log.Builder b(String r3) {
            if (r3 == null) goto L6;
            this.f42651a = r3;
            return this;
        L6:
            throw new NullPointerException("Null content");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_Log(String r3, AnonymousClass1 r4) {
        this(r3);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log
    public String b() {
        return this.f42650a;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof CrashlyticsReport.Session.Event.Log) == true) goto L8;
        return false;
    L8:
        return this.f42650a.equals(((CrashlyticsReport.Session.Event.Log) r3).b());
    }

    public int hashCode() {
        return this.f42650a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f42650a + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Log(String r3) {
        this.f42650a = r3;
    }
}
