package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class Ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f46284b;

    public Ai(int r3, long r4, int r5) {
        this.f46283a = r3;
        this.f46284b = r4;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Ai) == true) goto L8;
        return false;
    L8:
        Ai r9 = (Ai) r8;
        if (this.f46283a == r9.f46283a) goto L12;
        return false;
    L12:
        if (this.f46284b == r9.f46284b) goto L15;
        return false;
    L15:
        if (Double.compare(1.0d, 1.0d) == 0) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f46283a) * 31;
        int r4 = (Long.hashCode(this.f46284b) + r3) * 31;
        return Double.hashCode(1.0d) + r4;
    }

    public final String toString() {
        return "RetryPolicy(maxRetries=" + this.f46283a + ", retryInterval=" + this.f46284b + ", delayFactor=1.0)";
    }

    public Ai(long r3, int r4) {
        this.f46283a = r4;
        this.f46284b = r3;
    }
}
