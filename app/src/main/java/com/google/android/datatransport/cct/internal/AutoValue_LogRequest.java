package com.google.android.datatransport.cct.internal;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_LogRequest extends LogRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f32948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f32949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClientInfo f32950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f32951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f32952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f32953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final QosTier f32954g;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_LogRequest$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends LogRequest.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f32955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f32956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ClientInfo f32957c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f32958d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f32959e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f32960f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private QosTier f32961g;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest a() {
            String r3 = "";
            if (this.f32955a != null) goto L6;
            r3 = " requestTimeMs";
        L6:
            if (this.f32956b != null) goto L9;
            r3 = r3 + " requestUptimeMs";
        L9:
            if (r3.isEmpty() == false) goto L13;
            return new AutoValue_LogRequest(this.f32955a.longValue(), this.f32956b.longValue(), this.f32957c, this.f32958d, this.f32959e, this.f32960f, this.f32961g, null);
        L13:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest.Builder b(ClientInfo r3) {
            this.f32957c = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest.Builder c(List r3) {
            this.f32960f = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        LogRequest.Builder d(Integer r3) {
            this.f32958d = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        LogRequest.Builder e(String r3) {
            this.f32959e = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest.Builder f(QosTier r3) {
            this.f32961g = r3;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest.Builder g(long r3) {
            this.f32955a = Long.valueOf(r3);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest.Builder h(long r3) {
            this.f32956b = Long.valueOf(r3);
            return this;
        }
    }

    /* synthetic */ AutoValue_LogRequest(long r3, long r4, ClientInfo r5, Integer r6, String r7, List r8, QosTier r9, AnonymousClass1 r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public ClientInfo b() {
        return this.f32950c;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public List c() {
        return this.f32953f;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public Integer d() {
        return this.f32951d;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public String e() {
        return this.f32952e;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof LogRequest) == false) goto L47;
        LogRequest r9 = (LogRequest) r8;
        if (this.f32948a != r9.g()) goto L47;
        if (this.f32949b != r9.h()) goto L47;
        ClientInfo r3 = this.f32950c;
        if (r3 != null) goto L17;
        if (r9.b() != null) goto L47;
    L18:
        Integer r4 = this.f32951d;
        if (r4 != null) goto L24;
        if (r9.d() != null) goto L47;
    L25:
        String r5 = this.f32952e;
        if (r5 != null) goto L31;
        if (r9.e() != null) goto L47;
    L32:
        List r6 = this.f32953f;
        if (r6 != null) goto L38;
        if (r9.c() != null) goto L47;
    L39:
        QosTier r7 = this.f32954g;
        if (r7 != null) goto L45;
        if (r9.f() != null) goto L47;
    L46:
        return true;
    L45:
        if (r7.equals(r9.f()) == false) goto L47;
    L38:
        if (r6.equals(r9.c()) == false) goto L47;
    L31:
        if (r5.equals(r9.e()) == false) goto L47;
    L24:
        if (r4.equals(r9.d()) == false) goto L47;
    L17:
        if (r3.equals(r9.b()) == true) goto L18;
    L47:
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public QosTier f() {
        return this.f32954g;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public long g() {
        return this.f32948a;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public long h() {
        return this.f32949b;
    }

    public int hashCode() {
        long r3 = this.f32948a;
        long r4 = this.f32949b;
        int r5 = (((((int) (r3 ^ (r3 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((r4 >>> 32) ^ r4))) * 1000003;
        ClientInfo r6 = this.f32950c;
        int r7 = 0;
        if (r6 != null) goto L5;
        int r8 = 0;
    L6:
        int r9 = (r5 ^ r8) * 1000003;
        Integer r10 = this.f32951d;
        if (r10 != null) goto L9;
        int r11 = 0;
    L10:
        int r12 = (r9 ^ r11) * 1000003;
        String r13 = this.f32952e;
        if (r13 != null) goto L13;
        int r14 = 0;
    L14:
        int r15 = (r12 ^ r14) * 1000003;
        List r16 = this.f32953f;
        if (r16 != null) goto L17;
        int r17 = 0;
    L18:
        int r18 = (r15 ^ r17) * 1000003;
        QosTier r19 = this.f32954g;
        if (r19 == null) goto L23;
        r7 = r19.hashCode();
    L23:
        return r18 ^ r7;
    L17:
        r17 = r16.hashCode();
        goto L18
    L13:
        r14 = r13.hashCode();
        goto L14
    L9:
        r11 = r10.hashCode();
        goto L10
    L5:
        r8 = r6.hashCode();
        goto L6
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f32948a + ", requestUptimeMs=" + this.f32949b + ", clientInfo=" + this.f32950c + ", logSource=" + this.f32951d + ", logSourceName=" + this.f32952e + ", logEvents=" + this.f32953f + ", qosTier=" + this.f32954g + "}";
    }

    private AutoValue_LogRequest(long r3, long r4, ClientInfo r5, Integer r6, String r7, List r8, QosTier r9) {
        this.f32948a = r3;
        this.f32949b = r4;
        this.f32950c = r5;
        this.f32951d = r6;
        this.f32952e = r7;
        this.f32953f = r8;
        this.f32954g = r9;
    }
}
