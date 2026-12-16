package com.vungle.ads.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends h {
    public d() {
        super("LOADING", 1, 0);
    }

    @Override // com.vungle.ads.internal.h
    public final boolean a(h r3) {
        Intrinsics.h(r3, "adState");
        if (r3 != h.f80586c) goto L5;
        return true;
    L5:
        if (r3 == h.f80590g) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "loading";
    }
}
