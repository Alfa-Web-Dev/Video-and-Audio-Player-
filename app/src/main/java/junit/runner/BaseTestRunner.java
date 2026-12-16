package junit.runner;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import junit.framework.AssertionFailedError;
import junit.framework.Test;
import junit.framework.TestListener;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseTestRunner implements TestListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Properties f86062a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static int f86063b = 500;

    static {
        f86063b = e("maxmessage", 500);
    }

    public static int e(String r3, int r4) {
        String r5 = f(r3);
        if (r5 != null) goto L8;
        return r4;
    L8:
        return Integer.parseInt(r5);
    L7:
        return r4;
    }

    public static String f(String r3) {
        return g().getProperty(r3);
    }

    protected static Properties g() {
        if (f86062a != null) goto L6;
        Properties r3 = new Properties();
        f86062a = r3;
        r3.put("loading", "true");
        f86062a.put("filterstack", "true");
        i();
    L6:
        return f86062a;
    }

    private static File h() {
        return new File(System.getProperty("user.home"), "junit.properties");
    }

    private static void i() {
        FileInputStream r3 = null;
        FileInputStream r4 = new FileInputStream(h());     // Catch: Throwable -> L11 SecurityException -> L24 IOException -> L25
        j(new Properties(g()));     // Catch: Throwable -> L7 SecurityException -> L9 IOException -> L10
        g().load(r4);     // Catch: Throwable -> L7 SecurityException -> L9 IOException -> L10
        r4.close();     // Catch: IOException -> L22
        return;
    L10:
        r3 = r4;
    L9:
        r3 = r4;
    L7:
        Throwable th = th;
    L13:
        if (r4 != null) goto L27;
    L15:
        throw th;
    L27:
        r4.close();     // Catch: IOException -> L23
        goto L15
    L11:
        th = move-exception;
        r4 = null;
        th = th;
        goto L13
    L34:
        return;
    L19:
        if (r3 == null) goto L32;
    L17:
        r3.close();     // Catch: IOException -> L22
        return;
    L32:
        return;
    L16:
        if (r3 != null) goto L17;
    }

    protected static void j(Properties r3) {
        f86062a = r3;
    }

    @Override // junit.framework.TestListener
    public synchronized void a(Test r3, Throwable r4) {
        monitor-enter(this);
        l(1, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // junit.framework.TestListener
    public synchronized void b(Test r3, AssertionFailedError r4) {
        monitor-enter(this);
        l(2, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // junit.framework.TestListener
    public synchronized void c(Test r3) {
        monitor-enter(this);
        k(r3.toString());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // junit.framework.TestListener
    public synchronized void d(Test r3) {
        monitor-enter(this);
        m(r3.toString());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public abstract void k(String r3);

    public abstract void l(int r3, Test r4, Throwable r5);

    public abstract void m(String r3);
}
