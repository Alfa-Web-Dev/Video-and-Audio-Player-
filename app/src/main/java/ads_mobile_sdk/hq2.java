package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class hq2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ma3 f6431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6432c;

    public hq2(String r3, ma3 r4, String r5) {
        Intrinsics.h(r3, "filename");
        Intrinsics.h(r4, "adFormat");
        Intrinsics.h(r5, "adRequest");
        this.f6430a = r3;
        this.f6431b = r4;
        this.f6432c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof hq2) == true) goto L8;
        return false;
    L8:
        hq2 r6 = (hq2) r5;
        if (Intrinsics.c(this.f6430a, r6.f6430a) == true) goto L12;
        return false;
    L12:
        if (this.f6431b == r6.f6431b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f6432c, r6.f6432c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f6430a.hashCode() * 31;
        int r4 = (this.f6431b.hashCode() + r3) * 31;
        return this.f6432c.hashCode() + r4;
    }

    public final String toString() {
        return "PersistentCacheToken(filename=" + this.f6430a + ", adFormat=" + this.f6431b + ", adRequest=" + this.f6432c + ")";
    }
}
