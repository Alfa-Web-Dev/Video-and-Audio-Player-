package com.vungle.ads.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends h {
    public e() {
        super("NEW", 0, 0);
    }

    @Override // com.vungle.ads.internal.h
    public final boolean a(h r3) {
        Intrinsics.h(r3, "adState");
        if (r3 != h.f80585b) goto L5;
        return true;
    L5:
        if (r3 != h.f80586c) goto L7;
        return true;
    L7:
        if (r3 == h.f80590g) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "idle";
    }
}
