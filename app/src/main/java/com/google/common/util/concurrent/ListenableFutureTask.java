package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class ListenableFutureTask<V> extends FutureTask<V> implements ListenableFuture<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutionList f38252a;

    ListenableFutureTask(Callable r3) {
        super(r3);
        this.f38252a = new ExecutionList();
    }

    public static ListenableFutureTask a(Callable r3) {
        return new ListenableFutureTask(r3);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable r3, Executor r4) {
        this.f38252a.a(r3, r4);
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        this.f38252a.b();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public Object get(long r6, TimeUnit r8) {
        long r3 = r8.toNanos(r6);
        if (r3 > 2147483647999999999L) goto L7;
        return super.get(r6, r8);
    L7:
        return super.get(Math.min(r3, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
