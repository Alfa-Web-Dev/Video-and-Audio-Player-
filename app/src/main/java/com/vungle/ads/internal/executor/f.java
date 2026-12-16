package com.vungle.ads.internal.executor;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f80572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f80573b;

    public f(Runnable r3, Runnable r4) {
        this.f80572a = r3;
        this.f80573b = r4;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r3) {
        Intrinsics.h(r3, "other");
        Runnable r4 = this.f80572a;
        if ((r4 instanceof com.vungle.ads.internal.task.i) == true) goto L5;
        return 0;
    L5:
        return ((com.vungle.ads.internal.task.i) r4).compareTo(r3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r3 = j.f80575b;
        Runnable r4 = this.f80572a;
        Runnable r5 = this.f80573b;
        r4.run();     // Catch: OutOfMemoryError -> L5
        return;
    L5:
        r5.run();
    }
}
