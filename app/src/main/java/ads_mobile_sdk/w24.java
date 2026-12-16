package ads_mobile_sdk;

import java.util.Arrays;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class w24 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f17254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dn2[] f17255b;

    public w24(UUID r3, dn2[] r4) {
        Intrinsics.h(r3, "rootTraceId");
        Intrinsics.h(r4, "perTraceMeta");
        this.f17254a = r3;
        this.f17255b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof w24) == true) goto L8;
        return false;
    L8:
        w24 r6 = (w24) r5;
        if (Intrinsics.c(this.f17254a, r6.f17254a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f17255b, r6.f17255b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f17254a.hashCode() * 31;
        return Arrays.hashCode(this.f17255b) + r3;
    }

    public final String toString() {
        return "TraceSnapshot(rootTraceId=" + this.f17254a + ", perTraceMeta=" + Arrays.toString(this.f17255b) + ")";
    }
}
