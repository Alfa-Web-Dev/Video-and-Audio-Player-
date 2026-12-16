package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class u21 implements z21 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f15767b;

    public u21(Object r3) {
        this.f15767b = r3;
    }

    public final Object a() {
        return this.f15767b;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof u21) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f15767b, ((u21) r4).f15767b) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        Object r3 = this.f15767b;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        return "Success(result=" + this.f15767b + ")";
    }
}
