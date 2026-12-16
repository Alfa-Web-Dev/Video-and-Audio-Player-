package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class ForwardingListenableFuture<V> extends ForwardingFuture<V> implements ListenableFuture<V> {

    public static abstract class SimpleForwardingListenableFuture<V> extends ForwardingListenableFuture<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ListenableFuture f38219c;

        protected SimpleForwardingListenableFuture(ListenableFuture r3) {
            this.f38219c = (ListenableFuture) Preconditions.t(r3);
        }

        @Override // com.google.common.util.concurrent.ForwardingListenableFuture, com.google.common.util.concurrent.ForwardingFuture
        protected /* bridge */ /* synthetic */ Future Y0() {
            return Z0();
        }

        @Override // com.google.common.util.concurrent.ForwardingListenableFuture
        protected final ListenableFuture Z0() {
            return this.f38219c;
        }

        @Override // com.google.common.util.concurrent.ForwardingListenableFuture, com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Z0();
        }
    }

    protected ForwardingListenableFuture() {
    }

    @Override // com.google.common.util.concurrent.ForwardingFuture
    protected /* bridge */ /* synthetic */ Future Y0() {
        return Z0();
    }

    protected abstract ListenableFuture Z0();

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable r3, Executor r4) {
        Z0().addListener(r3, r4);
    }

    @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Z0();
    }
}
