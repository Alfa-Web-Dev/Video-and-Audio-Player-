package org.junit.runner.notification;

import org.junit.runner.Description;
import org.junit.runner.Result;

/* JADX INFO: loaded from: classes4.dex */
@RunListener.ThreadSafe
final class SynchronizedRunListener extends RunListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RunListener f99488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f99489b;

    SynchronizedRunListener(RunListener r3, Object r4) {
        this.f99488a = r3;
        this.f99489b = r4;
    }

    @Override // org.junit.runner.notification.RunListener
    public void a(Failure r3) {
        Object r4 = this.f99489b;
        monitor-enter(r4);
        this.f99488a.a(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.junit.runner.notification.RunListener
    public void b(Failure r3) {
        Object r4 = this.f99489b;
        monitor-enter(r4);
        this.f99488a.b(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.junit.runner.notification.RunListener
    public void c(Description r3) {
        Object r4 = this.f99489b;
        monitor-enter(r4);
        this.f99488a.c(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.junit.runner.notification.RunListener
    public void d(Description r3) {
        Object r4 = this.f99489b;
        monitor-enter(r4);
        this.f99488a.d(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.junit.runner.notification.RunListener
    public void e(Result r3) {
        Object r4 = this.f99489b;
        monitor-enter(r4);
        this.f99488a.e(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof SynchronizedRunListener) == true) goto L10;
        return false;
    L10:
        return this.f99488a.equals(((SynchronizedRunListener) r3).f99488a);
    }

    @Override // org.junit.runner.notification.RunListener
    public void f(Description r3) {
        Object r4 = this.f99489b;
        monitor-enter(r4);
        this.f99488a.f(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.junit.runner.notification.RunListener
    public void g(Description r3) {
        Object r4 = this.f99489b;
        monitor-enter(r4);
        this.f99488a.g(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.junit.runner.notification.RunListener
    public void h(Description r3) {
        Object r4 = this.f99489b;
        monitor-enter(r4);
        this.f99488a.h(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public int hashCode() {
        return this.f99488a.hashCode();
    }

    @Override // org.junit.runner.notification.RunListener
    public void i(Description r3) {
        Object r4 = this.f99489b;
        monitor-enter(r4);
        this.f99488a.i(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public String toString() {
        return this.f99488a.toString() + " (with synchronization wrapper)";
    }
}
