package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_ApplicationExitInfo extends CrashlyticsReport.ApplicationExitInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f42452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f42453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f42454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f42455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f42456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f42457i;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_ApplicationExitInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.ApplicationExitInfo.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f42458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f42460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f42461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f42462e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f42463f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f42464g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f42465h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List f42466i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte f42467j;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo a() {
            if (this.f42467j != 63) goto L9;
            String r5 = this.f42459b;
            if (r5 == null) goto L9;
            return new AutoValue_CrashlyticsReport_ApplicationExitInfo(this.f42458a, r5, this.f42460c, this.f42461d, this.f42462e, this.f42463f, this.f42464g, this.f42465h, this.f42466i, null);
        L9:
            StringBuilder r3 = new StringBuilder();
            if ((this.f42467j & 1) != 0) goto L13;
            r3.append(" pid");
        L13:
            if (this.f42459b != null) goto L16;
            r3.append(" processName");
        L16:
            if ((this.f42467j & 2) != 0) goto L19;
            r3.append(" reasonCode");
        L19:
            if ((this.f42467j & 4) != 0) goto L22;
            r3.append(" importance");
        L22:
            if ((this.f42467j & 8) != 0) goto L25;
            r3.append(" pss");
        L25:
            if ((this.f42467j & 16) != 0) goto L28;
            r3.append(" rss");
        L28:
            if ((this.f42467j & 32) != 0) goto L31;
            r3.append(" timestamp");
        L31:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder b(List r3) {
            this.f42466i = r3;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder c(int r3) {
            this.f42461d = r3;
            this.f42467j = (byte) (this.f42467j | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder d(int r3) {
            this.f42458a = r3;
            this.f42467j = (byte) (this.f42467j | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder e(String r3) {
            if (r3 == null) goto L6;
            this.f42459b = r3;
            return this;
        L6:
            throw new NullPointerException("Null processName");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder f(long r3) {
            this.f42462e = r3;
            this.f42467j = (byte) (this.f42467j | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder g(int r3) {
            this.f42460c = r3;
            this.f42467j = (byte) (this.f42467j | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder h(long r3) {
            this.f42463f = r3;
            this.f42467j = (byte) (this.f42467j | 16);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder i(long r3) {
            this.f42464g = r3;
            this.f42467j = (byte) (this.f42467j | 32);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.Builder
        public CrashlyticsReport.ApplicationExitInfo.Builder j(String r3) {
            this.f42465h = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_ApplicationExitInfo(int r3, String r4, int r5, int r6, long r7, long r8, long r9, String r11, List r12, AnonymousClass1 r13) {
        this(r3, r4, r5, r6, r7, r8, r9, r11, r12);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    public List b() {
        return this.f42457i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    public int c() {
        return this.f42452d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    public int d() {
        return this.f42449a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    public String e() {
        return this.f42450b;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof CrashlyticsReport.ApplicationExitInfo) == false) goto L36;
        CrashlyticsReport.ApplicationExitInfo r9 = (CrashlyticsReport.ApplicationExitInfo) r8;
        if (this.f42449a != r9.d()) goto L36;
        if (this.f42450b.equals(r9.e()) == false) goto L36;
        if (this.f42451c != r9.g()) goto L36;
        if (this.f42452d != r9.c()) goto L36;
        if (this.f42453e != r9.f()) goto L36;
        if (this.f42454f != r9.h()) goto L36;
        if (this.f42455g != r9.i()) goto L36;
        String r3 = this.f42456h;
        if (r3 != null) goto L27;
        if (r9.j() != null) goto L36;
    L28:
        List r4 = this.f42457i;
        if (r4 != null) goto L34;
        if (r9.b() != null) goto L36;
    L35:
        return true;
    L34:
        if (r4.equals(r9.b()) == false) goto L36;
    L27:
        if (r3.equals(r9.j()) == true) goto L28;
    L36:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    public long f() {
        return this.f42453e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    public int g() {
        return this.f42451c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    public long h() {
        return this.f42454f;
    }

    public int hashCode() {
        int r3 = (((((((this.f42449a ^ 1000003) * 1000003) ^ this.f42450b.hashCode()) * 1000003) ^ this.f42451c) * 1000003) ^ this.f42452d) * 1000003;
        long r4 = this.f42453e;
        int r5 = (r3 ^ ((int) (r4 ^ (r4 >>> 32)))) * 1000003;
        long r6 = this.f42454f;
        int r7 = (r5 ^ ((int) (r6 ^ (r6 >>> 32)))) * 1000003;
        long r8 = this.f42455g;
        int r9 = (r7 ^ ((int) (r8 ^ (r8 >>> 32)))) * 1000003;
        String r10 = this.f42456h;
        int r11 = 0;
        if (r10 != null) goto L5;
        int r12 = 0;
    L6:
        int r13 = (r9 ^ r12) * 1000003;
        List r14 = this.f42457i;
        if (r14 == null) goto L11;
        r11 = r14.hashCode();
    L11:
        return r13 ^ r11;
    L5:
        r12 = r10.hashCode();
        goto L6
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    public long i() {
        return this.f42455g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo
    public String j() {
        return this.f42456h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f42449a + ", processName=" + this.f42450b + ", reasonCode=" + this.f42451c + ", importance=" + this.f42452d + ", pss=" + this.f42453e + ", rss=" + this.f42454f + ", timestamp=" + this.f42455g + ", traceFile=" + this.f42456h + ", buildIdMappingForArch=" + this.f42457i + "}";
    }

    private AutoValue_CrashlyticsReport_ApplicationExitInfo(int r3, String r4, int r5, int r6, long r7, long r8, long r9, String r11, List r12) {
        this.f42449a = r3;
        this.f42450b = r4;
        this.f42451c = r5;
        this.f42452d = r6;
        this.f42453e = r7;
        this.f42454f = r8;
        this.f42455g = r9;
        this.f42456h = r11;
        this.f42457i = r12;
    }
}
