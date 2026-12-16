package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
@J2ktIncompatible
public abstract class Striped<L> {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.Striped$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class CompactStriped<L> extends PowerOfTwoStriped<L> {
    }

    @VisibleForTesting
    static class LargeLazyStriped<L> extends PowerOfTwoStriped<L> {
    }

    private static class PaddedLock extends ReentrantLock {
    }

    private static class PaddedSemaphore extends Semaphore {
    }

    private static abstract class PowerOfTwoStriped<L> extends Striped<L> {
    }

    @VisibleForTesting
    static class SmallLazyStriped<L> extends PowerOfTwoStriped<L> {

        private static final class ArrayReference<L> extends WeakReference<L> {
        }
    }

    private static final class WeakSafeCondition extends ForwardingCondition {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Condition f38329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakSafeReadWriteLock f38330b;

        WeakSafeCondition(Condition r3, WeakSafeReadWriteLock r4) {
            this.f38329a = r3;
            this.f38330b = r4;
        }

        @Override // com.google.common.util.concurrent.ForwardingCondition
        Condition a() {
            return this.f38329a;
        }
    }

    private static final class WeakSafeLock extends ForwardingLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lock f38331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakSafeReadWriteLock f38332b;

        WeakSafeLock(Lock r3, WeakSafeReadWriteLock r4) {
            this.f38331a = r3;
            this.f38332b = r4;
        }

        @Override // com.google.common.util.concurrent.ForwardingLock
        Lock a() {
            return this.f38331a;
        }

        @Override // com.google.common.util.concurrent.ForwardingLock, java.util.concurrent.locks.Lock
        public Condition newCondition() {
            return new WeakSafeCondition(this.f38331a.newCondition(), this.f38332b);
        }
    }

    private static final class WeakSafeReadWriteLock implements ReadWriteLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReadWriteLock f38333a;

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock readLock() {
            return new WeakSafeLock(this.f38333a.readLock(), this);
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock writeLock() {
            return new WeakSafeLock(this.f38333a.writeLock(), this);
        }
    }
}
