package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.z6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3404z6 extends C6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f49734a;

    public C3404z6(short r3) {
        this.f49734a = r3;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof C3404z6) == true) goto L9;
        return false;
    L9:
        if (this.f49734a == ((C3404z6) r4).f49734a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Short.hashCode(this.f49734a);
    }

    public final String toString() {
        return "Failure(errorCode=" + this.f49734a + ")";
    }
}
