package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class nq2 implements oq2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m21 f11135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11136b;

    public nq2(m21 r3, long r4) {
        Intrinsics.h(r3, "error");
        this.f11135a = r3;
        this.f11136b = r4;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof nq2) == true) goto L8;
        return false;
    L8:
        nq2 r9 = (nq2) r8;
        if (Intrinsics.c(this.f11135a, r9.f11135a) == true) goto L12;
        return false;
    L12:
        if (Duration.u(this.f11136b, r9.f11136b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f11135a.hashCode() * 31;
        return Duration.K(this.f11136b) + r3;
    }

    public final String toString() {
        return "NotFilled(error=" + this.f11135a + ", latency=" + Duration.b0(this.f11136b) + ")";
    }
}
