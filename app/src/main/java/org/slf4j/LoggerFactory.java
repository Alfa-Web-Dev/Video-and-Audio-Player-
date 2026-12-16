package org.slf4j;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.event.SubstituteLoggingEvent;
import org.slf4j.helpers.NOPLoggerFactory;
import org.slf4j.helpers.SubstituteLogger;
import org.slf4j.helpers.SubstituteLoggerFactory;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticLoggerBinder;

/* JADX INFO: loaded from: classes4.dex */
public final class LoggerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile int f99666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final SubstituteLoggerFactory f99667b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final NOPLoggerFactory f99668c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f99669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f99670e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f99671f;

    static {
        f99667b = new SubstituteLoggerFactory();
        f99668c = new NOPLoggerFactory();
        f99669d = Util.f("slf4j.detectLoggerNameMismatch");
        f99670e = new String[]{"1.6", "1.7"};
        f99671f = "org/slf4j/impl/StaticLoggerBinder.class";
    }

    private static final void a() {
    L27:
        th = move-exception;
        p();
        throw th;
    L9:
        e = move-exception;
        e(e);     // Catch: Throwable -> L27
        throw new IllegalStateException("Unexpected initialization failure", e);     // Catch: Throwable -> L27
    L19:
        e = move-exception;
        if (m(e.getMessage()) == false) goto L25;
        f99666a = 4;     // Catch: Throwable -> L27
        Util.c("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");     // Catch: Throwable -> L27
        Util.c("Defaulting to no-operation (NOP) logger implementation");     // Catch: Throwable -> L27
        Util.c("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");     // Catch: Throwable -> L27
        p();
        return;
    L25:
        e(e);     // Catch: Throwable -> L27
        throw e;     // Catch: Throwable -> L27
    L12:
        e = move-exception;
        String r3 = e.getMessage();     // Catch: Throwable -> L27
        if (r3 != null) goto L16;
    L18:
        throw e;     // Catch: Throwable -> L27
    L16:
        if (r3.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()") == false) goto L18;
        f99666a = 2;     // Catch: Throwable -> L27
        Util.c("slf4j-api 1.6.x (or later) is incompatible with this binding.");     // Catch: Throwable -> L27
        Util.c("Your binding is version 1.5.5 or earlier.");     // Catch: Throwable -> L27
        Util.c("Upgrade your binding to version 1.6.x.");     // Catch: Throwable -> L27
        goto L18
    L3:
        if (l() == true) goto L5;
        Set r4 = f();     // Catch: Exception -> L9 NoSuchMethodError -> L12 NoClassDefFoundError -> L19 Throwable -> L27
        t(r4);     // Catch: Exception -> L9 NoSuchMethodError -> L12 NoClassDefFoundError -> L19 Throwable -> L27
    L6:
        StaticLoggerBinder.getSingleton();     // Catch: Exception -> L9 NoSuchMethodError -> L12 NoClassDefFoundError -> L19 Throwable -> L27
        f99666a = 3;     // Catch: Exception -> L9 NoSuchMethodError -> L12 NoClassDefFoundError -> L19 Throwable -> L27
        s(r4);     // Catch: Exception -> L9 NoSuchMethodError -> L12 NoClassDefFoundError -> L19 Throwable -> L27
        p();
        return;
    L5:
        r4 = null;
        goto L6
    }

    private static void b(SubstituteLoggingEvent r3, int r4) {
        if (r3.a().e() == false) goto L7;
        c(r4);
        return;
    L7:
        if (r3.a().f() == false) goto L9;
        return;
    L9:
        d();
    }

    private static void c(int r3) {
        Util.c("A number (" + r3 + ") of logging calls during the initialization phase have been intercepted and are");
        Util.c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        Util.c("See also http://www.slf4j.org/codes.html#replay");
    }

    private static void d() {
        Util.c("The following set of substitute loggers may have been accessed");
        Util.c("during the initialization phase. Logging calls during this");
        Util.c("phase were not honored. However, subsequent logging calls to these");
        Util.c("loggers will work as normally expected.");
        Util.c("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    static void e(Throwable r3) {
        f99666a = 2;
        Util.d("Failed to instantiate SLF4J LoggerFactory", r3);
    }

    static Set f() {
        LinkedHashSet r3 = new LinkedHashSet();
        ClassLoader r4 = LoggerFactory.class.getClassLoader();     // Catch: IOException -> L6
        if (r4 != null) goto L8;
        Enumeration<URL> r5 = ClassLoader.getSystemResources(f99671f);     // Catch: IOException -> L6
    L9:
        if (r5.hasMoreElements() == false) goto L13;
        r3.add(r5.nextElement());     // Catch: IOException -> L6
        goto L9
    L13:
        return r3;
    L8:
        r5 = r4.getResources(f99671f);     // Catch: IOException -> L6
    L6:
        e = move-exception;
        Util.d("Error getting resources from path", e);
        return r3;
    }

    private static void g() {
        SubstituteLoggerFactory r3 = f99667b;
        monitor-enter(r3);
        r3.e();     // Catch: Throwable -> L8
        Iterator r4 = r3.d().iterator();     // Catch: Throwable -> L8
    L6:
        if (r4.hasNext() == false) goto L10;
        SubstituteLogger r5 = (SubstituteLogger) r4.next();     // Catch: Throwable -> L8
        r5.i(j(r5.getName()));     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static ILoggerFactory h() {
        if (f99666a == 0) goto L5;
    L15:
        int r3 = f99666a;
        if (r3 == 1) goto L32;
        if (r3 == 2) goto L30;
        if (r3 == 3) goto L28;
        if (r3 != 4) goto L26;
        return f99668c;
    L26:
        throw new IllegalStateException("Unreachable code");
    L28:
        return StaticLoggerBinder.getSingleton().getLoggerFactory();
    L30:
        throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
    L32:
        return f99667b;
    L5:
        monitor-enter(LoggerFactory.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f99666a != 0) goto L11;
        f99666a = 1;     // Catch: Throwable -> L9
        o();     // Catch: Throwable -> L9
    L11:
        monitor-exit(LoggerFactory.class);     // Catch: Throwable -> L9
        goto L15
    }

    public static Logger i(Class r3) {
        Logger r4 = j(r3.getName());
        if (f99669d == false) goto L9;
        Class r5 = Util.a();
        if (r5 == null) goto L9;
        if (n(r3, r5) == false) goto L9;
        Util.c(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", new Object[]{r4.getName(), r5.getName()}));
        Util.c("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
    L9:
        return r4;
    }

    public static Logger j(String r3) {
        return h().a(r3);
    }

    private static boolean k(Set r3) {
        if (r3.size() <= 1) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean l() {
        String r3 = Util.g("java.vendor.url");
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.toLowerCase().contains("android");
    }

    private static boolean m(String r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.contains("org/slf4j/impl/StaticLoggerBinder") == false) goto L9;
        return true;
    L9:
        if (r3.contains("org.slf4j.impl.StaticLoggerBinder") == false) goto L11;
        return true;
    L11:
        return false;
    }

    private static boolean n(Class r3, Class r4) {
        return !r4.isAssignableFrom(r3);
    }

    private static final void o() {
        a();
        if (f99666a != 3) goto L6;
        u();
        return;
    }

    private static void p() {
        g();
        q();
        f99667b.b();
    }

    private static void q() {
        LinkedBlockingQueue r3 = f99667b.c();
        int r4 = r3.size();
        ArrayList r5 = new ArrayList(128);
        int r6 = 0;
    L4:
        if (r3.drainTo(r5, 128) == 0) goto L5;
        Iterator r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L13;
        SubstituteLoggingEvent r8 = (SubstituteLoggingEvent) r7.next();
        r(r8);
        int r9 = r6 + 1;
        if (r6 != 0) goto L12;
        b(r8, r4);
    L12:
        r6 = r9;
        goto L8
    L13:
        r5.clear();
        goto L4
    }

    private static void r(SubstituteLoggingEvent r3) {
        if (r3 == null) goto L17;
        SubstituteLogger r4 = r3.a();
        String r5 = r4.getName();
        if (r4.g() == true) goto L16;
        if (r4.f() == false) goto L10;
        return;
    L10:
        if (r4.e() == false) goto L13;
        r4.h(r3);
        return;
    L13:
        Util.c(r5);
        return;
    L16:
        throw new IllegalStateException("Delegate logger cannot be null at this state.");
    }

    private static void s(Set r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (k(r3) == false) goto L8;
        Util.c("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
        return;
    }

    private static void t(Set r3) {
        if (k(r3) == false) goto L11;
        Util.c("Class path contains multiple SLF4J bindings.");
        Iterator r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        Util.c("Found binding in [" + ((URL) r4.next()) + "]");
        goto L6
    L8:
        Util.c("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        return;
    }

    private static final void u() {
        String r3 = StaticLoggerBinder.REQUESTED_API_VERSION;     // Catch: Throwable -> L11 NoSuchFieldError -> L14
        String[] r4 = f99670e;     // Catch: Throwable -> L11 NoSuchFieldError -> L14
        int r5 = r4.length;     // Catch: Throwable -> L11 NoSuchFieldError -> L14
        int r6 = 0;
        boolean r7 = false;
    L3:
        if (r6 >= r5) goto L8;
        if (r3.startsWith(r4[r6]) == false) goto L7;
        r7 = true;
    L7:
        r6 = r6 + 1;     // Catch: Throwable -> L11 NoSuchFieldError -> L14
        goto L3
    L8:
        if (r7 == true) goto L20;
        Util.c("The requested version " + r3 + " by your slf4j binding is not compatible with " + Arrays.asList(f99670e).toString());     // Catch: Throwable -> L11 NoSuchFieldError -> L14
        Util.c("See http://www.slf4j.org/codes.html#version_mismatch for further details.");     // Catch: Throwable -> L11 NoSuchFieldError -> L14
        return;
        goto L21
    L20:
        return;
    L11:
        th = move-exception;
        Util.d("Unexpected problem occured during version sanity check", th);
        return;
    }
}
