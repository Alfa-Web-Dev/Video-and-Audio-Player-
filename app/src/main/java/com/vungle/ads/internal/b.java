package com.vungle.ads.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends h {
    public b() {
        super("FINISHED", 5, 0);
    }

    @Override // com.vungle.ads.internal.h
    public final boolean a(h r3) {
        Intrinsics.h(r3, "adState");
        return false;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "completed";
    }
}
