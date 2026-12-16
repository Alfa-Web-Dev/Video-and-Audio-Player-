package com.vungle.ads.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f80612b;

    public l0(int r3, int r4) {
        this.f80611a = r3;
        this.f80612b = r4;
    }

    public final int a() {
        return this.f80611a;
    }

    public final int b() {
        return this.f80612b;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof l0) == true) goto L8;
        return false;
    L8:
        l0 r6 = (l0) r5;
        if (this.f80611a == r6.f80611a) goto L12;
        return false;
    L12:
        if (this.f80612b == r6.f80612b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f80611a) * 31;
        return Integer.hashCode(this.f80612b) + r3;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Coordinate(x=");
        r3.append(this.f80611a);
        r3.append(", y=");
        r3.append(this.f80612b);
        r3.append(')');
        return r3.toString();
    }
}
