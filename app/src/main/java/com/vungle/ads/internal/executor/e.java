package com.vungle.ads.internal.executor;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends com.vungle.ads.internal.task.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f80570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f80571b;

    public e(Runnable r3, Runnable r4) {
        this.f80570a = r3;
        this.f80571b = r4;
    }

    @Override // com.vungle.ads.internal.task.i
    public final int a() {
        return ((com.vungle.ads.internal.task.i) this.f80570a).a();
    }

    @Override // com.vungle.ads.internal.task.i, java.lang.Comparable
    public final int compareTo(Object r3) {
        Intrinsics.h(r3, "other");
        if ((r3 instanceof com.vungle.ads.internal.task.i) == false) goto L6;
        int r4 = a();
        return Intrinsics.j(((com.vungle.ads.internal.task.i) r3).a(), r4);
    L6:
        return 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r3 = j.f80575b;
        Runnable r4 = this.f80570a;
        Runnable r5 = this.f80571b;
        r4.run();     // Catch: OutOfMemoryError -> L5
        return;
    L5:
        r5.run();
    }
}
