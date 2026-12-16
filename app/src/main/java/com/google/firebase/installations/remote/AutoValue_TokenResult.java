package com.google.firebase.installations.remote;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_TokenResult extends TokenResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f44146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TokenResult.ResponseCode f44147c;

    /* JADX INFO: renamed from: com.google.firebase.installations.remote.AutoValue_TokenResult$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends TokenResult.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f44148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f44149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TokenResult.ResponseCode f44150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f44151d;

        Builder() {
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        public TokenResult a() {
            if (this.f44151d != 1) goto L7;
            return new AutoValue_TokenResult(this.f44148a, this.f44149b, this.f44150c, null);
        L7:
            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        public TokenResult.Builder b(TokenResult.ResponseCode r3) {
            this.f44150c = r3;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        public TokenResult.Builder c(String r3) {
            this.f44148a = r3;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        public TokenResult.Builder d(long r3) {
            this.f44149b = r3;
            this.f44151d = (byte) (this.f44151d | 1);
            return this;
        }
    }

    /* synthetic */ AutoValue_TokenResult(String r3, long r4, TokenResult.ResponseCode r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public TokenResult.ResponseCode b() {
        return this.f44147c;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public String c() {
        return this.f44145a;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public long d() {
        return this.f44146b;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof TokenResult) == false) goto L24;
        TokenResult r9 = (TokenResult) r8;
        String r3 = this.f44145a;
        if (r3 != null) goto L13;
        if (r9.c() != null) goto L24;
    L15:
        if (this.f44146b != r9.d()) goto L24;
        TokenResult.ResponseCode r4 = this.f44147c;
        if (r4 != null) goto L22;
        if (r9.b() != null) goto L24;
    L23:
        return true;
    L22:
        if (r4.equals(r9.b()) == false) goto L24;
    L13:
        if (r3.equals(r9.c()) == true) goto L15;
    L24:
        return false;
    }

    public int hashCode() {
        String r3 = this.f44145a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        long r6 = this.f44146b;
        int r7 = (((r5 ^ 1000003) * 1000003) ^ ((int) (r6 ^ (r6 >>> 32)))) * 1000003;
        TokenResult.ResponseCode r8 = this.f44147c;
        if (r8 == null) goto L11;
        r4 = r8.hashCode();
    L11:
        return r7 ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "TokenResult{token=" + this.f44145a + ", tokenExpirationTimestamp=" + this.f44146b + ", responseCode=" + this.f44147c + "}";
    }

    private AutoValue_TokenResult(String r3, long r4, TokenResult.ResponseCode r5) {
        this.f44145a = r3;
        this.f44146b = r4;
        this.f44147c = r5;
    }
}
