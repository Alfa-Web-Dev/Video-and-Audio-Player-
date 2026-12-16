package com.google.android.datatransport.runtime.backends;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_BackendResponse extends BackendResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BackendResponse.Status f33132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33133b;

    AutoValue_BackendResponse(BackendResponse.Status r3, long r4) {
        if (r3 == null) goto L7;
        this.f33132a = r3;
        this.f33133b = r4;
        return;
    L7:
        throw new NullPointerException("Null status");
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public long b() {
        return this.f33133b;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public BackendResponse.Status c() {
        return this.f33132a;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof BackendResponse) == false) goto L12;
        BackendResponse r9 = (BackendResponse) r8;
        if (this.f33132a.equals(r9.c()) == false) goto L12;
        if (this.f33133b != r9.b()) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        int r3 = (this.f33132a.hashCode() ^ 1000003) * 1000003;
        long r4 = this.f33133b;
        return r3 ^ ((int) (r4 ^ (r4 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f33132a + ", nextRequestWaitMillis=" + this.f33133b + "}";
    }
}
