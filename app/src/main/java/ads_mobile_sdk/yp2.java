package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class yp2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdRequest f19247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ek3 f19248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19249c;

    public yp2(AdRequest r3, ek3 r4, int r5) {
        Intrinsics.h(r3, "request");
        Intrinsics.h(r4, "response");
        this.f19247a = r3;
        this.f19248b = r4;
        this.f19249c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof yp2) == true) goto L8;
        return false;
    L8:
        yp2 r6 = (yp2) r5;
        if (Intrinsics.c(this.f19247a, r6.f19247a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f19248b, r6.f19248b) == true) goto L15;
        return false;
    L15:
        if (this.f19249c == r6.f19249c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f19247a.hashCode() * 31;
        int r4 = (this.f19248b.hashCode() + r3) * 31;
        return Integer.hashCode(this.f19249c) + r4;
    }

    public final String toString() {
        return "InnerAdResponse(request=" + this.f19247a + ", response=" + this.f19248b + ", sequenceNumber=" + this.f19249c + ")";
    }
}
