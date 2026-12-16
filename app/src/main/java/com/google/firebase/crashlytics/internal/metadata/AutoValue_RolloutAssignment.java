package com.google.firebase.crashlytics.internal.metadata;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_RolloutAssignment extends RolloutAssignment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f42216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f42217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f42218f;

    AutoValue_RolloutAssignment(String r3, String r4, String r5, String r6, long r7) {
        if (r3 == null) goto L19;
        this.f42214b = r3;
        if (r4 == null) goto L17;
        this.f42215c = r4;
        if (r5 == null) goto L15;
        this.f42216d = r5;
        if (r6 == null) goto L13;
        this.f42217e = r6;
        this.f42218f = r7;
        return;
    L13:
        throw new NullPointerException("Null variantId");
    L15:
        throw new NullPointerException("Null parameterValue");
    L17:
        throw new NullPointerException("Null parameterKey");
    L19:
        throw new NullPointerException("Null rolloutId");
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    public String c() {
        return this.f42215c;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    public String d() {
        return this.f42216d;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    public String e() {
        return this.f42214b;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof RolloutAssignment) == false) goto L18;
        RolloutAssignment r9 = (RolloutAssignment) r8;
        if (this.f42214b.equals(r9.e()) == false) goto L18;
        if (this.f42215c.equals(r9.c()) == false) goto L18;
        if (this.f42216d.equals(r9.d()) == false) goto L18;
        if (this.f42217e.equals(r9.g()) == false) goto L18;
        if (this.f42218f != r9.f()) goto L18;
        return true;
    L18:
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    public long f() {
        return this.f42218f;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.RolloutAssignment
    public String g() {
        return this.f42217e;
    }

    public int hashCode() {
        int r3 = (((((((this.f42214b.hashCode() ^ 1000003) * 1000003) ^ this.f42215c.hashCode()) * 1000003) ^ this.f42216d.hashCode()) * 1000003) ^ this.f42217e.hashCode()) * 1000003;
        long r4 = this.f42218f;
        return r3 ^ ((int) (r4 ^ (r4 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f42214b + ", parameterKey=" + this.f42215c + ", parameterValue=" + this.f42216d + ", variantId=" + this.f42217e + ", templateVersion=" + this.f42218f + "}";
    }
}
