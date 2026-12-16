package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x63 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdRequest f18146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dq1 f18147b;

    public x63(AdRequest r3, dq1 r4) {
        Intrinsics.h(r3, "innerRequest");
        Intrinsics.h(r4, "component");
        this.f18146a = r3;
        this.f18147b = r4;
    }

    public final dq1 a() {
        return this.f18147b;
    }

    public final AdRequest b() {
        return this.f18146a;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof x63) == true) goto L8;
        return false;
    L8:
        x63 r6 = (x63) r5;
        if (Intrinsics.c(this.f18146a, r6.f18146a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f18147b, r6.f18147b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f18146a.hashCode() * 31;
        return this.f18147b.hashCode() + r3;
    }

    public final String toString() {
        return "RecursiveRequestComponent(innerRequest=" + this.f18146a + ", component=" + this.f18147b + ")";
    }
}
