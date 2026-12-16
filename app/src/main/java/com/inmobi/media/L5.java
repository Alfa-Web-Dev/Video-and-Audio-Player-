package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class L5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f46970c;

    public L5(int r3, int r4, float r5) {
        this.f46968a = r3;
        this.f46969b = r4;
        this.f46970c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof L5) == true) goto L8;
        return false;
    L8:
        L5 r6 = (L5) r5;
        if (this.f46968a == r6.f46968a) goto L12;
        return false;
    L12:
        if (this.f46969b == r6.f46969b) goto L15;
        return false;
    L15:
        if (Float.compare(this.f46970c, r6.f46970c) == 0) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f46968a) * 31;
        int r4 = AbstractC2917fi.a(this.f46969b, r3, 31);
        return Float.hashCode(this.f46970c) + r4;
    }

    public final String toString() {
        return "DisplayProperties(width=" + this.f46968a + ", height=" + this.f46969b + ", density=" + this.f46970c + ")";
    }
}
