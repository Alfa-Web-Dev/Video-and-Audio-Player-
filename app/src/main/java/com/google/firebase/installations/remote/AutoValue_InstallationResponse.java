package com.google.firebase.installations.remote;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_InstallationResponse extends InstallationResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f44137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TokenResult f44138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InstallationResponse.ResponseCode f44139e;

    /* JADX INFO: renamed from: com.google.firebase.installations.remote.AutoValue_InstallationResponse$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends InstallationResponse.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f44140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f44141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f44142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TokenResult f44143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InstallationResponse.ResponseCode f44144e;

        Builder() {
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse a() {
            return new AutoValue_InstallationResponse(this.f44140a, this.f44141b, this.f44142c, this.f44143d, this.f44144e, null);
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse.Builder b(TokenResult r3) {
            this.f44143d = r3;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse.Builder c(String r3) {
            this.f44141b = r3;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse.Builder d(String r3) {
            this.f44142c = r3;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse.Builder e(InstallationResponse.ResponseCode r3) {
            this.f44144e = r3;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        public InstallationResponse.Builder f(String r3) {
            this.f44140a = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_InstallationResponse(String r3, String r4, String r5, TokenResult r6, InstallationResponse.ResponseCode r7, AnonymousClass1 r8) {
        this(r3, r4, r5, r6, r7);
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    public TokenResult b() {
        return this.f44138d;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    public String c() {
        return this.f44136b;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    public String d() {
        return this.f44137c;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    public InstallationResponse.ResponseCode e() {
        return this.f44139e;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InstallationResponse) == false) goto L43;
        InstallationResponse r6 = (InstallationResponse) r5;
        String r3 = this.f44135a;
        if (r3 != null) goto L13;
        if (r6.f() != null) goto L43;
    L14:
        String r4 = this.f44136b;
        if (r4 != null) goto L20;
        if (r6.c() != null) goto L43;
    L21:
        String r7 = this.f44137c;
        if (r7 != null) goto L27;
        if (r6.d() != null) goto L43;
    L28:
        TokenResult r8 = this.f44138d;
        if (r8 != null) goto L34;
        if (r6.b() != null) goto L43;
    L35:
        InstallationResponse.ResponseCode r9 = this.f44139e;
        if (r9 != null) goto L41;
        if (r6.e() != null) goto L43;
    L42:
        return true;
    L41:
        if (r9.equals(r6.e()) == false) goto L43;
    L34:
        if (r8.equals(r6.b()) == false) goto L43;
    L27:
        if (r7.equals(r6.d()) == false) goto L43;
    L20:
        if (r4.equals(r6.c()) == false) goto L43;
    L13:
        if (r3.equals(r6.f()) == true) goto L14;
    L43:
        return false;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    public String f() {
        return this.f44135a;
    }

    public int hashCode() {
        String r3 = this.f44135a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (r5 ^ 1000003) * 1000003;
        String r7 = this.f44136b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 ^ r8) * 1000003;
        String r10 = this.f44137c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 ^ r11) * 1000003;
        TokenResult r13 = this.f44138d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 ^ r14) * 1000003;
        InstallationResponse.ResponseCode r16 = this.f44139e;
        if (r16 == null) goto L23;
        r4 = r16.hashCode();
    L23:
        return r15 ^ r4;
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f44135a + ", fid=" + this.f44136b + ", refreshToken=" + this.f44137c + ", authToken=" + this.f44138d + ", responseCode=" + this.f44139e + "}";
    }

    private AutoValue_InstallationResponse(String r3, String r4, String r5, TokenResult r6, InstallationResponse.ResponseCode r7) {
        this.f44135a = r3;
        this.f44136b = r4;
        this.f44137c = r5;
        this.f44138d = r6;
        this.f44139e = r7;
    }
}
