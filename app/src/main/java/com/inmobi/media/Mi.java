package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class Mi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47084c;

    public Mi(int r3, int r4, int r5) {
        this.f47082a = r3;
        this.f47083b = r4;
        this.f47084c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Mi) == true) goto L8;
        return false;
    L8:
        Mi r6 = (Mi) r5;
        if (this.f47082a == r6.f47082a) goto L12;
        return false;
    L12:
        if (this.f47083b == r6.f47083b) goto L15;
        return false;
    L15:
        if (this.f47084c == r6.f47084c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f47082a) * 31;
        int r4 = AbstractC2917fi.a(this.f47083b, r3, 31);
        return Integer.hashCode(this.f47084c) + r4;
    }

    public final String toString() {
        return "SemVer(major=" + this.f47082a + ", minor=" + this.f47083b + ", patch=" + this.f47084c + ")";
    }
}
