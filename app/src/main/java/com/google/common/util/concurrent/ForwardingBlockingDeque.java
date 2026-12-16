package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.collect.ForwardingDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Queue;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class ForwardingBlockingDeque<E> extends ForwardingDeque<E> implements BlockingDeque<E> {
    @Override // com.google.common.collect.ForwardingDeque
    protected /* bridge */ /* synthetic */ Deque Y0() {
        return Z0();
    }

    protected abstract BlockingDeque Z0();

    @Override // com.google.common.collect.ForwardingDeque, com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Z0();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection r3) {
        return Z0().drainTo(r3);
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public boolean offer(Object r3, long r4, TimeUnit r5) {
        return Z0().offer(r3, r4, r5);
    }

    @Override // java.util.concurrent.BlockingDeque
    public boolean offerFirst(Object r3, long r4, TimeUnit r5) {
        return Z0().offerFirst(r3, r4, r5);
    }

    @Override // java.util.concurrent.BlockingDeque
    public boolean offerLast(Object r3, long r4, TimeUnit r5) {
        return Z0().offerLast(r3, r4, r5);
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public Object poll(long r3, TimeUnit r4) {
        return Z0().poll(r3, r4);
    }

    @Override // java.util.concurrent.BlockingDeque
    public Object pollFirst(long r3, TimeUnit r4) {
        return Z0().pollFirst(r3, r4);
    }

    @Override // java.util.concurrent.BlockingDeque
    public Object pollLast(long r3, TimeUnit r4) {
        return Z0().pollLast(r3, r4);
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public void put(Object r3) {
        Z0().put(r3);
    }

    @Override // java.util.concurrent.BlockingDeque
    public void putFirst(Object r3) {
        Z0().putFirst(r3);
    }

    @Override // java.util.concurrent.BlockingDeque
    public void putLast(Object r3) {
        Z0().putLast(r3);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return Z0().remainingCapacity();
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public Object take() {
        return Z0().take();
    }

    @Override // java.util.concurrent.BlockingDeque
    public Object takeFirst() {
        return Z0().takeFirst();
    }

    @Override // java.util.concurrent.BlockingDeque
    public Object takeLast() {
        return Z0().takeLast();
    }

    @Override // com.google.common.collect.ForwardingDeque, com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return Z0();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection r3, int r4) {
        return Z0().drainTo(r3, r4);
    }

    @Override // com.google.common.collect.ForwardingDeque, com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Queue delegate() {
        return Z0();
    }
}
