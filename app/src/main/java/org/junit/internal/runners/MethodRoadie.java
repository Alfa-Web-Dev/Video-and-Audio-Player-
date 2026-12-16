package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class MethodRoadie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f99357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RunNotifier f99358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Description f99359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TestMethod f99360d;

    public MethodRoadie(Object r3, TestMethod r4, RunNotifier r5, Description r6) {
        this.f99357a = r3;
        this.f99358b = r5;
        this.f99359c = r6;
        this.f99360d = r4;
    }

    private void c() {
        Iterator r3 = this.f99360d.b().iterator();
    L4:
        if (r3.hasNext() == false) goto L14;
        Method r4 = (Method) r3.next();
        r4.invoke(this.f99357a, null);     // Catch: Throwable -> L8 InvocationTargetException -> L10
    L10:
        e = move-exception;
        a(e.getTargetException());
    L8:
        th = move-exception;
        a(th);
        goto L4
    }

    private void d() {
        Iterator r3 = this.f99360d.c().iterator();     // Catch: Throwable -> L7 InvocationTargetException -> L9 AssumptionViolatedException -> L16
    L4:
        if (r3.hasNext() == false) goto L11;
        ((Method) r3.next()).invoke(this.f99357a, null);     // Catch: Throwable -> L7 InvocationTargetException -> L9 AssumptionViolatedException -> L16
        goto L4
    L11:
        return;
    L9:
        e = move-exception;
        throw e.getTargetException();     // Catch: Throwable -> L7 AssumptionViolatedException -> L16
    L7:
        th = move-exception;
        a(th);
        throw new FailedBefore();
    L17:
        throw new FailedBefore();
    }

    private void h(final long r3) {
        e(new AnonymousClass1(this, r3));
    }

    protected void a(Throwable r4) {
        this.f99358b.e(new Failure(this.f99359c, r4));
    }

    public void b() {
        if (this.f99360d.g() == false) goto L6;
        this.f99358b.h(this.f99359c);
        return;
    L6:
        this.f99358b.i(this.f99359c);
        long r3 = this.f99360d.e();     // Catch: Throwable -> L10
        if (r3 <= 0) goto L12;
        h(r3);     // Catch: Throwable -> L10
    L13:
        this.f99358b.g(this.f99359c);
        return;
    L12:
        f();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        this.f99358b.g(this.f99359c);
        throw th;
    }

    public void e(Runnable r3) {
        d();     // Catch: Throwable -> L5 Exception -> L7 FailedBefore -> L11
        r3.run();     // Catch: Throwable -> L5 Exception -> L7 FailedBefore -> L11
        c();
        return;
    L5:
        th = move-exception;
        c();
        throw th;
    L11:
        c();
        return;
    L8:
        throw new RuntimeException("test should never throw an exception to this level");     // Catch: Throwable -> L5
    }

    public void f() {
        e(new AnonymousClass2(this));
    }

    protected void g() {
        this.f99360d.f(this.f99357a);     // Catch: Throwable -> L6 InvocationTargetException -> L8
        if (this.f99360d.a() == false) goto L23;
        a(new AssertionError("Expected exception: " + this.f99360d.d().getName()));     // Catch: Throwable -> L6 InvocationTargetException -> L8
        return;
    L23:
        return;
    L8:
        e = move-exception;
        Throwable r3 = e.getTargetException();
        if ((r3 instanceof AssumptionViolatedException) == false) goto L15;
        return;
    L15:
        if (this.f99360d.a() == true) goto L18;
        a(r3);
        return;
    L18:
        if (this.f99360d.h(r3) == false) goto L26;
        a(new Exception("Unexpected exception, expected<" + this.f99360d.d().getName() + "> but was<" + r3.getClass().getName() + ">", r3));
        return;
    L26:
        return;
    L6:
        th = move-exception;
        a(th);
    }
}
