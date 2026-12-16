package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class Qa extends Sa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47289a;

    public Qa(int r3) {
        this.f47289a = r3;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof Qa) == true) goto L9;
        return false;
    L9:
        if (this.f47289a == ((Qa) r4).f47289a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f47289a);
    }

    public final String toString() {
        return "InValid(errorCode=" + this.f47289a + ")";
    }
}
