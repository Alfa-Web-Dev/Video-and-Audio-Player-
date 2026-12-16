package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Application extends CrashlyticsReport.Session.Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CrashlyticsReport.Session.Application.Organization f42514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f42515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f42516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f42517g;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Application$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Application.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f42520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CrashlyticsReport.Session.Application.Organization f42521d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f42522e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f42523f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f42524g;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application a() {
            String r3 = this.f42518a;
            if (r3 == null) goto L9;
            String r4 = this.f42519b;
            if (r4 == null) goto L9;
            return new AutoValue_CrashlyticsReport_Session_Application(r3, r4, this.f42520c, this.f42521d, this.f42522e, this.f42523f, this.f42524g, null);
        L9:
            StringBuilder r5 = new StringBuilder();
            if (this.f42518a != null) goto L13;
            r5.append(" identifier");
        L13:
            if (this.f42519b != null) goto L16;
            r5.append(" version");
        L16:
            throw new IllegalStateException("Missing required properties:" + r5);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder b(String r3) {
            this.f42523f = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder c(String r3) {
            this.f42524g = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder d(String r3) {
            this.f42520c = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder e(String r3) {
            if (r3 == null) goto L6;
            this.f42518a = r3;
            return this;
        L6:
            throw new NullPointerException("Null identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder f(String r3) {
            this.f42522e = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder g(String r3) {
            if (r3 == null) goto L6;
            this.f42519b = r3;
            return this;
        L6:
            throw new NullPointerException("Null version");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Application(String r3, String r4, String r5, CrashlyticsReport.Session.Application.Organization r6, String r7, String r8, String r9, AnonymousClass1 r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public String b() {
        return this.f42516f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public String c() {
        return this.f42517g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public String d() {
        return this.f42513c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public String e() {
        return this.f42511a;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.Session.Application) == false) goto L47;
        CrashlyticsReport.Session.Application r6 = (CrashlyticsReport.Session.Application) r5;
        if (this.f42511a.equals(r6.e()) == false) goto L47;
        if (this.f42512b.equals(r6.h()) == false) goto L47;
        String r3 = this.f42513c;
        if (r3 != null) goto L17;
        if (r6.d() != null) goto L47;
    L18:
        CrashlyticsReport.Session.Application.Organization r4 = this.f42514d;
        if (r4 != null) goto L24;
        if (r6.g() != null) goto L47;
    L25:
        String r7 = this.f42515e;
        if (r7 != null) goto L31;
        if (r6.f() != null) goto L47;
    L32:
        String r8 = this.f42516f;
        if (r8 != null) goto L38;
        if (r6.b() != null) goto L47;
    L39:
        String r9 = this.f42517g;
        if (r9 != null) goto L45;
        if (r6.c() != null) goto L47;
    L46:
        return true;
    L45:
        if (r9.equals(r6.c()) == false) goto L47;
    L38:
        if (r8.equals(r6.b()) == false) goto L47;
    L31:
        if (r7.equals(r6.f()) == false) goto L47;
    L24:
        if (r4.equals(r6.g()) == false) goto L47;
    L17:
        if (r3.equals(r6.d()) == true) goto L18;
    L47:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public String f() {
        return this.f42515e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public CrashlyticsReport.Session.Application.Organization g() {
        return this.f42514d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public String h() {
        return this.f42512b;
    }

    public int hashCode() {
        int r3 = (((this.f42511a.hashCode() ^ 1000003) * 1000003) ^ this.f42512b.hashCode()) * 1000003;
        String r4 = this.f42513c;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 ^ r6) * 1000003;
        CrashlyticsReport.Session.Application.Organization r8 = this.f42514d;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 ^ r9) * 1000003;
        String r11 = this.f42515e;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 ^ r12) * 1000003;
        String r14 = this.f42516f;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 ^ r15) * 1000003;
        String r17 = this.f42517g;
        if (r17 == null) goto L23;
        r5 = r17.hashCode();
    L23:
        return r16 ^ r5;
    L17:
        r15 = r14.hashCode();
        goto L18
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public String toString() {
        return "Application{identifier=" + this.f42511a + ", version=" + this.f42512b + ", displayVersion=" + this.f42513c + ", organization=" + this.f42514d + ", installationUuid=" + this.f42515e + ", developmentPlatform=" + this.f42516f + ", developmentPlatformVersion=" + this.f42517g + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Application(String r3, String r4, String r5, CrashlyticsReport.Session.Application.Organization r6, String r7, String r8, String r9) {
        this.f42511a = r3;
        this.f42512b = r4;
        this.f42513c = r5;
        this.f42514d = r6;
        this.f42515e = r7;
        this.f42516f = r8;
        this.f42517g = r9;
    }
}
