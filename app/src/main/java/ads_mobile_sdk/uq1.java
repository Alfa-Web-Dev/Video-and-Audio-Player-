package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class uq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c41 f16245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public fq2 f16247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16248g;

    public /* synthetic */ uq1() {
        this("", "", 0, c41.f1727c, 0, null, false);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof uq1) == true) goto L8;
        return false;
    L8:
        uq1 r6 = (uq1) r5;
        if (Intrinsics.c(this.f16242a, r6.f16242a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f16243b, r6.f16243b) == true) goto L15;
        return false;
    L15:
        if (this.f16244c == r6.f16244c) goto L18;
        return false;
    L18:
        if (this.f16245d == r6.f16245d) goto L21;
        return false;
    L21:
        if (this.f16246e == r6.f16246e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f16247f, r6.f16247f) == true) goto L27;
        return false;
    L27:
        if (this.f16248g == r6.f16248g) goto L29;
        return false;
    L29:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int r3 = this.f16242a.hashCode() * 31;
        int r4 = bc.a(this.f16243b, r3, 31);
        int r5 = b2.a(this.f16244c, r4, 31);
        int r6 = (this.f16245d.hashCode() + r5) * 31;
        int r7 = b2.a(this.f16246e, r6, 31);
        fq2 r8 = this.f16247f;
        if (r8 != null) goto L5;
        int r9 = 0;
    L6:
        int r10 = (r7 + r9) * 31;
        boolean r11 = this.f16248g;
        ?? r12 = r11;
        if (r11 == false) goto L10;
        r12 = 1;
    L10:
        return r10 + r12;
    L5:
        r9 = r8.hashCode();
        goto L6
    }

    public final String toString() {
        return "InternalRequestTraceMeta(internalRequestId=" + this.f16242a + ", gwsQueryId=" + this.f16243b + ", sequenceNumber=" + this.f16244c + ", scarRequestType=" + this.f16245d + ", mediationChainLength=" + this.f16246e + ", persistentCacheRequestData=" + this.f16247f + ", isHtmlAdResponse=" + this.f16248g + ")";
    }

    public uq1(String r3, String r4, int r5, c41 r6, int r7, fq2 r8, boolean r9) {
        Intrinsics.h(r3, "internalRequestId");
        Intrinsics.h(r4, "gwsQueryId");
        Intrinsics.h(r6, "scarRequestType");
        this.f16242a = r3;
        this.f16243b = r4;
        this.f16244c = r5;
        this.f16245d = r6;
        this.f16246e = r7;
        this.f16247f = r8;
        this.f16248g = r9;
    }
}
