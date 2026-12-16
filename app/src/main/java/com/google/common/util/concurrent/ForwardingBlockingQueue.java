package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.collect.ForwardingQueue;
import java.util.Collection;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class ForwardingBlockingQueue<E> extends ForwardingQueue<E> implements BlockingQueue<E> {
    protected abstract BlockingQueue Y0();

    @Override // com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Y0();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection r3, int r4) {
        return Y0().drainTo(r3, r4);
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(Object r3, long r4, TimeUnit r5) {
        return Y0().offer(r3, r4, r5);
    }

    @Override // java.util.concurrent.BlockingQueue
    public Object poll(long r3, TimeUnit r4) {
        return Y0().poll(r3, r4);
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(Object r3) {
        Y0().put(r3);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return Y0().remainingCapacity();
    }

    @Override // java.util.concurrent.BlockingQueue
    public Object take() {
        return Y0().take();
    }

    @Override // com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return Y0();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection r3) {
        return Y0().drainTo(r3);
    }

    @Override // com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Queue delegate() {
        return Y0();
    }
}
