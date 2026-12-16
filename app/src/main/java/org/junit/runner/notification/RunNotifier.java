package org.junit.runner.notification;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.junit.runner.Description;
import org.junit.runner.Result;

/* JADX INFO: loaded from: classes4.dex */
public class RunNotifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f99468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f99469b;

    /* JADX INFO: renamed from: org.junit.runner.notification.RunNotifier$1, reason: invalid class name */
    class AnonymousClass1 extends SafeNotifier {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Description f99470c;

        @Override // org.junit.runner.notification.RunNotifier.SafeNotifier
        protected void a(RunListener r3) {
            r3.f(this.f99470c);
        }
    }

    /* JADX INFO: renamed from: org.junit.runner.notification.RunNotifier$2, reason: invalid class name */
    class AnonymousClass2 extends SafeNotifier {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Result f99471c;

        @Override // org.junit.runner.notification.RunNotifier.SafeNotifier
        protected void a(RunListener r3) {
            r3.e(this.f99471c);
        }
    }

    private abstract class SafeNotifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f99486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RunNotifier f99487b;

        SafeNotifier(RunNotifier r3) {
            this(r3, RunNotifier.a(r3));
        }

        protected abstract void a(RunListener r3);

        void b() {
            int r3 = this.f99486a.size();
            ArrayList r4 = new ArrayList(r3);
            ArrayList r5 = new ArrayList(r3);
            Iterator r6 = this.f99486a.iterator();
        L4:
            if (r6.hasNext() == false) goto L10;
            RunListener r7 = (RunListener) r6.next();
            a(r7);     // Catch: Exception -> L8
            r4.add(r7);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            r5.add(new Failure(Description.f99439h, e));
            goto L4
        L10:
            RunNotifier.b(this.f99487b, r4, r5);
        }

        SafeNotifier(RunNotifier r3, List r4) {
            this.f99487b = r3;
            this.f99486a = r4;
        }
    }

    public RunNotifier() {
        this.f99468a = new CopyOnWriteArrayList();
        this.f99469b = false;
    }

    static /* synthetic */ List a(RunNotifier r3) {
        return r3.f99468a;
    }

    static /* synthetic */ void b(RunNotifier r3, List r4, List r5) {
        r3.f(r4, r5);
    }

    private void f(final List r3, final List r4) {
        if (r4.isEmpty() == true) goto L6;
        new AnonymousClass6(this, r3, r4).b();
        return;
    }

    public void c(RunListener r3) {
        if (r3 == null) goto L6;
        this.f99468a.add(l(r3));
        return;
    L6:
        throw new NullPointerException("Cannot add a null listener");
    }

    public void d(final Failure r3) {
        new AnonymousClass7(this, r3).b();
    }

    public void e(Failure r3) {
        f(this.f99468a, Arrays.asList(new Failure[]{r3}));
    }

    public void g(final Description r3) {
        new AnonymousClass9(this, r3).b();
    }

    public void h(final Description r3) {
        new AnonymousClass8(this, r3).b();
    }

    public void i(final Description r3) {
        if (this.f99469b == true) goto L7;
        new AnonymousClass5(this, r3).b();
        return;
    L7:
        throw new StoppedByUserException();
    }

    public void j(final Description r3) {
        new AnonymousClass4(this, r3).b();
    }

    public void k(final Description r3) {
        new AnonymousClass3(this, r3).b();
    }

    RunListener l(RunListener r3) {
        if (r3.getClass().isAnnotationPresent(RunListener.ThreadSafe.class) == false) goto L6;
        return r3;
    L6:
        return new SynchronizedRunListener(r3, this);
    }
}
