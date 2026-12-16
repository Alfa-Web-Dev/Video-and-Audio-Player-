package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class Om extends Rl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47210a;

    public Om(long r3) {
        this.f47210a = r3;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Om) == true) goto L9;
        return false;
    L9:
        if (this.f47210a == ((Om) r8).f47210a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f47210a);
    }

    public final String toString() {
        return "VideoPause(currentPlaybackTime=" + this.f47210a + ")";
    }
}
