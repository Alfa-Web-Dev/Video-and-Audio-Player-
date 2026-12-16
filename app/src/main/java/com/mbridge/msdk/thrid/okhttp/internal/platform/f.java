package com.mbridge.msdk.thrid.okhttp.internal.platform;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
class f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f56700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class[] f56702c;

    f(Class<?> r3, String r4, Class... r5) {
        this.f56700a = r3;
        this.f56701b = r4;
        this.f56702c = r5;
    }

    public boolean a(T r3) {
        if (a(r3.getClass()) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public Object b(T r3, Object... r4) throws InvocationTargetException {
        Method r5 = a(r3.getClass());
        if (r5 != null) goto L8;
        return null;
    L8:
        return r5.invoke(r3, r4);
    L7:
        return null;
    }

    public Object c(T r3, Object... r4) {
        return b(r3, r4);
    L4:
        e = move-exception;
        Throwable r5 = e.getTargetException();
        if ((r5 instanceof RuntimeException) == true) goto L8;
        AssertionError r6 = new AssertionError("Unexpected exception");
        r6.initCause(r5);
        throw r6;
    L8:
        throw ((RuntimeException) r5);
    }

    public Object d(T r3, Object... r4) {
        return a(r3, r4);
    L4:
        e = move-exception;
        Throwable r5 = e.getTargetException();
        if ((r5 instanceof RuntimeException) == true) goto L8;
        AssertionError r6 = new AssertionError("Unexpected exception");
        r6.initCause(r5);
        throw r6;
    L8:
        throw ((RuntimeException) r5);
    }

    public Object a(T r4, Object... r5) throws InvocationTargetException {
        Method r3 = a(r4.getClass());
        if (r3 == null) goto L10;
        return r3.invoke(r4, r5);
    L6:
        e = move-exception;
        AssertionError r6 = new AssertionError("Unexpectedly could not call: " + r3);
        r6.initCause(e);
        throw r6;
    L10:
        throw new AssertionError("Method " + this.f56701b + " not supported for object " + r4);
    }

    private Method a(Class<?> r4) {
        String r3 = this.f56701b;
        if (r3 == null) goto L12;
        Method r5 = a(r4, r3, this.f56702c);
        if (r5 == null) goto L11;
        Class<?> r6 = this.f56700a;
        if (r6 == null) goto L11;
        if (r6.isAssignableFrom(r5.getReturnType()) == true) goto L11;
        return null;
    L11:
        return r5;
    L12:
        return null;
    }

    private static Method a(Class<?> r3, String r4, Class[] r5) {
        Method r6 = r3.getMethod(r4, r5);     // Catch: NoSuchMethodException -> L11
        if ((r6.getModifiers() & 1) != 0) goto L8;
        return null;
    L8:
        return r6;
    L10:
        return r6;
    L16:
        return null;
    }
}
