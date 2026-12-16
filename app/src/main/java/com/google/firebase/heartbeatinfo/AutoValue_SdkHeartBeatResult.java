package com.google.firebase.heartbeatinfo;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_SdkHeartBeatResult extends SdkHeartBeatResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f43964b;

    @Override // com.google.firebase.heartbeatinfo.SdkHeartBeatResult
    public long d() {
        return this.f43964b;
    }

    @Override // com.google.firebase.heartbeatinfo.SdkHeartBeatResult
    public String e() {
        return this.f43963a;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof SdkHeartBeatResult) == false) goto L12;
        SdkHeartBeatResult r9 = (SdkHeartBeatResult) r8;
        if (this.f43963a.equals(r9.e()) == false) goto L12;
        if (this.f43964b != r9.d()) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        int r3 = (this.f43963a.hashCode() ^ 1000003) * 1000003;
        long r4 = this.f43964b;
        return r3 ^ ((int) (r4 ^ (r4 >>> 32)));
    }

    public String toString() {
        return "SdkHeartBeatResult{sdkName=" + this.f43963a + ", millis=" + this.f43964b + "}";
    }
}
