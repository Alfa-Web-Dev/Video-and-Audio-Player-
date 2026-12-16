package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class Monitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReentrantLock f38260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Guard f38261b;

    public static abstract class Guard {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Condition f38262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Guard f38263b;

        public abstract boolean a();
    }

    private boolean c(Guard r3) {
        return r3.a();
    L6:
        e = move-exception;
        e();
        throw e;
    }

    private void e() {
        Guard r3 = this.f38261b;
    L3:
        if (r3 == null) goto L5;
        r3.f38262a.signalAll();
        r3 = r3.f38263b;
        goto L3
    }

    private void f() {
        Guard r3 = this.f38261b;
    L3:
        if (r3 == null) goto L9;
        if (c(r3) == true) goto L6;
        r3 = r3.f38263b;
        goto L3
    L6:
        r3.f38262a.signal();
        return;
    }

    public void a() {
        this.f38260a.lock();
    }

    public boolean b() {
        return this.f38260a.isHeldByCurrentThread();
    }

    public void d() {
        ReentrantLock r3 = this.f38260a;
    L7:
        th = move-exception;
        r3.unlock();
        throw th;
    L4:
        if (r3.getHoldCount() != 1) goto L9;
        f();     // Catch: Throwable -> L7
    L9:
        r3.unlock();
    }
}
