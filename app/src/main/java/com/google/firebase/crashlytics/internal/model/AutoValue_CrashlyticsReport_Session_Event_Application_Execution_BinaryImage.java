package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage extends CrashlyticsReport.Session.Event.Application.Execution.BinaryImage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f42583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f42584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f42586d;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f42587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f42588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f42589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f42590d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f42591e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage a() {
            if (this.f42591e != 3) goto L9;
            String r7 = this.f42589c;
            if (r7 == null) goto L9;
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage(this.f42587a, this.f42588b, r7, this.f42590d, null);
        L9:
            StringBuilder r3 = new StringBuilder();
            if ((this.f42591e & 1) != 0) goto L13;
            r3.append(" baseAddress");
        L13:
            if ((this.f42591e & 2) != 0) goto L16;
            r3.append(" size");
        L16:
            if (this.f42589c != null) goto L19;
            r3.append(" name");
        L19:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder b(long r3) {
            this.f42587a = r3;
            this.f42591e = (byte) (this.f42591e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder c(String r3) {
            if (r3 == null) goto L6;
            this.f42589c = r3;
            return this;
        L6:
            throw new NullPointerException("Null name");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder d(long r3) {
            this.f42588b = r3;
            this.f42591e = (byte) (this.f42591e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder e(String r3) {
            this.f42590d = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage(long r3, long r4, String r5, String r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    public long b() {
        return this.f42583a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    public String c() {
        return this.f42585c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    public long d() {
        return this.f42584b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    public String e() {
        return this.f42586d;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof CrashlyticsReport.Session.Event.Application.Execution.BinaryImage) == false) goto L21;
        CrashlyticsReport.Session.Event.Application.Execution.BinaryImage r9 = (CrashlyticsReport.Session.Event.Application.Execution.BinaryImage) r8;
        if (this.f42583a != r9.b()) goto L21;
        if (this.f42584b != r9.d()) goto L21;
        if (this.f42585c.equals(r9.c()) == false) goto L21;
        String r3 = this.f42586d;
        if (r3 != null) goto L19;
        if (r9.e() != null) goto L21;
    L20:
        return true;
    L19:
        if (r3.equals(r9.e()) == true) goto L20;
    L21:
        return false;
    }

    public int hashCode() {
        long r3 = this.f42583a;
        int r4 = (((int) (r3 ^ (r3 >>> 32))) ^ 1000003) * 1000003;
        long r5 = this.f42584b;
        int r6 = (((r4 ^ ((int) ((r5 >>> 32) ^ r5))) * 1000003) ^ this.f42585c.hashCode()) * 1000003;
        String r7 = this.f42586d;
        if (r7 != null) goto L5;
        int r8 = 0;
    L7:
        return r6 ^ r8;
    L5:
        r8 = r7.hashCode();
        goto L7
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f42583a + ", size=" + this.f42584b + ", name=" + this.f42585c + ", uuid=" + this.f42586d + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage(long r3, long r4, String r5, String r6) {
        this.f42583a = r3;
        this.f42584b = r4;
        this.f42585c = r5;
        this.f42586d = r6;
    }
}
