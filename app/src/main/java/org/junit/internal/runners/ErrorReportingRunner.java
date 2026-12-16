package org.junit.internal.runners;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;

/* JADX INFO: loaded from: classes7.dex */
public class ErrorReportingRunner extends Runner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f99347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f99348b;

    private Description a() {
        return Description.k(this.f99348b, "initializationError", new Annotation[0]);
    }

    private void b(Throwable r3, RunNotifier r4) {
        Description r5 = a();
        r4.i(r5);
        r4.e(new Failure(r5, r3));
        r4.g(r5);
    }

    @Override // org.junit.runner.Runner, org.junit.runner.Describable
    public Description getDescription() {
        Description r3 = Description.h(this.f99348b, new Annotation[0]);
        Iterator r4 = this.f99347a.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Throwable r5 = (Throwable) r4.next();
        r3.a(a());
        goto L4
    L6:
        return r3;
    }

    @Override // org.junit.runner.Runner
    public void run(RunNotifier r3) {
        Iterator r4 = this.f99347a.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        b((Throwable) r4.next(), r3);
        goto L4
    }
}
