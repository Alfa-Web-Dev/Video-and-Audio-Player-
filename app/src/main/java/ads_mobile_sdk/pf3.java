package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class pf3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12324b;

    public pf3(String r3, boolean r4) {
        Intrinsics.h(r3, "js");
        this.f12323a = r3;
        this.f12324b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof pf3) == true) goto L8;
        return false;
    L8:
        pf3 r6 = (pf3) r5;
        if (Intrinsics.c(this.f12323a, r6.f12323a) == true) goto L12;
        return false;
    L12:
        if (this.f12324b == r6.f12324b) goto L14;
        return false;
    L14:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int r3 = this.f12323a.hashCode() * 31;
        boolean r4 = this.f12324b;
        ?? r5 = r4;
        if (r4 == false) goto L6;
        r5 = 1;
    L6:
        return r3 + r5;
    }

    public final String toString() {
        return "SdkCoreJs(js=" + this.f12323a + ", wasLoadedFromCache=" + this.f12324b + ")";
    }
}
