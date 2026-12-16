package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ip1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7231b;

    public ip1(String r3, String r4) {
        Intrinsics.h(r3, "description");
        Intrinsics.h(r4, "muteUrl");
        this.f7230a = r3;
        this.f7231b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ip1) == true) goto L8;
        return false;
    L8:
        ip1 r6 = (ip1) r5;
        if (Intrinsics.c(this.f7230a, r6.f7230a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f7231b, r6.f7231b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f7230a.hashCode() * 31;
        return this.f7231b.hashCode() + r3;
    }

    public final String toString() {
        return "InternalMuteThisAdReason(description=" + this.f7230a + ", muteUrl=" + this.f7231b + ")";
    }
}
