package com.pgl.ssdk;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class<?>, Class<?>> f58665a = null;

    public static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<? extends T> f58666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f58667b;
    }

    static {
        HashMap r3 = new HashMap();
        f58665a = r3;
        Class r4 = Boolean.TYPE;
        r3.put(Boolean.class, r4);
        Class r5 = Byte.TYPE;
        r3.put(Byte.class, r5);
        Class r6 = Character.TYPE;
        r3.put(Character.class, r6);
        Class r7 = Short.TYPE;
        r3.put(Short.class, r7);
        Class r8 = Integer.TYPE;
        r3.put(Integer.class, r8);
        Class r9 = Float.TYPE;
        r3.put(Float.class, r9);
        Class r10 = Long.TYPE;
        r3.put(Long.class, r10);
        Class r11 = Double.TYPE;
        r3.put(Double.class, r11);
        r3.put(r4, r4);
        r3.put(r5, r5);
        r3.put(r6, r6);
        r3.put(r7, r7);
        r3.put(r8, r8);
        r3.put(r9, r9);
        r3.put(r10, r10);
        r3.put(r11, r11);
    }

    private static Method a(Class<?> r3, String r4, Class... r5) {
        Method r6 = a(r3.getDeclaredMethods(), r4, r5);
        if (r6 == null) goto L5;
        r6.setAccessible(true);
        return r6;
    L5:
        if (r3.getSuperclass() == null) goto L9;
        return a(r3.getSuperclass(), r4, r5);
    L9:
        throw new NoSuchMethodException();
    }

    private static Object[] b(Object... r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.length <= 0) goto L21;
        Object[] r3 = new Object[r4.length];
        int r5 = 0;
    L7:
        if (r5 >= r4.length) goto L15;
        Object r6 = r4[r5];
        if (r6 != null) goto L11;
    L13:
        r3[r5] = r6;
    L14:
        r5 = r5 + 1;
        goto L7
    L11:
        if ((r6 instanceof a) == false) goto L13;
        r3[r5] = ((a) r6).f58667b;
        goto L14
    L15:
        return r3;
    L21:
        return null;
    }

    private static Method a(Method[] r4, String r5, Class<?>[] r6) {
        if (r5 == null) goto L14;
        int r3 = r4.length;
        int r7 = 0;
    L4:
        if (r7 >= r3) goto L11;
        Method r8 = r4[r7];
        if (r8.getName().equals(r5) == false) goto L10;
        if (a(r8.getParameterTypes(), r6) == false) goto L10;
        return r8;
    L10:
        r7 = r7 + 1;
        goto L4
    L11:
        return null;
    L14:
        throw new NullPointerException("Method name must not be null.");
    }

    public static void a(Class<?> r3, String r4, Object... r5) {
        a(r3, r4, a(r5)).invoke(null, b(r5));
    }

    public static void a(String r3, String r4, Object... r5) {
        a(Class.forName(r3), r4, r5);     // Catch: Exception -> L4
        return;
    }

    private static boolean a(Class<?>[] r6, Class<?>[] r7) {
        if (r6 != null) goto L9;
        if (r7 != null) goto L6;
    L8:
        return true;
    L6:
        if (r7.length == 0) goto L8;
        return false;
    L9:
        if (r7 != null) goto L15;
        if (r6.length != 0) goto L13;
        return true;
    L13:
        return false;
    L15:
        if (r6.length == r7.length) goto L17;
        return false;
    L17:
        int r3 = 0;
    L19:
        if (r3 >= r6.length) goto L28;
        if (r6[r3].isAssignableFrom(r7[r3]) == true) goto L27;
        Map<Class<?>, Class<?>> r4 = f58665a;
        if (r4.containsKey(r6[r3]) == false) goto L26;
        if (r4.get(r6[r3]).equals(r4.get(r7[r3])) == true) goto L27;
    L26:
        return false;
    L27:
        r3 = r3 + 1;
        goto L19
    L28:
        return true;
    }

    private static Class<?>[] a(Object... r5) {
        if (r5 != null) goto L5;
    L20:
        return null;
    L5:
        if (r5.length <= 0) goto L20;
        Class<?>[] r3 = new Class[r5.length];
        int r4 = 0;
    L8:
        if (r4 >= r5.length) goto L19;
        Object r6 = r5[r4];
        if (r6 != null) goto L12;
    L14:
        if (r6 != null) goto L16;
        Class<?> r7 = null;
    L17:
        r3[r4] = r7;
    L18:
        r4 = r4 + 1;
        goto L8
    L16:
        r7 = r6.getClass();
        goto L17
    L12:
        if ((r6 instanceof a) == false) goto L14;
        r3[r4] = ((a) r6).f58666a;
        goto L18
    L19:
        return r3;
    }
}
