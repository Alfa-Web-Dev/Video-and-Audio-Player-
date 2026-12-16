package com.vungle.ads.internal.embeddedbrowser;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80493a;

    public a0(String r3) {
        Intrinsics.h(r3, "reason");
        super(0);
        this.f80493a = r3;
    }

    public final String a() {
        return this.f80493a;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof a0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f80493a, ((a0) r4).f80493a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f80493a.hashCode();
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Invalid(reason=");
        r3.append(this.f80493a);
        r3.append(')');
        return r3.toString();
    }
}
