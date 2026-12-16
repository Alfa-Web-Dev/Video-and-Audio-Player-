package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class JdkFutureAdapters {

    private static class ListenableFutureAdapter<V> extends ForwardingFuture<V> implements ListenableFuture<V> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ThreadFactory f38246g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Executor f38247h = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Executor f38248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ExecutionList f38249d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicBoolean f38250e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Future f38251f;

        static {
            ThreadFactory r3 = new ThreadFactoryBuilder().e(true).f("ListenableFutureAdapter-thread-%d").b();
            f38246g = r3;
            f38247h = Executors.newCachedThreadPool(r3);
        }

        public static /* synthetic */ void Z0(ListenableFutureAdapter r3) {
            r3.getClass();
            Uninterruptibles.a(r3.f38251f);     // Catch: Throwable -> L6
        L4:
            r3.f38249d.b();
        }

        @Override // com.google.common.util.concurrent.ForwardingFuture
        protected Future Y0() {
            return this.f38251f;
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public void addListener(Runnable r3, Executor r4) {
            this.f38249d.a(r3, r4);
            if (this.f38250e.compareAndSet(false, true) == true) goto L5;
            return;
        L5:
            if (this.f38251f.isDone() == false) goto L8;
            this.f38249d.b();
            return;
        L8:
            this.f38248c.execute(new j(this));
        }

        @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }
    }
}
