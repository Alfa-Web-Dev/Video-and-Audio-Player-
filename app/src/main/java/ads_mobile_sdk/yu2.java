package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class yu2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ma3 f19368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bv2 f19369c;

    public yu2(String r3, ma3 r4, bv2 r5) {
        Intrinsics.h(r3, "preloadId");
        Intrinsics.h(r4, "requestType");
        Intrinsics.h(r5, "callbackType");
        this.f19367a = r3;
        this.f19368b = r4;
        this.f19369c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof yu2) == true) goto L8;
        return false;
    L8:
        yu2 r6 = (yu2) r5;
        if (Intrinsics.c(this.f19367a, r6.f19367a) == true) goto L12;
        return false;
    L12:
        if (this.f19368b == r6.f19368b) goto L15;
        return false;
    L15:
        if (this.f19369c == r6.f19369c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f19367a.hashCode() * 31;
        int r4 = (this.f19368b.hashCode() + r3) * 31;
        return this.f19369c.hashCode() + r4;
    }

    public final String toString() {
        return "PreloadCallbackScope(preloadId=" + this.f19367a + ", requestType=" + this.f19368b + ", callbackType=" + this.f19369c + ")";
    }
}
