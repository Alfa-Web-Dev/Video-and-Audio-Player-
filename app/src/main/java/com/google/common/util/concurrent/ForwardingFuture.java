package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ForwardingObject;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class ForwardingFuture<V> extends ForwardingObject implements Future<V> {

    public static abstract class SimpleForwardingFuture<V> extends ForwardingFuture<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Future f38218c;

        @Override // com.google.common.util.concurrent.ForwardingFuture
        protected final Future Y0() {
            return this.f38218c;
        }

        @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }
    }

    protected ForwardingFuture() {
    }

    protected abstract Future Y0();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r3) {
        return Y0().cancel(r3);
    }

    @Override // com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Y0();
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return Y0().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return Y0().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return Y0().isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long r3, TimeUnit r4) {
        return Y0().get(r3, r4);
    }
}
