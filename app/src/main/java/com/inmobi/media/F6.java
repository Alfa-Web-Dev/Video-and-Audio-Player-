package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class F6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f46528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f46529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46531d;

    public F6(float r3, float r4, int r5, int r6) {
        this.f46528a = r3;
        this.f46529b = r4;
        this.f46530c = r5;
        this.f46531d = r6;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof F6) == true) goto L8;
        return false;
    L8:
        F6 r6 = (F6) r5;
        if (Float.compare(this.f46528a, r6.f46528a) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f46529b, r6.f46529b) == 0) goto L15;
        return false;
    L15:
        if (this.f46530c == r6.f46530c) goto L18;
        return false;
    L18:
        if (this.f46531d == r6.f46531d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = Float.hashCode(this.f46528a) * 31;
        int r4 = (Float.hashCode(this.f46529b) + r3) * 31;
        int r5 = AbstractC2917fi.a(this.f46530c, r4, 31);
        return Integer.hashCode(this.f46531d) + r5;
    }

    public final String toString() {
        return "ExposureRectangle(x=" + this.f46528a + ", y=" + this.f46529b + ", width=" + this.f46530c + ", height=" + this.f46531d + ")";
    }
}
