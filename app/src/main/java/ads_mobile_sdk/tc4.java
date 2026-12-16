package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class tc4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sc4 f15270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15273d;

    public /* synthetic */ tc4(sc4 r3, int r4, int r5, int r6) {
        if ((r6 & 2) == 0) goto L6;
        r4 = 0;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = 0;
    L8:
        this(r3, r4, r5, false);
    }

    public final boolean a() {
        if (this.f15270a != sc4.f14353a) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof tc4) == true) goto L8;
        return false;
    L8:
        tc4 r6 = (tc4) r5;
        if (this.f15270a == r6.f15270a) goto L12;
        return false;
    L12:
        if (this.f15271b == r6.f15271b) goto L15;
        return false;
    L15:
        if (this.f15272c == r6.f15272c) goto L18;
        return false;
    L18:
        if (this.f15273d == r6.f15273d) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int r3 = this.f15270a.hashCode() * 31;
        int r4 = b2.a(this.f15271b, r3, 31);
        int r5 = b2.a(this.f15272c, r4, 31);
        boolean r6 = this.f15273d;
        ?? r7 = r6;
        if (r6 == false) goto L6;
        r7 = 1;
    L6:
        return r5 + r7;
    }

    public final String toString() {
        return "WebViewSize(type=" + this.f15270a + ", widthInPixels=" + this.f15271b + ", heightInPixels=" + this.f15272c + ", isFluidHeight=" + this.f15273d + ")";
    }

    public tc4(sc4 r3, int r4, int r5, boolean r6) {
        Intrinsics.h(r3, "type");
        this.f15270a = r3;
        this.f15271b = r4;
        this.f15272c = r5;
        this.f15273d = r6;
    }
}
