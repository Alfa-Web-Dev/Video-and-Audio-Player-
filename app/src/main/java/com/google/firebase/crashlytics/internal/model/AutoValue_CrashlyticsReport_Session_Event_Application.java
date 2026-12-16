package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application extends CrashlyticsReport.Session.Event.Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Application.Execution f42558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f42559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f42560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f42561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Application.ProcessDetails f42562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f42563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f42564g;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Application.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Application.Execution f42565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f42566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f42567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f42568d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Application.ProcessDetails f42569e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f42570f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f42571g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte f42572h;

        /* synthetic */ Builder(CrashlyticsReport.Session.Event.Application r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application a() {
            if (this.f42572h != 1) goto L9;
            CrashlyticsReport.Session.Event.Application.Execution r3 = this.f42565a;
            if (r3 == null) goto L9;
            return new AutoValue_CrashlyticsReport_Session_Event_Application(r3, this.f42566b, this.f42567c, this.f42568d, this.f42569e, this.f42570f, this.f42571g, null);
        L9:
            StringBuilder r4 = new StringBuilder();
            if (this.f42565a != null) goto L13;
            r4.append(" execution");
        L13:
            if ((1 & this.f42572h) != 0) goto L16;
            r4.append(" uiOrientation");
        L16:
            throw new IllegalStateException("Missing required properties:" + r4);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder b(List r3) {
            this.f42570f = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder c(Boolean r3) {
            this.f42568d = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder d(CrashlyticsReport.Session.Event.Application.ProcessDetails r3) {
            this.f42569e = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder e(List r3) {
            this.f42566b = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder f(CrashlyticsReport.Session.Event.Application.Execution r3) {
            if (r3 == null) goto L6;
            this.f42565a = r3;
            return this;
        L6:
            throw new NullPointerException("Null execution");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder g(List r3) {
            this.f42567c = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder h(int r3) {
            this.f42571g = r3;
            this.f42572h = (byte) (this.f42572h | 1);
            return this;
        }

        Builder() {
        }

        private Builder(CrashlyticsReport.Session.Event.Application r3) {
            this.f42565a = r3.f();
            this.f42566b = r3.e();
            this.f42567c = r3.g();
            this.f42568d = r3.c();
            this.f42569e = r3.d();
            this.f42570f = r3.b();
            this.f42571g = r3.h();
            this.f42572h = 1;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_Application(CrashlyticsReport.Session.Event.Application.Execution r3, List r4, List r5, Boolean r6, CrashlyticsReport.Session.Event.Application.ProcessDetails r7, List r8, int r9, AnonymousClass1 r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public List b() {
        return this.f42563f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public Boolean c() {
        return this.f42561d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public CrashlyticsReport.Session.Event.Application.ProcessDetails d() {
        return this.f42562e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public List e() {
        return this.f42559b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.Session.Event.Application) == false) goto L47;
        CrashlyticsReport.Session.Event.Application r6 = (CrashlyticsReport.Session.Event.Application) r5;
        if (this.f42558a.equals(r6.f()) == false) goto L47;
        List r3 = this.f42559b;
        if (r3 != null) goto L15;
        if (r6.e() != null) goto L47;
    L16:
        List r4 = this.f42560c;
        if (r4 != null) goto L22;
        if (r6.g() != null) goto L47;
    L23:
        Boolean r7 = this.f42561d;
        if (r7 != null) goto L29;
        if (r6.c() != null) goto L47;
    L30:
        CrashlyticsReport.Session.Event.Application.ProcessDetails r8 = this.f42562e;
        if (r8 != null) goto L36;
        if (r6.d() != null) goto L47;
    L37:
        List r9 = this.f42563f;
        if (r9 != null) goto L43;
        if (r6.b() != null) goto L47;
    L45:
        if (this.f42564g != r6.h()) goto L47;
        return true;
    L43:
        if (r9.equals(r6.b()) == false) goto L47;
    L36:
        if (r8.equals(r6.d()) == false) goto L47;
    L29:
        if (r7.equals(r6.c()) == false) goto L47;
    L22:
        if (r4.equals(r6.g()) == false) goto L47;
    L15:
        if (r3.equals(r6.e()) == true) goto L16;
    L47:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public CrashlyticsReport.Session.Event.Application.Execution f() {
        return this.f42558a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public List g() {
        return this.f42560c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public int h() {
        return this.f42564g;
    }

    public int hashCode() {
        int r3 = (this.f42558a.hashCode() ^ 1000003) * 1000003;
        List r4 = this.f42559b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 ^ r6) * 1000003;
        List r8 = this.f42560c;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 ^ r9) * 1000003;
        Boolean r11 = this.f42561d;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 ^ r12) * 1000003;
        CrashlyticsReport.Session.Event.Application.ProcessDetails r14 = this.f42562e;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 ^ r15) * 1000003;
        List r17 = this.f42563f;
        if (r17 == null) goto L23;
        r5 = r17.hashCode();
    L23:
        return ((r16 ^ r5) * 1000003) ^ this.f42564g;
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

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public CrashlyticsReport.Session.Event.Application.Builder i() {
        return new Builder(this, null);
    }

    public String toString() {
        return "Application{execution=" + this.f42558a + ", customAttributes=" + this.f42559b + ", internalKeys=" + this.f42560c + ", background=" + this.f42561d + ", currentProcessDetails=" + this.f42562e + ", appProcessDetails=" + this.f42563f + ", uiOrientation=" + this.f42564g + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application(CrashlyticsReport.Session.Event.Application.Execution r3, List r4, List r5, Boolean r6, CrashlyticsReport.Session.Event.Application.ProcessDetails r7, List r8, int r9) {
        this.f42558a = r3;
        this.f42559b = r4;
        this.f42560c = r5;
        this.f42561d = r6;
        this.f42562e = r7;
        this.f42563f = r8;
        this.f42564g = r9;
    }
}
