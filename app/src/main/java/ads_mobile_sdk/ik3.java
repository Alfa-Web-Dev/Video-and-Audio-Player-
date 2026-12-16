package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ik3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ak3 f7130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ek3 f7131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hq2 f7133d;

    public /* synthetic */ ik3(ak3 r3, ek3 r4) {
        this(r3, r4, false, null);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ik3) == true) goto L8;
        return false;
    L8:
        ik3 r6 = (ik3) r5;
        if (Intrinsics.c(this.f7130a, r6.f7130a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f7131b, r6.f7131b) == true) goto L15;
        return false;
    L15:
        if (this.f7132c == r6.f7132c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f7133d, r6.f7133d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        int r3 = this.f7130a.f573a.hashCode() * 31;
        int r4 = (this.f7131b.hashCode() + r3) * 31;
        boolean r5 = this.f7132c;
        ?? r6 = r5;
        if (r5 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r4 + r6) * 31;
        hq2 r8 = this.f7133d;
        if (r8 != null) goto L8;
        int r9 = 0;
    L10:
        return r7 + r9;
    L8:
        r9 = r8.hashCode();
        goto L10
    }

    public final String toString() {
        return "ServerTransaction(serverRequest=" + this.f7130a + ", serverResponse=" + this.f7131b + ", isFromPersistentCache=" + this.f7132c + ", persistentCacheToken=" + this.f7133d + ")";
    }

    public ik3(ak3 r3, ek3 r4, boolean r5, hq2 r6) {
        Intrinsics.h(r3, "serverRequest");
        Intrinsics.h(r4, "serverResponse");
        this.f7130a = r3;
        this.f7131b = r4;
        this.f7132c = r5;
        this.f7133d = r6;
    }
}
