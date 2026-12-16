package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f80776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f80777c;

    public h3(String r3, boolean r4, boolean r5) {
        Intrinsics.h(r3, "description");
        this.f80775a = r3;
        this.f80776b = r4;
        this.f80777c = r5;
    }

    public final boolean a() {
        return this.f80776b;
    }

    public final boolean b() {
        return this.f80777c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof h3) == true) goto L8;
        return false;
    L8:
        h3 r6 = (h3) r5;
        if (Intrinsics.c(this.f80775a, r6.f80775a) == true) goto L12;
        return false;
    L12:
        if (this.f80776b == r6.f80776b) goto L15;
        return false;
    L15:
        if (this.f80777c == r6.f80777c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int r3 = this.f80775a.hashCode() * 31;
        boolean r4 = this.f80776b;
        ?? r5 = 1;
        ?? r6 = r4;
        if (r4 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.f80777c;
        if (r8 == true) goto L10;
        r5 = r8;
    L10:
        return r7 + r5;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("ErrorInfo(description=");
        r3.append(this.f80775a);
        r3.append(", errorIsTerminal=");
        r3.append(this.f80776b);
        r3.append(", isRetryCode=");
        r3.append(this.f80777c);
        r3.append(')');
        return r3.toString();
    }

    public /* synthetic */ h3(String r3, boolean r4, boolean r5, int r6) {
        if ((r6 & 2) == 0) goto L6;
        r4 = false;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = false;
    L8:
        this(r3, r4, r5);
    }
}
