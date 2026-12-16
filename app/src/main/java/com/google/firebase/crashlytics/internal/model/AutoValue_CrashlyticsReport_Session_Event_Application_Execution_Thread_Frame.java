package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f42617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f42620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f42621e;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f42622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f42624c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f42625d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f42626e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f42627f;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame a() {
            if (this.f42627f != 7) goto L9;
            String r5 = this.f42623b;
            if (r5 == null) goto L9;
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame(this.f42622a, r5, this.f42624c, this.f42625d, this.f42626e, null);
        L9:
            StringBuilder r3 = new StringBuilder();
            if ((this.f42627f & 1) != 0) goto L13;
            r3.append(" pc");
        L13:
            if (this.f42623b != null) goto L16;
            r3.append(" symbol");
        L16:
            if ((this.f42627f & 2) != 0) goto L19;
            r3.append(" offset");
        L19:
            if ((this.f42627f & 4) != 0) goto L22;
            r3.append(" importance");
        L22:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder b(String r3) {
            this.f42624c = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder c(int r3) {
            this.f42626e = r3;
            this.f42627f = (byte) (this.f42627f | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder d(long r3) {
            this.f42625d = r3;
            this.f42627f = (byte) (this.f42627f | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder e(long r3) {
            this.f42622a = r3;
            this.f42627f = (byte) (this.f42627f | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder f(String r3) {
            if (r3 == null) goto L6;
            this.f42623b = r3;
            return this;
        L6:
            throw new NullPointerException("Null symbol");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame(long r3, String r4, String r5, long r6, int r7, AnonymousClass1 r8) {
        this(r3, r4, r5, r6, r7);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public String b() {
        return this.f42619c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public int c() {
        return this.f42621e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public long d() {
        return this.f42620d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public long e() {
        return this.f42617a;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame) == false) goto L23;
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame r9 = (CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame) r8;
        if (this.f42617a != r9.e()) goto L23;
        if (this.f42618b.equals(r9.f()) == false) goto L23;
        String r3 = this.f42619c;
        if (r3 != null) goto L17;
        if (r9.b() != null) goto L23;
    L19:
        if (this.f42620d != r9.d()) goto L23;
        if (this.f42621e != r9.c()) goto L23;
        return true;
    L17:
        if (r3.equals(r9.b()) == true) goto L19;
    L23:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public String f() {
        return this.f42618b;
    }

    public int hashCode() {
        long r3 = this.f42617a;
        int r4 = (((((int) (r3 ^ (r3 >>> 32))) ^ 1000003) * 1000003) ^ this.f42618b.hashCode()) * 1000003;
        String r5 = this.f42619c;
        if (r5 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r4 ^ r6) * 1000003;
        long r8 = this.f42620d;
        return ((r7 ^ ((int) ((r8 >>> 32) ^ r8))) * 1000003) ^ this.f42621e;
    L5:
        r6 = r5.hashCode();
        goto L6
    }

    public String toString() {
        return "Frame{pc=" + this.f42617a + ", symbol=" + this.f42618b + ", file=" + this.f42619c + ", offset=" + this.f42620d + ", importance=" + this.f42621e + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame(long r3, String r4, String r5, long r6, int r7) {
        this.f42617a = r3;
        this.f42618b = r4;
        this.f42619c = r5;
        this.f42620d = r6;
        this.f42621e = r7;
    }
}
