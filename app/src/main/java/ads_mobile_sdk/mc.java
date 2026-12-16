package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class mc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10190c;

    public /* synthetic */ mc() {
        this(false, "", "");
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof mc) == true) goto L8;
        return false;
    L8:
        mc r6 = (mc) r5;
        if (this.f10188a == r6.f10188a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f10189b, r6.f10189b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f10190c, r6.f10190c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final int hashCode() {
        boolean r3 = this.f10188a;
        ?? r4 = r3;
        if (r3 == false) goto L5;
        r4 = 1;
    L5:
        String r5 = this.f10189b;
        int r6 = bc.a(r5, r4 * 31, 31);
        return this.f10190c.hashCode() + r6;
    }

    public final String toString() {
        return "AdTraceMeta(impressionEarned=" + this.f10188a + ", adTraceId=" + this.f10189b + ", backendQueryId=" + this.f10190c + ")";
    }

    public mc(boolean r3, String r4, String r5) {
        Intrinsics.h(r4, "adTraceId");
        Intrinsics.h(r5, "backendQueryId");
        this.f10188a = r3;
        this.f10189b = r4;
        this.f10190c = r5;
    }
}
