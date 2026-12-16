package org.junit.rules;

import java.util.List;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TestWatcher implements TestRule {
    public TestWatcher() {
    }

    static /* synthetic */ void a(TestWatcher r3, Description r4, List r5) {
        r3.n(r4, r5);
    }

    static /* synthetic */ void b(TestWatcher r3, Description r4, List r5) {
        r3.p(r4, r5);
    }

    static /* synthetic */ void c(TestWatcher r3, AssumptionViolatedException r4, Description r5, List r6) {
        r3.l(r4, r5, r6);
    }

    static /* synthetic */ void d(TestWatcher r3, Throwable r4, Description r5, List r6) {
        r3.g(r4, r5, r6);
    }

    static /* synthetic */ void e(TestWatcher r3, Description r4, List r5) {
        r3.i(r4, r5);
    }

    private void g(Throwable r3, Description r4, List r5) {
        f(r3, r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        r5.add(th);
    }

    private void i(Description r3, List r4) {
        h(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        r4.add(th);
    }

    private void l(AssumptionViolatedException r3, Description r4, List r5) {
    L6:
        th = move-exception;
        r5.add(th);
        return;
    L3:
        if ((r3 instanceof org.junit.AssumptionViolatedException) == false) goto L8;
        j((org.junit.AssumptionViolatedException) r3, r4);     // Catch: Throwable -> L6
        return;
    L8:
        k(r3, r4);     // Catch: Throwable -> L6
    }

    private void n(Description r3, List r4) {
        m(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        r4.add(th);
    }

    private void p(Description r3, List r4) {
        o(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        r4.add(th);
    }

    @Override // org.junit.rules.TestRule
    public Statement apply(final Statement r3, final Description r4) {
        return new AnonymousClass1(this, r4, r3);
    }

    protected void f(Throwable r3, Description r4) {
    }

    protected void h(Description r3) {
    }

    protected void j(org.junit.AssumptionViolatedException r3, Description r4) {
        k(r3, r4);
    }

    protected void k(AssumptionViolatedException r3, Description r4) {
    }

    protected void m(Description r3) {
    }

    protected void o(Description r3) {
    }
}
