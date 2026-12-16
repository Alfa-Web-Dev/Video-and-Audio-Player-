package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2973hn extends Rl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f48424a;

    public C2973hn(long r3) {
        this.f48424a = r3;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C2973hn) == true) goto L9;
        return false;
    L9:
        if (this.f48424a == ((C2973hn) r8).f48424a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f48424a);
    }

    public final String toString() {
        return "VideoResume(currentPlaybackTime=" + this.f48424a + ")";
    }
}
