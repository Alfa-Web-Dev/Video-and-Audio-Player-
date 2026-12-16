package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event extends CrashlyticsReport.Session.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f42545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Application f42547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Device f42548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.Log f42549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CrashlyticsReport.Session.Event.RolloutsState f42550f;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f42551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Application f42553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Device f42554d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.Log f42555e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CrashlyticsReport.Session.Event.RolloutsState f42556f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte f42557g;

        /* synthetic */ Builder(CrashlyticsReport.Session.Event r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event a() {
            if (this.f42557g != 1) goto L13;
            String r5 = this.f42552b;
            if (r5 == null) goto L13;
            CrashlyticsReport.Session.Event.Application r6 = this.f42553c;
            if (r6 == null) goto L13;
            CrashlyticsReport.Session.Event.Device r7 = this.f42554d;
            if (r7 == null) goto L13;
            return new AutoValue_CrashlyticsReport_Session_Event(this.f42551a, r5, r6, r7, this.f42555e, this.f42556f, null);
        L13:
            StringBuilder r3 = new StringBuilder();
            if ((1 & this.f42557g) != 0) goto L17;
            r3.append(" timestamp");
        L17:
            if (this.f42552b != null) goto L20;
            r3.append(" type");
        L20:
            if (this.f42553c != null) goto L23;
            r3.append(" app");
        L23:
            if (this.f42554d != null) goto L26;
            r3.append(" device");
        L26:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder b(CrashlyticsReport.Session.Event.Application r3) {
            if (r3 == null) goto L6;
            this.f42553c = r3;
            return this;
        L6:
            throw new NullPointerException("Null app");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder c(CrashlyticsReport.Session.Event.Device r3) {
            if (r3 == null) goto L6;
            this.f42554d = r3;
            return this;
        L6:
            throw new NullPointerException("Null device");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder d(CrashlyticsReport.Session.Event.Log r3) {
            this.f42555e = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder e(CrashlyticsReport.Session.Event.RolloutsState r3) {
            this.f42556f = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder f(long r3) {
            this.f42551a = r3;
            this.f42557g = (byte) (this.f42557g | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder g(String r3) {
            if (r3 == null) goto L6;
            this.f42552b = r3;
            return this;
        L6:
            throw new NullPointerException("Null type");
        }

        Builder() {
        }

        private Builder(CrashlyticsReport.Session.Event r3) {
            this.f42551a = r3.f();
            this.f42552b = r3.g();
            this.f42553c = r3.b();
            this.f42554d = r3.c();
            this.f42555e = r3.d();
            this.f42556f = r3.e();
            this.f42557g = 1;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event(long r3, String r4, CrashlyticsReport.Session.Event.Application r5, CrashlyticsReport.Session.Event.Device r6, CrashlyticsReport.Session.Event.Log r7, CrashlyticsReport.Session.Event.RolloutsState r8, AnonymousClass1 r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public CrashlyticsReport.Session.Event.Application b() {
        return this.f42547c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public CrashlyticsReport.Session.Event.Device c() {
        return this.f42548d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public CrashlyticsReport.Session.Event.Log d() {
        return this.f42549e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public CrashlyticsReport.Session.Event.RolloutsState e() {
        return this.f42550f;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof CrashlyticsReport.Session.Event) == false) goto L30;
        CrashlyticsReport.Session.Event r9 = (CrashlyticsReport.Session.Event) r8;
        if (this.f42545a != r9.f()) goto L30;
        if (this.f42546b.equals(r9.g()) == false) goto L30;
        if (this.f42547c.equals(r9.b()) == false) goto L30;
        if (this.f42548d.equals(r9.c()) == false) goto L30;
        CrashlyticsReport.Session.Event.Log r3 = this.f42549e;
        if (r3 != null) goto L21;
        if (r9.d() != null) goto L30;
    L22:
        CrashlyticsReport.Session.Event.RolloutsState r4 = this.f42550f;
        if (r4 != null) goto L28;
        if (r9.e() != null) goto L30;
    L29:
        return true;
    L28:
        if (r4.equals(r9.e()) == false) goto L30;
    L21:
        if (r3.equals(r9.d()) == true) goto L22;
    L30:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public long f() {
        return this.f42545a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public String g() {
        return this.f42546b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public CrashlyticsReport.Session.Event.Builder h() {
        return new Builder(this, null);
    }

    public int hashCode() {
        long r3 = this.f42545a;
        int r4 = (((((((((int) (r3 ^ (r3 >>> 32))) ^ 1000003) * 1000003) ^ this.f42546b.hashCode()) * 1000003) ^ this.f42547c.hashCode()) * 1000003) ^ this.f42548d.hashCode()) * 1000003;
        CrashlyticsReport.Session.Event.Log r5 = this.f42549e;
        int r6 = 0;
        if (r5 != null) goto L5;
        int r7 = 0;
    L6:
        int r8 = (r4 ^ r7) * 1000003;
        CrashlyticsReport.Session.Event.RolloutsState r9 = this.f42550f;
        if (r9 == null) goto L11;
        r6 = r9.hashCode();
    L11:
        return r8 ^ r6;
    L5:
        r7 = r5.hashCode();
        goto L6
    }

    public String toString() {
        return "Event{timestamp=" + this.f42545a + ", type=" + this.f42546b + ", app=" + this.f42547c + ", device=" + this.f42548d + ", log=" + this.f42549e + ", rollouts=" + this.f42550f + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event(long r3, String r4, CrashlyticsReport.Session.Event.Application r5, CrashlyticsReport.Session.Event.Device r6, CrashlyticsReport.Session.Event.Log r7, CrashlyticsReport.Session.Event.RolloutsState r8) {
        this.f42545a = r3;
        this.f42546b = r4;
        this.f42547c = r5;
        this.f42548d = r6;
        this.f42549e = r7;
        this.f42550f = r8;
    }
}
