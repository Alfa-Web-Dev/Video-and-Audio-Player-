package junit.extensions;

import junit.framework.Assert;
import junit.framework.Test;
import junit.framework.TestResult;

/* JADX INFO: loaded from: classes7.dex */
public class TestDecorator extends Assert implements Test {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Test f86032a;

    public void a(TestResult r3) {
        g(r3);
    }

    public int b() {
        return this.f86032a.b();
    }

    public void g(TestResult r3) {
        this.f86032a.a(r3);
    }

    public Test h() {
        return this.f86032a;
    }

    public String toString() {
        return this.f86032a.toString();
    }
}
