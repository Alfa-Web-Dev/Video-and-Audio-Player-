package junit.framework;

import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: loaded from: classes7.dex */
public class TestSuite implements Test {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f86059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Vector f86060b;

    /* JADX INFO: renamed from: junit.framework.TestSuite$1, reason: invalid class name */
    final class AnonymousClass1 extends TestCase {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f86061b;

        @Override // junit.framework.TestCase
        protected void i() {
            TestCase.e(this.f86061b);
        }
    }

    public TestSuite(String r3) {
        this.f86060b = new Vector(10);
        f(r3);
    }

    @Override // junit.framework.Test
    public void a(TestResult r4) {
        Iterator r3 = this.f86060b.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Test r5 = (Test) r3.next();
        if (r4.h() == true) goto L12;
        e(r5, r4);
        goto L4
    L12:
        return;
    }

    @Override // junit.framework.Test
    public int b() {
        Iterator r3 = this.f86060b.iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r4 + ((Test) r3.next()).b();
        goto L4
    L6:
        return r4;
    }

    public void c(Test r3) {
        this.f86060b.add(r3);
    }

    public String d() {
        return this.f86059a;
    }

    public void e(Test r3, TestResult r4) {
        r3.a(r4);
    }

    public void f(String r3) {
        this.f86059a = r3;
    }

    public Test g(int r3) {
        return (Test) this.f86060b.get(r3);
    }

    public int h() {
        return this.f86060b.size();
    }

    public String toString() {
        if (d() == null) goto L7;
        return d();
    L7:
        return super.toString();
    }
}
