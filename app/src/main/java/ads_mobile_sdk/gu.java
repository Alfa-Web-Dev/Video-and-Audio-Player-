package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class gu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5796b;

    public gu(int r3, String r4) {
        Intrinsics.h(r4, "description");
        this.f5795a = r3;
        this.f5796b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof gu) == true) goto L8;
        return false;
    L8:
        gu r6 = (gu) r5;
        if (this.f5795a == r6.f5795a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f5796b, r6.f5796b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f5795a) * 31;
        return this.f5796b.hashCode() + r3;
    }

    public final String toString() {
        return "BowResponseError(code=" + this.f5795a + ", description=" + this.f5796b + ")";
    }
}
