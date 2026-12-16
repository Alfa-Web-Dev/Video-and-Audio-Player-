package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_LogResponse extends LogResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f32962a;

    AutoValue_LogResponse(long r3) {
        this.f32962a = r3;
    }

    @Override // com.google.android.datatransport.cct.internal.LogResponse
    public long c() {
        return this.f32962a;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof LogResponse) == true) goto L8;
    L10:
        return false;
    L8:
        if (this.f32962a != ((LogResponse) r8).c()) goto L10;
        return true;
    }

    public int hashCode() {
        long r3 = this.f32962a;
        return ((int) (r3 ^ (r3 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f32962a + "}";
    }
}
