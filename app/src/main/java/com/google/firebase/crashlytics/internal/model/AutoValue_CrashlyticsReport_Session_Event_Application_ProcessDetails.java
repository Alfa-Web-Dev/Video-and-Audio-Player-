package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails extends CrashlyticsReport.Session.Event.Application.ProcessDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f42631d;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f42633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f42634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f42635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f42636e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        public CrashlyticsReport.Session.Event.Application.ProcessDetails a() {
            if (this.f42636e != 7) goto L9;
            String r3 = this.f42632a;
            if (r3 == null) goto L9;
            return new AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails(r3, this.f42633b, this.f42634c, this.f42635d, null);
        L9:
            StringBuilder r4 = new StringBuilder();
            if (this.f42632a != null) goto L13;
            r4.append(" processName");
        L13:
            if ((this.f42636e & 1) != 0) goto L16;
            r4.append(" pid");
        L16:
            if ((this.f42636e & 2) != 0) goto L19;
            r4.append(" importance");
        L19:
            if ((this.f42636e & 4) != 0) goto L22;
            r4.append(" defaultProcess");
        L22:
            throw new IllegalStateException("Missing required properties:" + r4);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder b(boolean r3) {
            this.f42635d = r3;
            this.f42636e = (byte) (this.f42636e | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder c(int r3) {
            this.f42634c = r3;
            this.f42636e = (byte) (this.f42636e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder d(int r3) {
            this.f42633b = r3;
            this.f42636e = (byte) (this.f42636e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder e(String r3) {
            if (r3 == null) goto L6;
            this.f42632a = r3;
            return this;
        L6:
            throw new NullPointerException("Null processName");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails(String r3, int r4, int r5, boolean r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    public int b() {
        return this.f42630c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    public int c() {
        return this.f42629b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    public String d() {
        return this.f42628a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    public boolean e() {
        return this.f42631d;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.Session.Event.Application.ProcessDetails) == false) goto L16;
        CrashlyticsReport.Session.Event.Application.ProcessDetails r6 = (CrashlyticsReport.Session.Event.Application.ProcessDetails) r5;
        if (this.f42628a.equals(r6.d()) == false) goto L16;
        if (this.f42629b != r6.c()) goto L16;
        if (this.f42630c != r6.b()) goto L16;
        if (this.f42631d != r6.e()) goto L16;
        return true;
    L16:
        return false;
    }

    public int hashCode() {
        int r3 = (((((this.f42628a.hashCode() ^ 1000003) * 1000003) ^ this.f42629b) * 1000003) ^ this.f42630c) * 1000003;
        if (this.f42631d == false) goto L5;
        int r4 = 1231;
    L7:
        return r3 ^ r4;
    L5:
        r4 = 1237;
        goto L7
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.f42628a + ", pid=" + this.f42629b + ", importance=" + this.f42630c + ", defaultProcess=" + this.f42631d + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails(String r3, int r4, int r5, boolean r6) {
        this.f42628a = r3;
        this.f42629b = r4;
        this.f42630c = r5;
        this.f42631d = r6;
    }
}
