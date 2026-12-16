package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class Pl extends Rl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47256a;

    public Pl(long r3) {
        this.f47256a = r3;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Pl) == true) goto L9;
        return false;
    L9:
        if (this.f47256a == ((Pl) r8).f47256a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f47256a);
    }

    public final String toString() {
        return "VideoComplete(duration=" + this.f47256a + ")";
    }
}
