package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class hv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ow1 f6594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final eq2 f6595b;

    public hv(ow1 r3, eq2 r4) {
        this.f6594a = r3;
        this.f6595b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof hv) == true) goto L8;
        return false;
    L8:
        hv r6 = (hv) r5;
        if (Intrinsics.c(this.f6594a, r6.f6594a) == true) goto L12;
        return false;
    L12:
        if (this.f6595b == r6.f6595b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        ow1 r3 = this.f6594a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        eq2 r7 = this.f6595b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "CacheLoadResult(loadedAd=" + this.f6594a + ", missReason=" + this.f6595b + ")";
    }
}
