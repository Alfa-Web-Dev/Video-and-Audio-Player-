package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception extends CrashlyticsReport.Session.Event.Application.Execution.Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f42594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Application.Execution.Exception f42595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f42596e;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f42599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Application.Execution.Exception f42600d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f42601e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f42602f;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception a() {
            if (this.f42602f != 1) goto L11;
            String r3 = this.f42597a;
            if (r3 == null) goto L11;
            List r5 = this.f42599c;
            if (r5 == null) goto L11;
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception(r3, this.f42598b, r5, this.f42600d, this.f42601e, null);
        L11:
            StringBuilder r4 = new StringBuilder();
            if (this.f42597a != null) goto L15;
            r4.append(" type");
        L15:
            if (this.f42599c != null) goto L18;
            r4.append(" frames");
        L18:
            if ((1 & this.f42602f) != 0) goto L21;
            r4.append(" overflowCount");
        L21:
            throw new IllegalStateException("Missing required properties:" + r4);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder b(CrashlyticsReport.Session.Event.Application.Execution.Exception r3) {
            this.f42600d = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder c(List r3) {
            if (r3 == null) goto L6;
            this.f42599c = r3;
            return this;
        L6:
            throw new NullPointerException("Null frames");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder d(int r3) {
            this.f42601e = r3;
            this.f42602f = (byte) (this.f42602f | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder e(String r3) {
            this.f42598b = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder f(String r3) {
            if (r3 == null) goto L6;
            this.f42597a = r3;
            return this;
        L6:
            throw new NullPointerException("Null type");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception(String r3, String r4, List r5, CrashlyticsReport.Session.Event.Application.Execution.Exception r6, int r7, AnonymousClass1 r8) {
        this(r3, r4, r5, r6, r7);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    public CrashlyticsReport.Session.Event.Application.Execution.Exception b() {
        return this.f42595d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    public List c() {
        return this.f42594c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    public int d() {
        return this.f42596e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    public String e() {
        return this.f42593b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.Session.Event.Application.Execution.Exception) == false) goto L28;
        CrashlyticsReport.Session.Event.Application.Execution.Exception r6 = (CrashlyticsReport.Session.Event.Application.Execution.Exception) r5;
        if (this.f42592a.equals(r6.f()) == false) goto L28;
        String r3 = this.f42593b;
        if (r3 != null) goto L15;
        if (r6.e() != null) goto L28;
    L17:
        if (this.f42594c.equals(r6.c()) == false) goto L28;
        CrashlyticsReport.Session.Event.Application.Execution.Exception r4 = this.f42595d;
        if (r4 != null) goto L24;
        if (r6.b() != null) goto L28;
    L26:
        if (this.f42596e != r6.d()) goto L28;
        return true;
    L24:
        if (r4.equals(r6.b()) == false) goto L28;
    L15:
        if (r3.equals(r6.e()) == true) goto L17;
    L28:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    public String f() {
        return this.f42592a;
    }

    public int hashCode() {
        int r3 = (this.f42592a.hashCode() ^ 1000003) * 1000003;
        String r4 = this.f42593b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (((r3 ^ r6) * 1000003) ^ this.f42594c.hashCode()) * 1000003;
        CrashlyticsReport.Session.Event.Application.Execution.Exception r8 = this.f42595d;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return ((r7 ^ r5) * 1000003) ^ this.f42596e;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public String toString() {
        return "Exception{type=" + this.f42592a + ", reason=" + this.f42593b + ", frames=" + this.f42594c + ", causedBy=" + this.f42595d + ", overflowCount=" + this.f42596e + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception(String r3, String r4, List r5, CrashlyticsReport.Session.Event.Application.Execution.Exception r6, int r7) {
        this.f42592a = r3;
        this.f42593b = r4;
        this.f42594c = r5;
        this.f42595d = r6;
        this.f42596e = r7;
    }
}
