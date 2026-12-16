package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class pd2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qd2 f12281a;

    public pd2(qd2 r3) {
        Intrinsics.h(r3, "networkPingStrategy");
        this.f12281a = r3;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof pd2) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f12281a, ((pd2) r4).f12281a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f12281a.hashCode();
    }

    public final String toString() {
        return "NetworkPingConfig(networkPingStrategy=" + this.f12281a + ")";
    }
}
