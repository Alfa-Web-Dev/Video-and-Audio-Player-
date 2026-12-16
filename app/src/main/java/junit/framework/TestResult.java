package junit.framework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TestResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected List f86052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List f86053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List f86054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f86055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f86056e;

    public TestResult() {
        this.f86052a = new ArrayList();
        this.f86053b = new ArrayList();
        this.f86054c = new ArrayList();
        this.f86055d = 0;
        this.f86056e = false;
    }

    private synchronized List d() {
        monitor-enter(this);
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L6
        r3.addAll(this.f86054c);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void a(Test r3, Throwable r4) {
        monitor-enter(this);
        this.f86053b.add(new TestFailure(r3, r4));     // Catch: Throwable -> L8
        Iterator r5 = d().iterator();     // Catch: Throwable -> L8
    L5:
        if (r5.hasNext() == false) goto L10;
        ((TestListener) r5.next()).a(r3, r4);     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void b(Test r3, AssertionFailedError r4) {
        monitor-enter(this);
        this.f86052a.add(new TestFailure(r3, r4));     // Catch: Throwable -> L8
        Iterator r5 = d().iterator();     // Catch: Throwable -> L8
    L5:
        if (r5.hasNext() == false) goto L10;
        ((TestListener) r5.next()).b(r3, r4);     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void c(TestListener r3) {
        monitor-enter(this);
        this.f86054c.add(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void e(Test r3) {
        Iterator r4 = d().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((TestListener) r4.next()).c(r3);
        goto L4
    }

    protected void f(final TestCase r3) {
        i(r3);
        g(r3, new AnonymousClass1(this, r3));
        e(r3);
    }

    public void g(Test r3, Protectable r4) {
        r4.a();     // Catch: Throwable -> L4 ThreadDeath -> L6 AssertionFailedError -> L8
        return;
    L6:
        e = move-exception;
        throw e;
    L8:
        e = move-exception;
        b(r3, e);
        return;
    L4:
        th = move-exception;
        a(r3, th);
    }

    public synchronized boolean h() {
        monitor-enter(this);
        boolean r3 = this.f86056e;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public void i(Test r3) {
        int r4 = r3.b();
        monitor-enter(this);
        this.f86055d += r4;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        Iterator r5 = d().iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        ((TestListener) r5.next()).d(r3);
        goto L8
    L10:
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
