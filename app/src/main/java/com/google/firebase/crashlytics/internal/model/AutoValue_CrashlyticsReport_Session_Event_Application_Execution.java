package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution extends CrashlyticsReport.Session.Event.Application.Execution {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f42573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Application.Execution.Exception f42574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CrashlyticsReport.ApplicationExitInfo f42575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Application.Execution.Signal f42576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f42577e;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f42578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Application.Execution.Exception f42579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CrashlyticsReport.ApplicationExitInfo f42580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Application.Execution.Signal f42581d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f42582e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution a() {
            CrashlyticsReport.Session.Event.Application.Execution.Signal r4 = this.f42581d;
            if (r4 == null) goto L9;
            List r5 = this.f42582e;
            if (r5 == null) goto L9;
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution(this.f42578a, this.f42579b, this.f42580c, r4, r5, null);
        L9:
            StringBuilder r3 = new StringBuilder();
            if (this.f42581d != null) goto L13;
            r3.append(" signal");
        L13:
            if (this.f42582e != null) goto L16;
            r3.append(" binaries");
        L16:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Builder b(CrashlyticsReport.ApplicationExitInfo r3) {
            this.f42580c = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Builder c(List r3) {
            if (r3 == null) goto L6;
            this.f42582e = r3;
            return this;
        L6:
            throw new NullPointerException("Null binaries");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Builder d(CrashlyticsReport.Session.Event.Application.Execution.Exception r3) {
            this.f42579b = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Builder e(CrashlyticsReport.Session.Event.Application.Execution.Signal r3) {
            if (r3 == null) goto L6;
            this.f42581d = r3;
            return this;
        L6:
            throw new NullPointerException("Null signal");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Builder f(List r3) {
            this.f42578a = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_Application_Execution(List r3, CrashlyticsReport.Session.Event.Application.Execution.Exception r4, CrashlyticsReport.ApplicationExitInfo r5, CrashlyticsReport.Session.Event.Application.Execution.Signal r6, List r7, AnonymousClass1 r8) {
        this(r3, r4, r5, r6, r7);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    public CrashlyticsReport.ApplicationExitInfo b() {
        return this.f42575c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    public List c() {
        return this.f42577e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    public CrashlyticsReport.Session.Event.Application.Execution.Exception d() {
        return this.f42574b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    public CrashlyticsReport.Session.Event.Application.Execution.Signal e() {
        return this.f42576d;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.Session.Event.Application.Execution) == false) goto L33;
        CrashlyticsReport.Session.Event.Application.Execution r6 = (CrashlyticsReport.Session.Event.Application.Execution) r5;
        List r3 = this.f42573a;
        if (r3 != null) goto L13;
        if (r6.f() != null) goto L33;
    L14:
        CrashlyticsReport.Session.Event.Application.Execution.Exception r4 = this.f42574b;
        if (r4 != null) goto L20;
        if (r6.d() != null) goto L33;
    L21:
        CrashlyticsReport.ApplicationExitInfo r7 = this.f42575c;
        if (r7 != null) goto L27;
        if (r6.b() != null) goto L33;
    L29:
        if (this.f42576d.equals(r6.e()) == false) goto L33;
        if (this.f42577e.equals(r6.c()) == false) goto L33;
        return true;
    L27:
        if (r7.equals(r6.b()) == false) goto L33;
    L20:
        if (r4.equals(r6.d()) == false) goto L33;
    L13:
        if (r3.equals(r6.f()) == true) goto L14;
    L33:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    public List f() {
        return this.f42573a;
    }

    public int hashCode() {
        List r3 = this.f42573a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (r5 ^ 1000003) * 1000003;
        CrashlyticsReport.Session.Event.Application.Execution.Exception r7 = this.f42574b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 ^ r8) * 1000003;
        CrashlyticsReport.ApplicationExitInfo r10 = this.f42575c;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return ((((r9 ^ r4) * 1000003) ^ this.f42576d.hashCode()) * 1000003) ^ this.f42577e.hashCode();
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "Execution{threads=" + this.f42573a + ", exception=" + this.f42574b + ", appExitInfo=" + this.f42575c + ", signal=" + this.f42576d + ", binaries=" + this.f42577e + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application_Execution(List r3, CrashlyticsReport.Session.Event.Application.Execution.Exception r4, CrashlyticsReport.ApplicationExitInfo r5, CrashlyticsReport.Session.Event.Application.Execution.Signal r6, List r7) {
        this.f42573a = r3;
        this.f42574b = r4;
        this.f42575c = r5;
        this.f42576d = r6;
        this.f42577e = r7;
    }
}
