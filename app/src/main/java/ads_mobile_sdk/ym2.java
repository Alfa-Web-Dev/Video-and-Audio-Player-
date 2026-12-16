package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ym2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g71 f19202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19204c;

    public ym2(g71 r3, boolean r4, boolean r5) {
        Intrinsics.h(r3, "paidV2Info");
        this.f19202a = r3;
        this.f19203b = r4;
        this.f19204c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ym2) == true) goto L8;
        return false;
    L8:
        ym2 r6 = (ym2) r5;
        if (Intrinsics.c(this.f19202a, r6.f19202a) == true) goto L12;
        return false;
    L12:
        if (this.f19203b == r6.f19203b) goto L15;
        return false;
    L15:
        if (this.f19204c == r6.f19204c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int r3 = this.f19202a.hashCode() * 31;
        boolean r4 = this.f19203b;
        ?? r5 = 1;
        ?? r6 = r4;
        if (r4 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.f19204c;
        if (r8 == true) goto L10;
        r5 = r8;
    L10:
        return r7 + r5;
    }

    public final String toString() {
        return "PerAppIdV2(paidV2Info=" + this.f19202a + ", pubOption=" + this.f19203b + ", userOption=" + this.f19204c + ")";
    }
}
