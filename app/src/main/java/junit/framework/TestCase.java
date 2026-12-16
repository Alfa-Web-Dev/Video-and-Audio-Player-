package junit.framework;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TestCase extends Assert implements Test {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f86049a;

    public static void c(String r3, Object r4) {
        Assert.c(r3, r4);
    }

    public static void e(String r3) {
        Assert.e(r3);
    }

    @Override // junit.framework.Test
    public void a(TestResult r3) {
        r3.f(this);
    }

    @Override // junit.framework.Test
    public int b() {
        return 1;
    }

    public String g() {
        return this.f86049a;
    }

    public void h() {
        j();
        i();     // Catch: Throwable -> L8
        k();     // Catch: Throwable -> L6
        th = null;
    L10:
        if (th != null) goto L12;
        return;
    L12:
        throw th;
    L6:
        th = th;
    L8:
        th = th;
        k();     // Catch: Throwable -> L13
        goto L10
    }

    protected void i() {
        c("TestCase.fName cannot be null", this.f86049a);
        Method r3 = getClass().getMethod(this.f86049a, null);     // Catch: NoSuchMethodException -> L5
    L7:
        if (Modifier.isPublic(r3.getModifiers()) == true) goto L19;
        e("Method \"" + this.f86049a + "\" should be public");
    L19:
        r3.invoke(this, null);     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L14
        return;
    L11:
        e = move-exception;
        e.fillInStackTrace();
        throw e;
    L14:
        e = move-exception;
        e.fillInStackTrace();
        throw e.getTargetException();
    L5:
        e("Method \"" + this.f86049a + "\" not found");
        r3 = null;
        goto L7
    }

    protected void j() {
    }

    protected void k() {
    }

    public String toString() {
        return g() + "(" + getClass().getName() + ")";
    }
}
