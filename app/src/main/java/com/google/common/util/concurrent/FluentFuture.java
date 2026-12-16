package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.errorprone.annotations.DoNotMock;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
@DoNotMock
public abstract class FluentFuture<V> extends GwtFluentFutureCatchingSpecialization<V> {

    static abstract class TrustedFuture<V> extends FluentFuture<V> implements AbstractFuture.Trusted<V> {
        TrustedFuture() {
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.ListenableFuture
        public final void addListener(Runnable r3, Executor r4) {
            super.addListener(r3, r4);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean cancel(boolean r3) {
            return super.cancel(r3);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final Object get(long r3, TimeUnit r4) {
            return super.get(r3, r4);
        }
    }

    FluentFuture() {
    }

    public static FluentFuture H(ListenableFuture r3) {
        if ((r3 instanceof FluentFuture) == false) goto L7;
        return (FluentFuture) r3;
    L7:
        return new ForwardingFluentFuture(r3);
    }

    public final FluentFuture F(Class r3, Function r4, Executor r5) {
        return (FluentFuture) Futures.d(this, r3, r4, r5);
    }

    public final FluentFuture G(Class r3, AsyncFunction r4, Executor r5) {
        return (FluentFuture) Futures.e(this, r3, r4, r5);
    }

    public final FluentFuture I(Function r3, Executor r4) {
        return (FluentFuture) Futures.o(this, r3, r4);
    }

    public final FluentFuture J(AsyncFunction r3, Executor r4) {
        return (FluentFuture) Futures.p(this, r3, r4);
    }
}
