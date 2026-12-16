package org.chromium.net.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public final class zzef implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f98228a;

    public zzef(Executor r3) {
        this.f98228a = r3;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r4) {
        zzee r3 = new zzee(r4, Thread.currentThread(), null);
        this.f98228a.execute(r3);
        if (zzee.a(r3) != null) goto L7;
        zzee.b(r3, null);
        return;
    L7:
        throw zzee.a(r3);
    }
}
