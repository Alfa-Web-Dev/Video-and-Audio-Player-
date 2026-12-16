package org.junit.internal.runners.model;

import java.util.Iterator;
import org.junit.internal.AssumptionViolatedException;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;

/* JADX INFO: loaded from: classes7.dex */
public class EachTestNotifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RunNotifier f99368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Description f99369b;

    public EachTestNotifier(RunNotifier r3, Description r4) {
        this.f99368a = r3;
        this.f99369b = r4;
    }

    private void c(org.junit.runners.model.MultipleFailureException r3) {
        Iterator r4 = r3.d().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        b((Throwable) r4.next());
        goto L4
    }

    public void a(AssumptionViolatedException r4) {
        this.f99368a.d(new Failure(this.f99369b, r4));
    }

    public void b(Throwable r4) {
        if ((r4 instanceof org.junit.runners.model.MultipleFailureException) == false) goto L6;
        c((org.junit.runners.model.MultipleFailureException) r4);
        return;
    L6:
        this.f99368a.e(new Failure(this.f99369b, r4));
    }

    public void d() {
        this.f99368a.g(this.f99369b);
    }

    public void e() {
        this.f99368a.i(this.f99369b);
    }

    public void f() {
        this.f99368a.j(this.f99369b);
    }

    public void g() {
        this.f99368a.k(this.f99369b);
    }
}
