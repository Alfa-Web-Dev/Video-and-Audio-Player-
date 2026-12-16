package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.pk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3169pk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f48996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f48997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f48998c;

    public C3169pk(long r3, long r4, long r5) {
        this.f48996a = r3;
        this.f48997b = r4;
        this.f48998c = r5;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C3169pk) == true) goto L8;
        return false;
    L8:
        C3169pk r9 = (C3169pk) r8;
        if (this.f48996a == r9.f48996a) goto L12;
        return false;
    L12:
        if (this.f48997b == r9.f48997b) goto L15;
        return false;
    L15:
        if (this.f48998c == r9.f48998c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = Long.hashCode(this.f48996a) * 31;
        int r4 = (Long.hashCode(this.f48997b) + r3) * 31;
        return Long.hashCode(this.f48998c) + r4;
    }

    public final String toString() {
        return "TimeoutConfig(connectTimeoutInSec=" + this.f48996a + ", readTimeoutInSec=" + this.f48997b + ", callTimeoutInSec=" + this.f48998c + ")";
    }
}
