package com.google.common.util.concurrent;

import com.google.common.annotations.J2ktIncompatible;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
abstract class ForwardingCondition implements Condition {
    ForwardingCondition() {
    }

    abstract Condition a();

    @Override // java.util.concurrent.locks.Condition
    public void await() {
        a().await();
    }

    @Override // java.util.concurrent.locks.Condition
    public long awaitNanos(long r3) {
        return a().awaitNanos(r3);
    }

    @Override // java.util.concurrent.locks.Condition
    public void awaitUninterruptibly() {
        a().awaitUninterruptibly();
    }

    @Override // java.util.concurrent.locks.Condition
    public boolean awaitUntil(Date r3) {
        return a().awaitUntil(r3);
    }

    @Override // java.util.concurrent.locks.Condition
    public void signal() {
        a().signal();
    }

    @Override // java.util.concurrent.locks.Condition
    public void signalAll() {
        a().signalAll();
    }

    @Override // java.util.concurrent.locks.Condition
    public boolean await(long r3, TimeUnit r4) {
        return a().await(r3, r4);
    }
}
