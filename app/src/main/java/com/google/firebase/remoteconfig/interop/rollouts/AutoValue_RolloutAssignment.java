package com.google.firebase.remoteconfig.interop.rollouts;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_RolloutAssignment extends RolloutAssignment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f44673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f44674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f44675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f44676f;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.interop.rollouts.AutoValue_RolloutAssignment$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends RolloutAssignment.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f44677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f44678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f44679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f44680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f44681e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f44682f;

        Builder() {
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment a() {
            if (this.f44682f == 1) goto L5;
        L15:
            StringBuilder r3 = new StringBuilder();
            if (this.f44677a != null) goto L19;
            r3.append(" rolloutId");
        L19:
            if (this.f44678b != null) goto L22;
            r3.append(" variantId");
        L22:
            if (this.f44679c != null) goto L25;
            r3.append(" parameterKey");
        L25:
            if (this.f44680d != null) goto L28;
            r3.append(" parameterValue");
        L28:
            if ((1 & this.f44682f) != 0) goto L31;
            r3.append(" templateVersion");
        L31:
            throw new IllegalStateException("Missing required properties:" + r3);
        L5:
            if (this.f44677a == null) goto L15;
            if (this.f44678b == null) goto L15;
            if (this.f44679c == null) goto L15;
            if (this.f44680d == null) goto L15;
            return new AutoValue_RolloutAssignment(this.f44677a, this.f44678b, this.f44679c, this.f44680d, this.f44681e, null);
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment.Builder b(String r3) {
            if (r3 == null) goto L6;
            this.f44679c = r3;
            return this;
        L6:
            throw new NullPointerException("Null parameterKey");
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment.Builder c(String r3) {
            if (r3 == null) goto L6;
            this.f44680d = r3;
            return this;
        L6:
            throw new NullPointerException("Null parameterValue");
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment.Builder d(String r3) {
            if (r3 == null) goto L6;
            this.f44677a = r3;
            return this;
        L6:
            throw new NullPointerException("Null rolloutId");
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment.Builder e(long r3) {
            this.f44681e = r3;
            this.f44682f = (byte) (this.f44682f | 1);
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment.Builder
        public RolloutAssignment.Builder f(String r3) {
            if (r3 == null) goto L6;
            this.f44678b = r3;
            return this;
        L6:
            throw new NullPointerException("Null variantId");
        }
    }

    /* synthetic */ AutoValue_RolloutAssignment(String r3, String r4, String r5, String r6, long r7, AnonymousClass1 r8) {
        this(r3, r4, r5, r6, r7);
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    public String b() {
        return this.f44674d;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    public String c() {
        return this.f44675e;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    public String d() {
        return this.f44672b;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    public long e() {
        return this.f44676f;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof RolloutAssignment) == false) goto L18;
        RolloutAssignment r9 = (RolloutAssignment) r8;
        if (this.f44672b.equals(r9.d()) == false) goto L18;
        if (this.f44673c.equals(r9.f()) == false) goto L18;
        if (this.f44674d.equals(r9.b()) == false) goto L18;
        if (this.f44675e.equals(r9.c()) == false) goto L18;
        if (this.f44676f != r9.e()) goto L18;
        return true;
    L18:
        return false;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment
    public String f() {
        return this.f44673c;
    }

    public int hashCode() {
        int r3 = (((((((this.f44672b.hashCode() ^ 1000003) * 1000003) ^ this.f44673c.hashCode()) * 1000003) ^ this.f44674d.hashCode()) * 1000003) ^ this.f44675e.hashCode()) * 1000003;
        long r4 = this.f44676f;
        return r3 ^ ((int) (r4 ^ (r4 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f44672b + ", variantId=" + this.f44673c + ", parameterKey=" + this.f44674d + ", parameterValue=" + this.f44675e + ", templateVersion=" + this.f44676f + "}";
    }

    private AutoValue_RolloutAssignment(String r3, String r4, String r5, String r6, long r7) {
        this.f44672b = r3;
        this.f44673c = r4;
        this.f44674d = r5;
        this.f44675e = r6;
        this.f44676f = r7;
    }
}
