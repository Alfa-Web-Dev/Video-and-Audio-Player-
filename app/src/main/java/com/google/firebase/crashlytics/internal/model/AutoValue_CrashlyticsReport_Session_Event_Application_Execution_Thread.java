package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread extends CrashlyticsReport.Session.Event.Application.Execution.Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f42612c;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f42614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f42615c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f42616d;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread a() {
            if (this.f42616d != 1) goto L11;
            String r3 = this.f42613a;
            if (r3 == null) goto L11;
            List r4 = this.f42615c;
            if (r4 == null) goto L11;
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread(r3, this.f42614b, r4, null);
        L11:
            StringBuilder r5 = new StringBuilder();
            if (this.f42613a != null) goto L15;
            r5.append(" name");
        L15:
            if ((1 & this.f42616d) != 0) goto L18;
            r5.append(" importance");
        L18:
            if (this.f42615c != null) goto L21;
            r5.append(" frames");
        L21:
            throw new IllegalStateException("Missing required properties:" + r5);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder b(List r3) {
            if (r3 == null) goto L6;
            this.f42615c = r3;
            return this;
        L6:
            throw new NullPointerException("Null frames");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder c(int r3) {
            this.f42614b = r3;
            this.f42616d = (byte) (this.f42616d | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder d(String r3) {
            if (r3 == null) goto L6;
            this.f42613a = r3;
            return this;
        L6:
            throw new NullPointerException("Null name");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread(String r3, int r4, List r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread
    public List b() {
        return this.f42612c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread
    public int c() {
        return this.f42611b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread
    public String d() {
        return this.f42610a;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.Session.Event.Application.Execution.Thread) == false) goto L14;
        CrashlyticsReport.Session.Event.Application.Execution.Thread r6 = (CrashlyticsReport.Session.Event.Application.Execution.Thread) r5;
        if (this.f42610a.equals(r6.d()) == false) goto L14;
        if (this.f42611b != r6.c()) goto L14;
        if (this.f42612c.equals(r6.b()) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        return ((((this.f42610a.hashCode() ^ 1000003) * 1000003) ^ this.f42611b) * 1000003) ^ this.f42612c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.f42610a + ", importance=" + this.f42611b + ", frames=" + this.f42612c + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread(String r3, int r4, List r5) {
        this.f42610a = r3;
        this.f42611b = r4;
        this.f42612c = r5;
    }
}
