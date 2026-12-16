package com.google.firebase.installations;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_InstallationTokenResult extends InstallationTokenResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f44062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f44063c;

    /* JADX INFO: renamed from: com.google.firebase.installations.AutoValue_InstallationTokenResult$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends InstallationTokenResult.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f44064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f44065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f44066c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f44067d;

        Builder() {
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        public InstallationTokenResult a() {
            if (this.f44067d != 3) goto L9;
            String r3 = this.f44064a;
            if (r3 == null) goto L9;
            return new AutoValue_InstallationTokenResult(r3, this.f44065b, this.f44066c, null);
        L9:
            StringBuilder r4 = new StringBuilder();
            if (this.f44064a != null) goto L13;
            r4.append(" token");
        L13:
            if ((this.f44067d & 1) != 0) goto L16;
            r4.append(" tokenExpirationTimestamp");
        L16:
            if ((this.f44067d & 2) != 0) goto L19;
            r4.append(" tokenCreationTimestamp");
        L19:
            throw new IllegalStateException("Missing required properties:" + r4);
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        public InstallationTokenResult.Builder b(String r3) {
            if (r3 == null) goto L6;
            this.f44064a = r3;
            return this;
        L6:
            throw new NullPointerException("Null token");
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        public InstallationTokenResult.Builder c(long r3) {
            this.f44066c = r3;
            this.f44067d = (byte) (this.f44067d | 2);
            return this;
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        public InstallationTokenResult.Builder d(long r3) {
            this.f44065b = r3;
            this.f44067d = (byte) (this.f44067d | 1);
            return this;
        }
    }

    /* synthetic */ AutoValue_InstallationTokenResult(String r3, long r4, long r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    public String b() {
        return this.f44061a;
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    public long c() {
        return this.f44063c;
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    public long d() {
        return this.f44062b;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof InstallationTokenResult) == false) goto L14;
        InstallationTokenResult r9 = (InstallationTokenResult) r8;
        if (this.f44061a.equals(r9.b()) == false) goto L14;
        if (this.f44062b != r9.d()) goto L14;
        if (this.f44063c != r9.c()) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        int r3 = (this.f44061a.hashCode() ^ 1000003) * 1000003;
        long r4 = this.f44062b;
        long r5 = this.f44063c;
        return ((r3 ^ ((int) (r4 ^ (r4 >>> 32)))) * 1000003) ^ ((int) (r5 ^ (r5 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f44061a + ", tokenExpirationTimestamp=" + this.f44062b + ", tokenCreationTimestamp=" + this.f44063c + "}";
    }

    private AutoValue_InstallationTokenResult(String r3, long r4, long r5) {
        this.f44061a = r3;
        this.f44062b = r4;
        this.f44063c = r5;
    }
}
