package org.junit.internal.runners;

import java.lang.reflect.Method;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class TestMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f99366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TestClass f99367b;

    public TestMethod(Method r3, TestClass r4) {
        this.f99366a = r3;
        this.f99367b = r4;
    }

    boolean a() {
        if (d() == null) goto L6;
        return true;
    L6:
        return false;
    }

    List b() {
        return this.f99367b.b(After.class);
    }

    List c() {
        return this.f99367b.b(Before.class);
    }

    protected Class d() {
        Test r3 = (Test) this.f99366a.getAnnotation(Test.class);
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.expected() != Test.None.class) goto L8;
        return null;
    L8:
        return r3.expected();
    }

    public long e() {
        Test r3 = (Test) this.f99366a.getAnnotation(Test.class);
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.timeout();
    }

    public void f(Object r3) {
        this.f99366a.invoke(r3, null);
    }

    public boolean g() {
        if (this.f99366a.getAnnotation(Ignore.class) == null) goto L6;
        return true;
    L6:
        return false;
    }

    boolean h(Throwable r3) {
        return !d().isAssignableFrom(r3.getClass());
    }
}
