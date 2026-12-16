package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session extends CrashlyticsReport.Session {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f42489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f42490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f42491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CrashlyticsReport.Session.Application f42492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CrashlyticsReport.Session.User f42493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CrashlyticsReport.Session.OperatingSystem f42494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CrashlyticsReport.Session.Device f42495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f42496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f42497l;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f42500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f42501d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f42502e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f42503f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private CrashlyticsReport.Session.Application f42504g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CrashlyticsReport.Session.User f42505h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private CrashlyticsReport.Session.OperatingSystem f42506i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private CrashlyticsReport.Session.Device f42507j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List f42508k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f42509l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private byte f42510m;

        /* synthetic */ Builder(CrashlyticsReport.Session r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session a() {
            if (this.f42510m != 7) goto L13;
            String r4 = this.f42498a;
            if (r4 == null) goto L13;
            String r5 = this.f42499b;
            if (r5 == null) goto L13;
            CrashlyticsReport.Session.Application r11 = this.f42504g;
            if (r11 == null) goto L13;
            return new AutoValue_CrashlyticsReport_Session(r4, r5, this.f42500c, this.f42501d, this.f42502e, this.f42503f, r11, this.f42505h, this.f42506i, this.f42507j, this.f42508k, this.f42509l, null);
        L13:
            StringBuilder r3 = new StringBuilder();
            if (this.f42498a != null) goto L17;
            r3.append(" generator");
        L17:
            if (this.f42499b != null) goto L20;
            r3.append(" identifier");
        L20:
            if ((this.f42510m & 1) != 0) goto L23;
            r3.append(" startedAt");
        L23:
            if ((this.f42510m & 2) != 0) goto L26;
            r3.append(" crashed");
        L26:
            if (this.f42504g != null) goto L29;
            r3.append(" app");
        L29:
            if ((this.f42510m & 4) != 0) goto L32;
            r3.append(" generatorType");
        L32:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder b(CrashlyticsReport.Session.Application r3) {
            if (r3 == null) goto L6;
            this.f42504g = r3;
            return this;
        L6:
            throw new NullPointerException("Null app");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder c(String r3) {
            this.f42500c = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder d(boolean r3) {
            this.f42503f = r3;
            this.f42510m = (byte) (this.f42510m | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder e(CrashlyticsReport.Session.Device r3) {
            this.f42507j = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder f(Long r3) {
            this.f42502e = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder g(List r3) {
            this.f42508k = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder h(String r3) {
            if (r3 == null) goto L6;
            this.f42498a = r3;
            return this;
        L6:
            throw new NullPointerException("Null generator");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder i(int r3) {
            this.f42509l = r3;
            this.f42510m = (byte) (this.f42510m | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder j(String r3) {
            if (r3 == null) goto L6;
            this.f42499b = r3;
            return this;
        L6:
            throw new NullPointerException("Null identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder l(CrashlyticsReport.Session.OperatingSystem r3) {
            this.f42506i = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder m(long r3) {
            this.f42501d = r3;
            this.f42510m = (byte) (this.f42510m | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder n(CrashlyticsReport.Session.User r3) {
            this.f42505h = r3;
            return this;
        }

        Builder() {
        }

        private Builder(CrashlyticsReport.Session r3) {
            this.f42498a = r3.g();
            this.f42499b = r3.i();
            this.f42500c = r3.c();
            this.f42501d = r3.l();
            this.f42502e = r3.e();
            this.f42503f = r3.n();
            this.f42504g = r3.b();
            this.f42505h = r3.m();
            this.f42506i = r3.k();
            this.f42507j = r3.d();
            this.f42508k = r3.f();
            this.f42509l = r3.h();
            this.f42510m = 7;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session(String r3, String r4, String r5, long r6, Long r7, boolean r8, CrashlyticsReport.Session.Application r9, CrashlyticsReport.Session.User r10, CrashlyticsReport.Session.OperatingSystem r11, CrashlyticsReport.Session.Device r12, List r13, int r14, AnonymousClass1 r15) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.Application b() {
        return this.f42492g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public String c() {
        return this.f42488c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.Device d() {
        return this.f42495j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public Long e() {
        return this.f42490e;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof CrashlyticsReport.Session) == false) goto L62;
        CrashlyticsReport.Session r9 = (CrashlyticsReport.Session) r8;
        if (this.f42486a.equals(r9.g()) == false) goto L62;
        if (this.f42487b.equals(r9.i()) == false) goto L62;
        String r3 = this.f42488c;
        if (r3 != null) goto L17;
        if (r9.c() != null) goto L62;
    L19:
        if (this.f42489d != r9.l()) goto L62;
        Long r4 = this.f42490e;
        if (r4 != null) goto L26;
        if (r9.e() != null) goto L62;
    L28:
        if (this.f42491f != r9.n()) goto L62;
        if (this.f42492g.equals(r9.b()) == false) goto L62;
        CrashlyticsReport.Session.User r5 = this.f42493h;
        if (r5 != null) goto L37;
        if (r9.m() != null) goto L62;
    L38:
        CrashlyticsReport.Session.OperatingSystem r6 = this.f42494i;
        if (r6 != null) goto L44;
        if (r9.k() != null) goto L62;
    L45:
        CrashlyticsReport.Session.Device r7 = this.f42495j;
        if (r7 != null) goto L51;
        if (r9.d() != null) goto L62;
    L52:
        List r10 = this.f42496k;
        if (r10 != null) goto L58;
        if (r9.f() != null) goto L62;
    L60:
        if (this.f42497l != r9.h()) goto L62;
        return true;
    L58:
        if (r10.equals(r9.f()) == false) goto L62;
    L51:
        if (r7.equals(r9.d()) == false) goto L62;
    L44:
        if (r6.equals(r9.k()) == false) goto L62;
    L37:
        if (r5.equals(r9.m()) == false) goto L62;
    L26:
        if (r4.equals(r9.e()) == false) goto L62;
    L17:
        if (r3.equals(r9.c()) == true) goto L19;
    L62:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public List f() {
        return this.f42496k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public String g() {
        return this.f42486a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public int h() {
        return this.f42497l;
    }

    public int hashCode() {
        int r3 = (((this.f42486a.hashCode() ^ 1000003) * 1000003) ^ this.f42487b.hashCode()) * 1000003;
        String r4 = this.f42488c;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        long r7 = this.f42489d;
        int r8 = (((r3 ^ r6) * 1000003) ^ ((int) (r7 ^ (r7 >>> 32)))) * 1000003;
        Long r9 = this.f42490e;
        if (r9 != null) goto L9;
        int r10 = 0;
    L10:
        int r11 = (r8 ^ r10) * 1000003;
        if (this.f42491f == false) goto L13;
        int r12 = 1231;
    L14:
        int r13 = (((r11 ^ r12) * 1000003) ^ this.f42492g.hashCode()) * 1000003;
        CrashlyticsReport.Session.User r14 = this.f42493h;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 ^ r15) * 1000003;
        CrashlyticsReport.Session.OperatingSystem r17 = this.f42494i;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (r16 ^ r18) * 1000003;
        CrashlyticsReport.Session.Device r20 = this.f42495j;
        if (r20 != null) goto L25;
        int r21 = 0;
    L26:
        int r22 = (r19 ^ r21) * 1000003;
        List r23 = this.f42496k;
        if (r23 == null) goto L31;
        r5 = r23.hashCode();
    L31:
        return ((r22 ^ r5) * 1000003) ^ this.f42497l;
    L25:
        r21 = r20.hashCode();
        goto L26
    L21:
        r18 = r17.hashCode();
        goto L22
    L17:
        r15 = r14.hashCode();
        goto L18
    L13:
        r12 = 1237;
        goto L14
    L9:
        r10 = r9.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public String i() {
        return this.f42487b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.OperatingSystem k() {
        return this.f42494i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public long l() {
        return this.f42489d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.User m() {
        return this.f42493h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public boolean n() {
        return this.f42491f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.Builder o() {
        return new Builder(this, null);
    }

    public String toString() {
        return "Session{generator=" + this.f42486a + ", identifier=" + this.f42487b + ", appQualitySessionId=" + this.f42488c + ", startedAt=" + this.f42489d + ", endedAt=" + this.f42490e + ", crashed=" + this.f42491f + ", app=" + this.f42492g + ", user=" + this.f42493h + ", os=" + this.f42494i + ", device=" + this.f42495j + ", events=" + this.f42496k + ", generatorType=" + this.f42497l + "}";
    }

    private AutoValue_CrashlyticsReport_Session(String r3, String r4, String r5, long r6, Long r7, boolean r8, CrashlyticsReport.Session.Application r9, CrashlyticsReport.Session.User r10, CrashlyticsReport.Session.OperatingSystem r11, CrashlyticsReport.Session.Device r12, List r13, int r14) {
        this.f42486a = r3;
        this.f42487b = r4;
        this.f42488c = r5;
        this.f42489d = r6;
        this.f42490e = r7;
        this.f42491f = r8;
        this.f42492g = r9;
        this.f42493h = r10;
        this.f42494i = r11;
        this.f42495j = r12;
        this.f42496k = r13;
        this.f42497l = r14;
    }
}
