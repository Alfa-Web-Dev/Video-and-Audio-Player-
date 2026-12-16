package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingDeque<E> extends ForwardingQueue<E> implements Deque<E> {
    protected abstract Deque Y0();

    @Override // java.util.Deque
    public void addFirst(Object r3) {
        Y0().addFirst(r3);
    }

    @Override // java.util.Deque
    public void addLast(Object r3) {
        Y0().addLast(r3);
    }

    @Override // com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Y0();
    }

    @Override // java.util.Deque
    public Iterator descendingIterator() {
        return Y0().descendingIterator();
    }

    @Override // java.util.Deque
    public Object getFirst() {
        return Y0().getFirst();
    }

    @Override // java.util.Deque
    public Object getLast() {
        return Y0().getLast();
    }

    @Override // java.util.Deque
    public boolean offerFirst(Object r3) {
        return Y0().offerFirst(r3);
    }

    @Override // java.util.Deque
    public boolean offerLast(Object r3) {
        return Y0().offerLast(r3);
    }

    @Override // java.util.Deque
    public Object peekFirst() {
        return Y0().peekFirst();
    }

    @Override // java.util.Deque
    public Object peekLast() {
        return Y0().peekLast();
    }

    @Override // java.util.Deque
    public Object pollFirst() {
        return Y0().pollFirst();
    }

    @Override // java.util.Deque
    public Object pollLast() {
        return Y0().pollLast();
    }

    @Override // java.util.Deque
    public Object pop() {
        return Y0().pop();
    }

    @Override // java.util.Deque
    public void push(Object r3) {
        Y0().push(r3);
    }

    @Override // java.util.Deque
    public Object removeFirst() {
        return Y0().removeFirst();
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object r3) {
        return Y0().removeFirstOccurrence(r3);
    }

    @Override // java.util.Deque
    public Object removeLast() {
        return Y0().removeLast();
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object r3) {
        return Y0().removeLastOccurrence(r3);
    }

    @Override // com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return Y0();
    }

    @Override // com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Queue delegate() {
        return Y0();
    }
}
