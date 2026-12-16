package ads_mobile_sdk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class vo3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f17024b;

    public vo3(String r3, List r4) {
        Intrinsics.h(r3, "signalBlob");
        this.f17023a = r3;
        this.f17024b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof vo3) == true) goto L8;
        return false;
    L8:
        vo3 r6 = (vo3) r5;
        if (Intrinsics.c(this.f17023a, r6.f17023a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f17024b, r6.f17024b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f17023a.hashCode() * 31;
        List r4 = this.f17024b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        return "SignalResponse(signalBlob=" + this.f17023a + ", csrbErrors=" + this.f17024b + ")";
    }
}
