package com.google.firebase;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_StartupTime extends StartupTime {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f41691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f41692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f41693c;

    AutoValue_StartupTime(long r3, long r4, long r5) {
        this.f41691a = r3;
        this.f41692b = r4;
        this.f41693c = r5;
    }

    @Override // com.google.firebase.StartupTime
    public long b() {
        return this.f41692b;
    }

    @Override // com.google.firebase.StartupTime
    public long c() {
        return this.f41691a;
    }

    @Override // com.google.firebase.StartupTime
    public long d() {
        return this.f41693c;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof StartupTime) == false) goto L14;
        StartupTime r9 = (StartupTime) r8;
        if (this.f41691a != r9.c()) goto L14;
        if (this.f41692b != r9.b()) goto L14;
        if (this.f41693c != r9.d()) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        long r3 = this.f41691a;
        int r4 = (((int) (r3 ^ (r3 >>> 32))) ^ 1000003) * 1000003;
        long r5 = this.f41692b;
        int r6 = (r4 ^ ((int) (r5 ^ (r5 >>> 32)))) * 1000003;
        long r7 = this.f41693c;
        return r6 ^ ((int) ((r7 >>> 32) ^ r7));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f41691a + ", elapsedRealtime=" + this.f41692b + ", uptimeMillis=" + this.f41693c + "}";
    }
}
