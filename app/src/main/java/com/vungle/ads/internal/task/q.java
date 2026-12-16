package com.vungle.ads.internal.task;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f81312a;

    public q(WeakReference r3) {
        Intrinsics.h(r3, "runner");
        this.f81312a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r r3 = (r) this.f81312a.get();
        if (r3 == null) goto L6;
        r3.a();
        return;
    }
}
