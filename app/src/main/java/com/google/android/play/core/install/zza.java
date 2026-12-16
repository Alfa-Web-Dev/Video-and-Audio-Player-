package com.google.android.play.core.install;

/* JADX INFO: loaded from: classes4.dex */
final class zza extends InstallState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f34559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f34560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f34561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f34562e;

    zza(int r3, long r4, long r5, int r6, String r7) {
        this.f34558a = r3;
        this.f34559b = r4;
        this.f34560c = r5;
        this.f34561d = r6;
        if (r7 == null) goto L7;
        this.f34562e = r7;
        return;
    L7:
        throw new NullPointerException("Null packageName");
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long a() {
        return this.f34559b;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final int b() {
        return this.f34561d;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final int c() {
        return this.f34558a;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final String d() {
        return this.f34562e;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long e() {
        return this.f34560c;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof InstallState) == false) goto L18;
        InstallState r9 = (InstallState) r8;
        if (this.f34558a != r9.c()) goto L18;
        if (this.f34559b != r9.a()) goto L18;
        if (this.f34560c != r9.e()) goto L18;
        if (this.f34561d != r9.b()) goto L18;
        if (this.f34562e.equals(r9.d()) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        int r3 = this.f34558a ^ 1000003;
        long r4 = this.f34559b;
        long r5 = r4 ^ (r4 >>> 32);
        long r6 = this.f34560c;
        int r7 = (((((r3 * 1000003) ^ ((int) r5)) * 1000003) ^ ((int) ((r6 >>> 32) ^ r6))) * 1000003) ^ this.f34561d;
        int r8 = r7 * 1000003;
        return r8 ^ this.f34562e.hashCode();
    }

    public final String toString() {
        return "InstallState{installStatus=" + this.f34558a + ", bytesDownloaded=" + this.f34559b + ", totalBytesToDownload=" + this.f34560c + ", installErrorCode=" + this.f34561d + ", packageName=" + this.f34562e + "}";
    }
}
