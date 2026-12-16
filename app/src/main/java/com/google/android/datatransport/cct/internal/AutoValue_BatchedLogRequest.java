package com.google.android.datatransport.cct.internal;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_BatchedLogRequest extends BatchedLogRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f32913a;

    AutoValue_BatchedLogRequest(List r3) {
        if (r3 == null) goto L7;
        this.f32913a = r3;
        return;
    L7:
        throw new NullPointerException("Null logRequests");
    }

    @Override // com.google.android.datatransport.cct.internal.BatchedLogRequest
    public List c() {
        return this.f32913a;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof BatchedLogRequest) == true) goto L8;
        return false;
    L8:
        return this.f32913a.equals(((BatchedLogRequest) r3).c());
    }

    public int hashCode() {
        return this.f32913a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f32913a + "}";
    }
}
