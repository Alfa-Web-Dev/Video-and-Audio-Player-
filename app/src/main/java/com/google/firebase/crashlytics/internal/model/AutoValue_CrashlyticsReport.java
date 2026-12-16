package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport extends CrashlyticsReport {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f42426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f42427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f42428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f42429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f42430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f42431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f42432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final CrashlyticsReport.Session f42433k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final CrashlyticsReport.FilesPayload f42434l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CrashlyticsReport.ApplicationExitInfo f42435m;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f42438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f42439d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f42440e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f42441f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f42442g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f42443h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f42444i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private CrashlyticsReport.Session f42445j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CrashlyticsReport.FilesPayload f42446k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CrashlyticsReport.ApplicationExitInfo f42447l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private byte f42448m;

        /* synthetic */ Builder(CrashlyticsReport r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport a() {
            if (this.f42448m == 1) goto L5;
        L17:
            StringBuilder r3 = new StringBuilder();
            if (this.f42436a != null) goto L21;
            r3.append(" sdkVersion");
        L21:
            if (this.f42437b != null) goto L24;
            r3.append(" gmpAppId");
        L24:
            if ((1 & this.f42448m) != 0) goto L27;
            r3.append(" platform");
        L27:
            if (this.f42439d != null) goto L30;
            r3.append(" installationUuid");
        L30:
            if (this.f42443h != null) goto L33;
            r3.append(" buildVersion");
        L33:
            if (this.f42444i != null) goto L36;
            r3.append(" displayVersion");
        L36:
            throw new IllegalStateException("Missing required properties:" + r3);
        L5:
            if (this.f42436a == null) goto L17;
            if (this.f42437b == null) goto L17;
            if (this.f42439d == null) goto L17;
            if (this.f42443h == null) goto L17;
            if (this.f42444i == null) goto L17;
            return new AutoValue_CrashlyticsReport(this.f42436a, this.f42437b, this.f42438c, this.f42439d, this.f42440e, this.f42441f, this.f42442g, this.f42443h, this.f42444i, this.f42445j, this.f42446k, this.f42447l, null);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder b(CrashlyticsReport.ApplicationExitInfo r3) {
            this.f42447l = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder c(String r3) {
            this.f42442g = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder d(String r3) {
            if (r3 == null) goto L6;
            this.f42443h = r3;
            return this;
        L6:
            throw new NullPointerException("Null buildVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder e(String r3) {
            if (r3 == null) goto L6;
            this.f42444i = r3;
            return this;
        L6:
            throw new NullPointerException("Null displayVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder f(String r3) {
            this.f42441f = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder g(String r3) {
            this.f42440e = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder h(String r3) {
            if (r3 == null) goto L6;
            this.f42437b = r3;
            return this;
        L6:
            throw new NullPointerException("Null gmpAppId");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder i(String r3) {
            if (r3 == null) goto L6;
            this.f42439d = r3;
            return this;
        L6:
            throw new NullPointerException("Null installationUuid");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder j(CrashlyticsReport.FilesPayload r3) {
            this.f42446k = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder k(int r3) {
            this.f42438c = r3;
            this.f42448m = (byte) (this.f42448m | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder l(String r3) {
            if (r3 == null) goto L6;
            this.f42436a = r3;
            return this;
        L6:
            throw new NullPointerException("Null sdkVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder m(CrashlyticsReport.Session r3) {
            this.f42445j = r3;
            return this;
        }

        Builder() {
        }

        private Builder(CrashlyticsReport r3) {
            this.f42436a = r3.m();
            this.f42437b = r3.i();
            this.f42438c = r3.l();
            this.f42439d = r3.j();
            this.f42440e = r3.h();
            this.f42441f = r3.g();
            this.f42442g = r3.d();
            this.f42443h = r3.e();
            this.f42444i = r3.f();
            this.f42445j = r3.n();
            this.f42446k = r3.k();
            this.f42447l = r3.c();
            this.f42448m = 1;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport(String r3, String r4, int r5, String r6, String r7, String r8, String r9, String r10, String r11, CrashlyticsReport.Session r12, CrashlyticsReport.FilesPayload r13, CrashlyticsReport.ApplicationExitInfo r14, AnonymousClass1 r15) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public CrashlyticsReport.ApplicationExitInfo c() {
        return this.f42435m;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String d() {
        return this.f42430h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String e() {
        return this.f42431i;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport) == false) goto L62;
        CrashlyticsReport r6 = (CrashlyticsReport) r5;
        if (this.f42424b.equals(r6.m()) == false) goto L62;
        if (this.f42425c.equals(r6.i()) == false) goto L62;
        if (this.f42426d != r6.l()) goto L62;
        if (this.f42427e.equals(r6.j()) == false) goto L62;
        String r3 = this.f42428f;
        if (r3 != null) goto L21;
        if (r6.h() != null) goto L62;
    L22:
        String r4 = this.f42429g;
        if (r4 != null) goto L28;
        if (r6.g() != null) goto L62;
    L29:
        String r7 = this.f42430h;
        if (r7 != null) goto L35;
        if (r6.d() != null) goto L62;
    L37:
        if (this.f42431i.equals(r6.e()) == false) goto L62;
        if (this.f42432j.equals(r6.f()) == false) goto L62;
        CrashlyticsReport.Session r8 = this.f42433k;
        if (r8 != null) goto L46;
        if (r6.n() != null) goto L62;
    L47:
        CrashlyticsReport.FilesPayload r9 = this.f42434l;
        if (r9 != null) goto L53;
        if (r6.k() != null) goto L62;
    L54:
        CrashlyticsReport.ApplicationExitInfo r10 = this.f42435m;
        if (r10 != null) goto L60;
        if (r6.c() != null) goto L62;
    L61:
        return true;
    L60:
        if (r10.equals(r6.c()) == false) goto L62;
    L53:
        if (r9.equals(r6.k()) == false) goto L62;
    L46:
        if (r8.equals(r6.n()) == false) goto L62;
    L35:
        if (r7.equals(r6.d()) == false) goto L62;
    L28:
        if (r4.equals(r6.g()) == false) goto L62;
    L21:
        if (r3.equals(r6.h()) == true) goto L22;
    L62:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String f() {
        return this.f42432j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String g() {
        return this.f42429g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String h() {
        return this.f42428f;
    }

    public int hashCode() {
        int r3 = (((((((this.f42424b.hashCode() ^ 1000003) * 1000003) ^ this.f42425c.hashCode()) * 1000003) ^ this.f42426d) * 1000003) ^ this.f42427e.hashCode()) * 1000003;
        String r4 = this.f42428f;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 ^ r6) * 1000003;
        String r8 = this.f42429g;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 ^ r9) * 1000003;
        String r11 = this.f42430h;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (((((r10 ^ r12) * 1000003) ^ this.f42431i.hashCode()) * 1000003) ^ this.f42432j.hashCode()) * 1000003;
        CrashlyticsReport.Session r14 = this.f42433k;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 ^ r15) * 1000003;
        CrashlyticsReport.FilesPayload r17 = this.f42434l;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (r16 ^ r18) * 1000003;
        CrashlyticsReport.ApplicationExitInfo r20 = this.f42435m;
        if (r20 == null) goto L27;
        r5 = r20.hashCode();
    L27:
        return r19 ^ r5;
    L21:
        r18 = r17.hashCode();
        goto L22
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

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String i() {
        return this.f42425c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String j() {
        return this.f42427e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public CrashlyticsReport.FilesPayload k() {
        return this.f42434l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public int l() {
        return this.f42426d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String m() {
        return this.f42424b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public CrashlyticsReport.Session n() {
        return this.f42433k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    protected CrashlyticsReport.Builder o() {
        return new Builder(this, null);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f42424b + ", gmpAppId=" + this.f42425c + ", platform=" + this.f42426d + ", installationUuid=" + this.f42427e + ", firebaseInstallationId=" + this.f42428f + ", firebaseAuthenticationToken=" + this.f42429g + ", appQualitySessionId=" + this.f42430h + ", buildVersion=" + this.f42431i + ", displayVersion=" + this.f42432j + ", session=" + this.f42433k + ", ndkPayload=" + this.f42434l + ", appExitInfo=" + this.f42435m + "}";
    }

    private AutoValue_CrashlyticsReport(String r3, String r4, int r5, String r6, String r7, String r8, String r9, String r10, String r11, CrashlyticsReport.Session r12, CrashlyticsReport.FilesPayload r13, CrashlyticsReport.ApplicationExitInfo r14) {
        this.f42424b = r3;
        this.f42425c = r4;
        this.f42426d = r5;
        this.f42427e = r6;
        this.f42428f = r7;
        this.f42429g = r8;
        this.f42430h = r9;
        this.f42431i = r10;
        this.f42432j = r11;
        this.f42433k = r12;
        this.f42434l = r13;
        this.f42435m = r14;
    }
}
