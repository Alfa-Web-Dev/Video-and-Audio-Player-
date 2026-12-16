package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class z84 implements a94 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19750a;

    public z84(String r3) {
        Intrinsics.h(r3, "renderStatus");
        this.f19750a = r3;
    }

    @Override // ads_mobile_sdk.a94
    public final String a() {
        return this.f19750a;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof z84) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f19750a, ((z84) r4).f19750a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f19750a.hashCode();
    }

    public final String toString() {
        return "NotFilled(renderStatus=" + this.f19750a + ")";
    }
}
