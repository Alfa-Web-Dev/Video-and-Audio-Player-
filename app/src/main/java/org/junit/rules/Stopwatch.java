package org.junit.rules;

import org.junit.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class Stopwatch implements TestRule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Clock f99416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile long f99417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f99418c;

    /* JADX INFO: renamed from: org.junit.rules.Stopwatch$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class Clock {
        public long a() {
            return System.nanoTime();
        }
    }

    private class InternalWatcher extends TestWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Stopwatch f99419a;

        private InternalWatcher(Stopwatch r3) {
            this.f99419a = r3;
        }

        @Override // org.junit.rules.TestWatcher
        protected void f(Throwable r4, Description r5) {
            Stopwatch.c(this.f99419a);
            Stopwatch r3 = this.f99419a;
            r3.d(Stopwatch.b(r3), r4, r5);
        }

        @Override // org.junit.rules.TestWatcher
        protected void h(Description r4) {
            Stopwatch r3 = this.f99419a;
            r3.e(Stopwatch.b(r3), r4);
        }

        @Override // org.junit.rules.TestWatcher
        protected void j(AssumptionViolatedException r4, Description r5) {
            Stopwatch.c(this.f99419a);
            Stopwatch r3 = this.f99419a;
            r3.g(Stopwatch.b(r3), r4, r5);
        }

        @Override // org.junit.rules.TestWatcher
        protected void m(Description r3) {
            Stopwatch.a(this.f99419a);
        }

        @Override // org.junit.rules.TestWatcher
        protected void o(Description r4) {
            Stopwatch.c(this.f99419a);
            Stopwatch r3 = this.f99419a;
            r3.j(Stopwatch.b(r3), r4);
        }

        /* synthetic */ InternalWatcher(Stopwatch r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    static /* synthetic */ void a(Stopwatch r3) {
        r3.h();
    }

    static /* synthetic */ long b(Stopwatch r3) {
        return r3.f();
    }

    static /* synthetic */ void c(Stopwatch r3) {
        r3.i();
    }

    private long f() {
        if (this.f99417b == 0) goto L10;
        long r3 = this.f99418c;
        if (r3 != 0) goto L8;
        r3 = this.f99416a.a();
    L8:
        return r3 - this.f99417b;
    L10:
        throw new IllegalStateException("Test has not started");
    }

    private void h() {
        this.f99417b = this.f99416a.a();
        this.f99418c = 0;
    }

    private void i() {
        this.f99418c = this.f99416a.a();
    }

    @Override // org.junit.rules.TestRule
    public final Statement apply(Statement r3, Description r4) {
        return new InternalWatcher(this, null).apply(r3, r4);
    }

    protected void d(long r3, Throwable r4, Description r5) {
    }

    protected void e(long r3, Description r4) {
    }

    protected void g(long r3, AssumptionViolatedException r4, Description r5) {
    }

    protected void j(long r3, Description r4) {
    }
}
