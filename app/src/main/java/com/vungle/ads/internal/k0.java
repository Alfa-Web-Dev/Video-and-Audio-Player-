package com.vungle.ads.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l0 f80605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l0 f80606b;

    public k0(l0 r3, l0 r4) {
        Intrinsics.h(r3, "downCoordinate");
        Intrinsics.h(r4, "upCoordinate");
        this.f80605a = r3;
        this.f80606b = r4;
    }

    public final l0 a() {
        return this.f80605a;
    }

    public final l0 b() {
        return this.f80606b;
    }

    public final boolean c() {
        l0 r3 = this.f80605a;
        if (r3.f80611a != Integer.MIN_VALUE) goto L5;
        return false;
    L5:
        if (r3.f80612b == Integer.MIN_VALUE) goto L14;
        l0 r4 = this.f80606b;
        if (r4.f80611a != Integer.MIN_VALUE) goto L9;
        return false;
    L9:
        if (r4.f80612b == Integer.MIN_VALUE) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof k0) == true) goto L8;
        return false;
    L8:
        k0 r6 = (k0) r5;
        if (Intrinsics.c(this.f80605a, r6.f80605a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80606b, r6.f80606b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f80605a.hashCode() * 31;
        return this.f80606b.hashCode() + r3;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("ClickCoordinate(downCoordinate=");
        r3.append(this.f80605a);
        r3.append(", upCoordinate=");
        r3.append(this.f80606b);
        r3.append(')');
        return r3.toString();
    }

    public final void a(l0 r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f80605a = r3;
    }

    public final void b(l0 r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f80606b = r3;
    }
}
