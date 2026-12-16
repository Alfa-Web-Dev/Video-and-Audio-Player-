package junit.extensions;

import junit.framework.Test;
import junit.framework.TestResult;
import junit.framework.TestSuite;

/* JADX INFO: loaded from: classes7.dex */
public class ActiveTestSuite extends TestSuite {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f86027c;

    @Override // junit.framework.TestSuite, junit.framework.Test
    public void a(TestResult r3) {
        this.f86027c = 0;
        super.a(r3);
        j();
    }

    @Override // junit.framework.TestSuite
    public void e(final Test r3, final TestResult r4) {
        new AnonymousClass1(this, r3, r4).start();
    }

    public synchronized void i() {
        monitor-enter(this);
        this.f86027c++;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void j() {
        monitor-enter(this);
    L17:
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f86027c >= h()) goto L11;
        wait();     // Catch: Throwable -> L7 InterruptedException -> L9
    L10:
        return;
    L11:
        monitor-exit(this);
    }
}
