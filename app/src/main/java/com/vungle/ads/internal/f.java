package com.vungle.ads.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends h {
    public f() {
        super("PLAYING", 3, 0);
    }

    @Override // com.vungle.ads.internal.h
    public final boolean a(h r3) {
        Intrinsics.h(r3, "adState");
        if (r3 != h.f80588e) goto L5;
        return true;
    L5:
        if (r3 != h.f80589f) goto L7;
        return true;
    L7:
        if (r3 != h.f80590g) goto L9;
        return true;
    L9:
        if (r3 == h.f80586c) goto L17;
        return false;
    L17:
        return true;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "playing";
    }
}
