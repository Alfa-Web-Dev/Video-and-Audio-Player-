package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.jn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3022jn extends Rl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f48542a;

    public C3022jn(long r3) {
        this.f48542a = r3;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C3022jn) == true) goto L9;
        return false;
    L9:
        if (this.f48542a == ((C3022jn) r8).f48542a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f48542a);
    }

    public final String toString() {
        return "VideoSkipped(currentPlaybackTime=" + this.f48542a + ")";
    }
}
