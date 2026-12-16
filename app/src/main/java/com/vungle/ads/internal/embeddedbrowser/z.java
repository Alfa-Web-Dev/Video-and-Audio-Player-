package com.vungle.ads.internal.embeddedbrowser;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f80555a;

    public z(w r3) {
        Intrinsics.h(r3, "policy");
        super(0);
        this.f80555a = r3;
    }

    public final w a() {
        return this.f80555a;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof z) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f80555a, ((z) r4).f80555a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f80555a.hashCode();
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Enabled(policy=");
        r3.append(this.f80555a);
        r3.append(')');
        return r3.toString();
    }
}
