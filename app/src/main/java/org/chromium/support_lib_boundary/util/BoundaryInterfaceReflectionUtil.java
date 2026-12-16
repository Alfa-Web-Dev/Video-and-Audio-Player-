package org.chromium.support_lib_boundary.util;

import android.os.Build;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;
import org.jaudiotagger.tag.reference.Languages;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public class BoundaryInterfaceReflectionUtil {

    private static class InvocationHandlerWithDelegateGetter implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f98699a;

        public InvocationHandlerWithDelegateGetter(Object r3) {
            this.f98699a = r3;
        }

        public Object a() {
            return this.f98699a;
        }

        public boolean equals(Object r3) {
            if (r3 != null) goto L6;
            return false;
        L6:
            if ((r3 instanceof InvocationHandlerWithDelegateGetter) == false) goto L10;
            return this.f98699a.equals(((InvocationHandlerWithDelegateGetter) r3).f98699a);
        L10:
            return this.f98699a.equals(r3);
        }

        public int hashCode() {
            return this.f98699a.hashCode();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object r3, Method r4, Object[] r5) {
            return BoundaryInterfaceReflectionUtil.d(r4, this.f98699a.getClass().getClassLoader()).invoke(this.f98699a, r5);
        L7:
            e = move-exception;
            throw e.getTargetException();
        L5:
            e = move-exception;
            throw new RuntimeException("Reflection failed for method " + r4, e);
        }
    }

    static {
    }

    public static Object a(Class r3, InvocationHandler r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        return r3.cast(Proxy.newProxyInstance(BoundaryInterfaceReflectionUtil.class.getClassLoader(), new Class[]{r3}, r4));
    }

    public static boolean b(Collection r3, String r4) {
        if (r3.contains(r4) == false) goto L5;
        return true;
    L5:
        if (f() == true) goto L7;
        return false;
    L7:
        if (r3.contains(r4 + ":dev") == true) goto L14;
        return false;
    L14:
        return true;
    }

    public static InvocationHandler c(Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new InvocationHandlerWithDelegateGetter(r3);
    }

    public static Method d(Method r3, ClassLoader r4) {
        Class<?> r5 = Class.forName(r3.getDeclaringClass().getName(), true, r4);
        Class<?>[] r6 = r3.getParameterTypes();
        return r5.getDeclaredMethod(r3.getName(), r6);
    }

    public static Object e(InvocationHandler r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return ((InvocationHandlerWithDelegateGetter) r3).a();
    }

    private static boolean f() {
        String r3 = Build.TYPE;
        if (Languages.DEFAULT_ID.equals(r3) == false) goto L5;
        return true;
    L5:
        if ("userdebug".equals(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }
}
