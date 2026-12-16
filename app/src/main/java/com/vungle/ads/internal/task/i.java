package com.vungle.ads.internal.task;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i implements com.vungle.ads.internal.executor.h {
    public i() {
    }

    public abstract int a();

    @Override // java.lang.Comparable
    public int compareTo(Object r3) {
        Intrinsics.h(r3, "other");
        if ((r3 instanceof i) == false) goto L6;
        int r4 = a();
        return Intrinsics.j(((i) r3).a(), r4);
    L6:
        return -1;
    }
}
