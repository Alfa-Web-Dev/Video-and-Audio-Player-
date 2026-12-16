package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class it0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l2 f7359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ht0 f7360b;

    public it0(l2 r3, ht0 r4) {
        Intrinsics.h(r3, "adConfig");
        Intrinsics.h(r4, "result");
        this.f7359a = r3;
        this.f7360b = r4;
    }

    public final l2 a() {
        return this.f7359a;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof it0) == true) goto L8;
        return false;
    L8:
        it0 r6 = (it0) r5;
        if (Intrinsics.c(this.f7359a, r6.f7359a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f7360b, r6.f7360b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f7359a.hashCode() * 31;
        return this.f7360b.hashCode() + r3;
    }

    public final String toString() {
        return "FailedLineItem(adConfig=" + this.f7359a + ", result=" + this.f7360b + ")";
    }
}
