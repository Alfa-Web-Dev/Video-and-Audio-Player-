package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ma3 f10652b;

    public n6(ma3 r3, String r4) {
        Intrinsics.h(r4, "preloadId");
        Intrinsics.h(r3, "requestType");
        this.f10651a = r4;
        this.f10652b = r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof n6) == true) goto L8;
        return false;
    L8:
        n6 r6 = (n6) r5;
        if (Intrinsics.c(this.f10651a, r6.f10651a) == true) goto L12;
        return false;
    L12:
        if (this.f10652b == r6.f10652b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f10651a.hashCode() * 31;
        return this.f10652b.hashCode() + r3;
    }

    public final String toString() {
        return "PreloadKey(preloadId=" + this.f10651a + ", requestType=" + this.f10652b + ")";
    }
}
