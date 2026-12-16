package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class B6 extends C6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3045kl f46315a;

    public B6() {
        this.f46315a = null;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof B6) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f46315a, ((B6) r4).f46315a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        C3045kl r3 = this.f46315a;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.hashCode();
    }

    public final String toString() {
        return "UnAvailable(vastBeaconData=" + this.f46315a + ")";
    }

    public B6(C3045kl r3) {
        this.f46315a = r3;
    }
}
