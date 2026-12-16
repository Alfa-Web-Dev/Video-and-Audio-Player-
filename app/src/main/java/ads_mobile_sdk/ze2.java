package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ze2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ye2 f19840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ye2 f19841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19842c;

    public ze2(ye2 r3, ye2 r4, boolean r5) {
        Intrinsics.h(r3, "impressionPrerequisite");
        Intrinsics.h(r4, "clickPrerequisite");
        this.f19840a = r3;
        this.f19841b = r4;
        this.f19842c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ze2) == true) goto L8;
        return false;
    L8:
        ze2 r6 = (ze2) r5;
        if (this.f19840a == r6.f19840a) goto L12;
        return false;
    L12:
        if (this.f19841b == r6.f19841b) goto L15;
        return false;
    L15:
        if (this.f19842c == r6.f19842c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        int r3 = this.f19840a.hashCode() * 31;
        int r4 = (this.f19841b.hashCode() + r3) * 31;
        boolean r5 = this.f19842c;
        ?? r6 = r5;
        if (r5 == false) goto L6;
        r6 = 1;
    L6:
        return r4 + r6;
    }

    public final String toString() {
        return "OfflineAdConfig(impressionPrerequisite=" + this.f19840a + ", clickPrerequisite=" + this.f19841b + ", notificationFlowEnabled=" + this.f19842c + ")";
    }
}
