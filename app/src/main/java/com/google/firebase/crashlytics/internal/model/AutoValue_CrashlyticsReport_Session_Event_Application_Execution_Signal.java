package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal extends CrashlyticsReport.Session.Event.Application.Execution.Signal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f42605c;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f42608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f42609d;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Signal a() {
            if (this.f42609d != 1) goto L11;
            String r3 = this.f42606a;
            if (r3 == null) goto L11;
            String r4 = this.f42607b;
            if (r4 == null) goto L11;
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal(r3, r4, this.f42608c, null);
        L11:
            StringBuilder r5 = new StringBuilder();
            if (this.f42606a != null) goto L15;
            r5.append(" name");
        L15:
            if (this.f42607b != null) goto L18;
            r5.append(" code");
        L18:
            if ((1 & this.f42609d) != 0) goto L21;
            r5.append(" address");
        L21:
            throw new IllegalStateException("Missing required properties:" + r5);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder b(long r3) {
            this.f42608c = r3;
            this.f42609d = (byte) (this.f42609d | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder c(String r3) {
            if (r3 == null) goto L6;
            this.f42607b = r3;
            return this;
        L6:
            throw new NullPointerException("Null code");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder d(String r3) {
            if (r3 == null) goto L6;
            this.f42606a = r3;
            return this;
        L6:
            throw new NullPointerException("Null name");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal(String r3, String r4, long r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal
    public long b() {
        return this.f42605c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal
    public String c() {
        return this.f42604b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal
    public String d() {
        return this.f42603a;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof CrashlyticsReport.Session.Event.Application.Execution.Signal) == false) goto L14;
        CrashlyticsReport.Session.Event.Application.Execution.Signal r9 = (CrashlyticsReport.Session.Event.Application.Execution.Signal) r8;
        if (this.f42603a.equals(r9.d()) == false) goto L14;
        if (this.f42604b.equals(r9.c()) == false) goto L14;
        if (this.f42605c != r9.b()) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        int r3 = (((this.f42603a.hashCode() ^ 1000003) * 1000003) ^ this.f42604b.hashCode()) * 1000003;
        long r4 = this.f42605c;
        return r3 ^ ((int) (r4 ^ (r4 >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.f42603a + ", code=" + this.f42604b + ", address=" + this.f42605c + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal(String r3, String r4, long r5) {
        this.f42603a = r3;
        this.f42604b = r4;
        this.f42605c = r5;
    }
}
