package com.google.firebase.installations.local;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_PersistedInstallationEntry extends PersistedInstallationEntry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PersistedInstallation.RegistrationStatus f44109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f44110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f44111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f44112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f44113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f44114h;

    /* JADX INFO: renamed from: com.google.firebase.installations.local.AutoValue_PersistedInstallationEntry$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends PersistedInstallationEntry.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f44115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PersistedInstallation.RegistrationStatus f44116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f44117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f44118d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f44119e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f44120f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f44121g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte f44122h;

        /* synthetic */ Builder(PersistedInstallationEntry r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry a() {
            if (this.f44122h == 3) goto L5;
        L9:
            StringBuilder r3 = new StringBuilder();
            if (this.f44116b != null) goto L13;
            r3.append(" registrationStatus");
        L13:
            if ((this.f44122h & 1) != 0) goto L16;
            r3.append(" expiresInSecs");
        L16:
            if ((this.f44122h & 2) != 0) goto L19;
            r3.append(" tokenCreationEpochInSecs");
        L19:
            throw new IllegalStateException("Missing required properties:" + r3);
        L5:
            if (this.f44116b == null) goto L9;
            return new AutoValue_PersistedInstallationEntry(this.f44115a, this.f44116b, this.f44117c, this.f44118d, this.f44119e, this.f44120f, this.f44121g, null);
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder b(String r3) {
            this.f44117c = r3;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder c(long r3) {
            this.f44119e = r3;
            this.f44122h = (byte) (this.f44122h | 1);
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder d(String r3) {
            this.f44115a = r3;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder e(String r3) {
            this.f44121g = r3;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder f(String r3) {
            this.f44118d = r3;
            return this;
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder g(PersistedInstallation.RegistrationStatus r3) {
            if (r3 == null) goto L6;
            this.f44116b = r3;
            return this;
        L6:
            throw new NullPointerException("Null registrationStatus");
        }

        @Override // com.google.firebase.installations.local.PersistedInstallationEntry.Builder
        public PersistedInstallationEntry.Builder h(long r3) {
            this.f44120f = r3;
            this.f44122h = (byte) (this.f44122h | 2);
            return this;
        }

        Builder() {
        }

        private Builder(PersistedInstallationEntry r3) {
            this.f44115a = r3.d();
            this.f44116b = r3.g();
            this.f44117c = r3.b();
            this.f44118d = r3.f();
            this.f44119e = r3.c();
            this.f44120f = r3.h();
            this.f44121g = r3.e();
            this.f44122h = 3;
        }
    }

    /* synthetic */ AutoValue_PersistedInstallationEntry(String r3, PersistedInstallation.RegistrationStatus r4, String r5, String r6, long r7, long r8, String r9, AnonymousClass1 r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public String b() {
        return this.f44110d;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public long c() {
        return this.f44112f;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public String d() {
        return this.f44108b;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public String e() {
        return this.f44114h;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof PersistedInstallationEntry) == false) goto L42;
        PersistedInstallationEntry r9 = (PersistedInstallationEntry) r8;
        String r3 = this.f44108b;
        if (r3 != null) goto L13;
        if (r9.d() != null) goto L42;
    L15:
        if (this.f44109c.equals(r9.g()) == false) goto L42;
        String r4 = this.f44110d;
        if (r4 != null) goto L22;
        if (r9.b() != null) goto L42;
    L23:
        String r5 = this.f44111e;
        if (r5 != null) goto L29;
        if (r9.f() != null) goto L42;
    L31:
        if (this.f44112f != r9.c()) goto L42;
        if (this.f44113g != r9.h()) goto L42;
        String r6 = this.f44114h;
        if (r6 != null) goto L40;
        if (r9.e() != null) goto L42;
    L41:
        return true;
    L40:
        if (r6.equals(r9.e()) == false) goto L42;
    L29:
        if (r5.equals(r9.f()) == false) goto L42;
    L22:
        if (r4.equals(r9.b()) == false) goto L42;
    L13:
        if (r3.equals(r9.d()) == true) goto L15;
    L42:
        return false;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public String f() {
        return this.f44111e;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public PersistedInstallation.RegistrationStatus g() {
        return this.f44109c;
    }

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public long h() {
        return this.f44113g;
    }

    public int hashCode() {
        String r3 = this.f44108b;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (((r5 ^ 1000003) * 1000003) ^ this.f44109c.hashCode()) * 1000003;
        String r7 = this.f44110d;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 ^ r8) * 1000003;
        String r10 = this.f44111e;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 ^ r11) * 1000003;
        long r13 = this.f44112f;
        int r14 = (r12 ^ ((int) (r13 ^ (r13 >>> 32)))) * 1000003;
        long r15 = this.f44113g;
        int r16 = (r14 ^ ((int) (r15 ^ (r15 >>> 32)))) * 1000003;
        String r17 = this.f44114h;
        if (r17 == null) goto L19;
        r4 = r17.hashCode();
    L19:
        return r16 ^ r4;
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

    @Override // com.google.firebase.installations.local.PersistedInstallationEntry
    public PersistedInstallationEntry.Builder n() {
        return new Builder(this, null);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f44108b + ", registrationStatus=" + this.f44109c + ", authToken=" + this.f44110d + ", refreshToken=" + this.f44111e + ", expiresInSecs=" + this.f44112f + ", tokenCreationEpochInSecs=" + this.f44113g + ", fisError=" + this.f44114h + "}";
    }

    private AutoValue_PersistedInstallationEntry(String r3, PersistedInstallation.RegistrationStatus r4, String r5, String r6, long r7, long r8, String r9) {
        this.f44108b = r3;
        this.f44109c = r4;
        this.f44110d = r5;
        this.f44111e = r6;
        this.f44112f = r7;
        this.f44113g = r8;
        this.f44114h = r9;
    }
}
