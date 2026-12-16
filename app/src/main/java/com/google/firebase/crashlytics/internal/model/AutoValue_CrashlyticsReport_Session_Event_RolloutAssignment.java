package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment extends CrashlyticsReport.Session.Event.RolloutAssignment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant f42652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f42655d;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.RolloutAssignment.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant f42656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f42658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f42659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f42660e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.Builder
        public CrashlyticsReport.Session.Event.RolloutAssignment a() {
            if (this.f42660e != 1) goto L13;
            CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant r3 = this.f42656a;
            if (r3 == null) goto L13;
            String r4 = this.f42657b;
            if (r4 == null) goto L13;
            String r5 = this.f42658c;
            if (r5 == null) goto L13;
            return new AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment(r3, r4, r5, this.f42659d, null);
        L13:
            StringBuilder r6 = new StringBuilder();
            if (this.f42656a != null) goto L17;
            r6.append(" rolloutVariant");
        L17:
            if (this.f42657b != null) goto L20;
            r6.append(" parameterKey");
        L20:
            if (this.f42658c != null) goto L23;
            r6.append(" parameterValue");
        L23:
            if ((1 & this.f42660e) != 0) goto L26;
            r6.append(" templateVersion");
        L26:
            throw new IllegalStateException("Missing required properties:" + r6);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.Builder
        public CrashlyticsReport.Session.Event.RolloutAssignment.Builder b(String r3) {
            if (r3 == null) goto L6;
            this.f42657b = r3;
            return this;
        L6:
            throw new NullPointerException("Null parameterKey");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.Builder
        public CrashlyticsReport.Session.Event.RolloutAssignment.Builder c(String r3) {
            if (r3 == null) goto L6;
            this.f42658c = r3;
            return this;
        L6:
            throw new NullPointerException("Null parameterValue");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.Builder
        public CrashlyticsReport.Session.Event.RolloutAssignment.Builder d(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant r3) {
            if (r3 == null) goto L6;
            this.f42656a = r3;
            return this;
        L6:
            throw new NullPointerException("Null rolloutVariant");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.Builder
        public CrashlyticsReport.Session.Event.RolloutAssignment.Builder e(long r3) {
            this.f42659d = r3;
            this.f42660e = (byte) (this.f42660e | 1);
            return this;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant r3, String r4, String r5, long r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment
    public String b() {
        return this.f42653b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment
    public String c() {
        return this.f42654c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment
    public CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant d() {
        return this.f42652a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment
    public long e() {
        return this.f42655d;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof CrashlyticsReport.Session.Event.RolloutAssignment) == false) goto L16;
        CrashlyticsReport.Session.Event.RolloutAssignment r9 = (CrashlyticsReport.Session.Event.RolloutAssignment) r8;
        if (this.f42652a.equals(r9.d()) == false) goto L16;
        if (this.f42653b.equals(r9.b()) == false) goto L16;
        if (this.f42654c.equals(r9.c()) == false) goto L16;
        if (this.f42655d != r9.e()) goto L16;
        return true;
    L16:
        return false;
    }

    public int hashCode() {
        int r3 = (((((this.f42652a.hashCode() ^ 1000003) * 1000003) ^ this.f42653b.hashCode()) * 1000003) ^ this.f42654c.hashCode()) * 1000003;
        long r4 = this.f42655d;
        return r3 ^ ((int) (r4 ^ (r4 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.f42652a + ", parameterKey=" + this.f42653b + ", parameterValue=" + this.f42654c + ", templateVersion=" + this.f42655d + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant r3, String r4, String r5, long r6) {
        this.f42652a = r3;
        this.f42653b = r4;
        this.f42654c = r5;
        this.f42655d = r6;
    }
}
