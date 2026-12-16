package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import androidx.concurrent.futures.AbstractResolvableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"RestrictedApi"})
class DelegatingScheduledFuture<V> extends AbstractResolvableFuture<V> implements ScheduledFuture<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledFuture f41885a;

    interface Completer<T> {
        void a(Throwable r3);

        void set(Object r3);
    }

    interface Resolver<T> {
        ScheduledFuture a(Completer r3);
    }

    DelegatingScheduledFuture(Resolver r3) {
        this.f41885a = r3.a(new AnonymousClass1(this));
    }

    static /* synthetic */ boolean a(DelegatingScheduledFuture r3, Object r4) {
        return r3.set(r4);
    }

    static /* synthetic */ boolean b(DelegatingScheduledFuture r3, Throwable r4) {
        return r3.setException(r4);
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    protected void afterDone() {
        this.f41885a.cancel(wasInterrupted());
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed r3) {
        return d(r3);
    }

    public int d(Delayed r3) {
        return this.f41885a.compareTo(r3);
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit r3) {
        return this.f41885a.getDelay(r3);
    }
}
