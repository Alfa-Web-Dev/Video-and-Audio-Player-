package ads_mobile_sdk;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ys2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f19332h;

    public ys2(boolean r3, String r4, boolean r5, boolean r6, String r7, int r8, String r9, Map r10) {
        Intrinsics.h(r4, "prefetchUrl");
        Intrinsics.h(r7, "hsdpServiceTargetAppPackageName");
        Intrinsics.h(r9, "hsdpServiceReferrer");
        Intrinsics.h(r10, "hsdpServiceExtraQueryParams");
        this.f19325a = r3;
        this.f19326b = r4;
        this.f19327c = r5;
        this.f19328d = r6;
        this.f19329e = r7;
        this.f19330f = r8;
        this.f19331g = r9;
        this.f19332h = r10;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ys2) == true) goto L8;
        return false;
    L8:
        ys2 r6 = (ys2) r5;
        if (this.f19325a == r6.f19325a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f19326b, r6.f19326b) == true) goto L15;
        return false;
    L15:
        if (this.f19327c == r6.f19327c) goto L18;
        return false;
    L18:
        if (this.f19328d == r6.f19328d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f19329e, r6.f19329e) == true) goto L24;
        return false;
    L24:
        if (this.f19330f == r6.f19330f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f19331g, r6.f19331g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f19332h, r6.f19332h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final int hashCode() {
        boolean r3 = this.f19325a;
        ?? r4 = 1;
        ?? r5 = r3;
        if (r3 == false) goto L5;
        r5 = 1;
    L5:
        int r6 = bc.a(this.f19326b, r5 * 31, 31);
        boolean r7 = this.f19327c;
        ?? r8 = r7;
        if (r7 == false) goto L8;
        r8 = 1;
    L8:
        int r9 = (r6 + r8) * 31;
        boolean r10 = this.f19328d;
        if (r10 == true) goto L13;
        r4 = r10;
    L13:
        return this.f19332h.hashCode() + bc.a(this.f19331g, b2.a(this.f19330f, bc.a(this.f19329e, (r9 + r4) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "PlayPrewarmOptions(enablePrewarming=" + this.f19325a + ", prefetchUrl=" + this.f19326b + ", skipOfflineNotificationFlow=" + this.f19327c + ", enableHsdpService=" + this.f19328d + ", hsdpServiceTargetAppPackageName=" + this.f19329e + ", hsdpInvocationCallbackBitmask=" + this.f19330f + ", hsdpServiceReferrer=" + this.f19331g + ", hsdpServiceExtraQueryParams=" + this.f19332h + ")";
    }
}
