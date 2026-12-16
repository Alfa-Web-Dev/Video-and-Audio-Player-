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
public class ClassRoadie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RunNotifier f99343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TestClass f99344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Description f99345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f99346d;

    public ClassRoadie(RunNotifier r3, TestClass r4, Description r5, Runnable r6) {
        this.f99343a = r3;
        this.f99344b = r4;
        this.f99345c = r5;
        this.f99346d = r6;
    }

    private void b() {
        Iterator r3 = this.f99344b.a().iterator();
    L4:
        if (r3.hasNext() == false) goto L12;
        ((Method) r3.next()).invoke(null, null);     // Catch: Throwable -> L8 InvocationTargetException -> L10
    L10:
        e = move-exception;
        a(e.getTargetException());
    L8:
        th = move-exception;
        a(th);
        goto L4
    }

    private void c() {
        Iterator r3 = this.f99344b.c().iterator();     // Catch: Throwable -> L7 InvocationTargetException -> L9 AssumptionViolatedException -> L16
    L4:
        if (r3.hasNext() == false) goto L11;
        ((Method) r3.next()).invoke(null, null);     // Catch: Throwable -> L7 InvocationTargetException -> L9 AssumptionViolatedException -> L16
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

    protected void a(Throwable r4) {
        this.f99343a.e(new Failure(this.f99345c, r4));
    }

    public void d() {
        c();     // Catch: Throwable -> L5 FailedBefore -> L8
        e();     // Catch: Throwable -> L5 FailedBefore -> L8
        b();
        return;
    L8:
        b();
        return;
    L5:
        th = move-exception;
        b();
        throw th;
    }

    protected void e() {
        this.f99346d.run();
    }
}
