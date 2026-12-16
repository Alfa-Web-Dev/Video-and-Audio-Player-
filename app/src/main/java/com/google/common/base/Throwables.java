package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.lang.reflect.Method;
import java.util.AbstractList;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Throwables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f35835a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Method f35836b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Method f35837c = null;

    /* JADX INFO: renamed from: com.google.common.base.Throwables$1, reason: invalid class name */
    class AnonymousClass1 extends AbstractList<StackTraceElement> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f35838a;

        public StackTraceElement d(int r4) {
            Method r3 = Throwables.a();
            java.util.Objects.requireNonNull(r3);
            Object r5 = Throwables.b();
            java.util.Objects.requireNonNull(r5);
            return (StackTraceElement) Throwables.c(r3, r5, new Object[]{this.f35838a, Integer.valueOf(r4)});
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            Method r3 = Throwables.d();
            java.util.Objects.requireNonNull(r3);
            Object r4 = Throwables.b();
            java.util.Objects.requireNonNull(r4);
            return ((Integer) Throwables.c(r3, r4, new Object[]{this.f35838a})).intValue();
        }
    }

    static {
        Object r3 = f();
        f35835a = r3;
        Method r4 = null;
        if (r3 != null) goto L5;
        Method r5 = null;
    L6:
        f35836b = r5;
        if (r3 == null) goto L10;
        r4 = h(r3);
    L10:
        f35837c = r4;
        return;
    L5:
        r5 = e();
        goto L6
    }

    static /* synthetic */ Method a() {
        return f35836b;
    }

    static /* synthetic */ Object b() {
        return f35835a;
    }

    static /* synthetic */ Object c(Method r3, Object r4, Object[] r5) {
        return i(r3, r4, r5);
    }

    static /* synthetic */ Method d() {
        return f35837c;
    }

    private static Method e() {
        return g("getStackTraceElement", new Class[]{Throwable.class, Integer.TYPE});
    }

    private static Object f() {
        return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
    L5:
        e = move-exception;
        throw e;
    L10:
        return null;
    }

    private static Method g(String r3, Class... r4) {
        return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(r3, r4);
    L6:
        e = move-exception;
        throw e;
    L5:
        return null;
    }

    private static Method h(Object r3) {
        Method r4 = g("getStackTraceDepth", new Class[]{Throwable.class});     // Catch: Throwable -> L8
        if (r4 != null) goto L6;
        return null;
    L6:
        r4.invoke(r3, new Object[]{new Throwable()});     // Catch: Throwable -> L8
        return r4;
    L8:
        return null;
    }

    private static Object i(Method r3, Object r4, Object... r5) {
        return r3.invoke(r4, r5);
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    L4:
        e = move-exception;
        throw j(e.getCause());
    }

    public static RuntimeException j(Throwable r3) {
        o(r3);
        throw new RuntimeException(r3);
    }

    public static void k(Throwable r3, Class r4) {
        if (r3 == null) goto L5;
        n(r3, r4);
        return;
    }

    public static void l(Throwable r3) {
        if (r3 == null) goto L5;
        o(r3);
        return;
    }

    public static void m(Throwable r3, Class r4) {
        k(r3, r4);
        l(r3);
    }

    public static void n(Throwable r3, Class r4) {
        Preconditions.t(r3);
        if (r4.isInstance(r3) == true) goto L6;
        return;
    L6:
        throw ((Throwable) r4.cast(r3));
    }

    public static void o(Throwable r3) {
        Preconditions.t(r3);
        if ((r3 instanceof RuntimeException) == true) goto L10;
        if ((r3 instanceof Error) == true) goto L8;
        return;
    L8:
        throw ((Error) r3);
    L10:
        throw ((RuntimeException) r3);
    }
}
