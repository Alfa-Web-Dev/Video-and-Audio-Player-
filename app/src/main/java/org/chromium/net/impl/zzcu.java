package org.chromium.net.impl;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes7.dex */
final class zzcu implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Executor f98116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzcv f98117b;

    zzcu(zzcv r3, Executor r4) {
        this.f98116a = r4;
        Objects.requireNonNull(r3);
        this.f98117b = r3;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        this.f98116a.execute(r3);     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        e = move-exception;
        this.f98117b.m(e);
    }
}
