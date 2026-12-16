package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
class ImmediateFuture<V> implements ListenableFuture<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final ListenableFuture f38239b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f38240c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f38241a;

    static final class ImmediateCancelledFuture<V> extends AbstractFuture.TrustedFuture<V> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final ImmediateCancelledFuture f38242h = null;

        static {
            if (AbstractFuture.f37992d == false) goto L5;
            ImmediateCancelledFuture r3 = null;
        L6:
            f38242h = r3;
            return;
        L5:
            r3 = new ImmediateCancelledFuture();
            goto L6
        }

        ImmediateCancelledFuture() {
            cancel(false);
        }
    }

    static final class ImmediateFailedFuture<V> extends AbstractFuture.TrustedFuture<V> {
        ImmediateFailedFuture(Throwable r3) {
            C(r3);
        }
    }

    static {
        f38239b = new ImmediateFuture(null);
        f38240c = Logger.getLogger(ImmediateFuture.class.getName());
    }

    ImmediateFuture(Object r3) {
        this.f38241a = r3;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable r6, Executor r7) {
        Preconditions.u(r6, "Runnable was null.");
        Preconditions.u(r7, "Executor was null.");
        r7.execute(r6);     // Catch: RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        f38240c.log(Level.SEVERE, "RuntimeException while executing runnable " + r6 + " with executor " + r7, e);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r3) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f38241a;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f38241a + "]]";
    }

    @Override // java.util.concurrent.Future
    public Object get(long r3, TimeUnit r4) {
        Preconditions.t(r4);
        return get();
    }
}
