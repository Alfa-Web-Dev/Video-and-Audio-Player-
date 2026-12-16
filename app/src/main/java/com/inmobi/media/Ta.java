package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Ta {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f47464b;

    public Ta(int r3) {
        this.f47463a = r3;
        this.f47464b = null;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Ta) == true) goto L8;
        return false;
    L8:
        Ta r6 = (Ta) r5;
        if (this.f47463a == r6.f47463a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f47464b, r6.f47464b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f47463a) * 31;
        Integer r4 = this.f47464b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        return "OpenRequestResultData(result=" + this.f47463a + ", errorCode=" + this.f47464b + ")";
    }

    public Ta(int r3, Integer r4) {
        this.f47463a = r3;
        this.f47464b = r4;
    }
}
