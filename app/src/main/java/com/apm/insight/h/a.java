package com.apm.insight.h;

import android.util.Log;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class<?>, Class<?>> f24033a = null;

    /* JADX INFO: renamed from: com.apm.insight.h.a$a, reason: collision with other inner class name */
    public static class C0021a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<? extends T> f24034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f24035b;
    }

    static {
        HashMap r3 = new HashMap();
        f24033a = r3;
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

    public static <T> T a(String r15, String r16, Object... r17) {
        Class<?> r3 = Class.forName(r15);     // Catch: Exception -> L10
        Class<?>[] r4 = new Class[4];     // Catch: Exception -> L10
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r6 >= 4) goto L16;
        Object r7 = r17[r6];     // Catch: Exception -> L10
        if (r7 != null) goto L8;
    L12:
        if (r7 != null) goto L14;
        Class<?> r8 = null;
    L15:
        r4[r6] = r8;     // Catch: Exception -> L10
        r6 = r6 + 1;     // Catch: Exception -> L10
        goto L4
    L14:
        r8 = r7.getClass();     // Catch: Exception -> L10
        goto L15
    L8:
        if ((r7 instanceof C0021a) == false) goto L12;
        r8 = ((C0021a) r7).f24034a;     // Catch: Exception -> L10
    L16:
        Method[] r9 = r3.getDeclaredMethods();     // Catch: Exception -> L10
        int r10 = r9.length;     // Catch: Exception -> L10
        int r11 = 0;
    L17:
        if (r11 >= r10) goto L38;
        Method r12 = r9[r11];     // Catch: Exception -> L10
        if (r12.getName().equals(r16) == false) goto L37;
        Class<?>[] r13 = r12.getParameterTypes();     // Catch: Exception -> L10
        if (r13 == null) goto L37;
        if (r13.length != 4) goto L37;
        int r14 = 0;
    L28:
        if (r14 >= r13.length) goto L39;
        if (r13[r14].isAssignableFrom(r4[r14]) == true) goto L36;
        Map<Class<?>, Class<?>> r18 = f24033a;     // Catch: Exception -> L10
        if (r18.containsKey(r13[r14]) == false) goto L37;
        if (r18.get(r13[r14]).equals(r18.get(r4[r14])) == false) goto L37;
    L36:
        r14 = r14 + 1;     // Catch: Exception -> L10
    L39:
        if (r12 != null) goto L45;
        if (r3.getSuperclass() == null) goto L44;
        r3 = r3.getSuperclass();     // Catch: Exception -> L10
        goto L16
    L44:
        throw new NoSuchMethodException();     // Catch: Exception -> L10
    L45:
        r12.setAccessible(true);     // Catch: Exception -> L10
        Object[] r19 = new Object[4];     // Catch: Exception -> L10
    L46:
        if (r5 >= 4) goto L55;
        Object r20 = r17[r5];     // Catch: Exception -> L10
        if (r20 != null) goto L50;
    L52:
        r19[r5] = r20;     // Catch: Exception -> L10
    L53:
        r5 = r5 + 1;     // Catch: Exception -> L10
        goto L46
    L50:
        if ((r20 instanceof C0021a) == false) goto L52;
        r19[r5] = ((C0021a) r20).f24035b;     // Catch: Exception -> L10
        goto L53
    L55:
        return (T) r12.invoke(null, r19);
    L37:
        r11 = r11 + 1;     // Catch: Exception -> L10
        goto L17
    L38:
        r12 = null;
    L10:
        e = move-exception;
        Log.w("JavaCalls", "Meet exception when call Method '" + r16 + "' in " + r15, e);
        return null;
    }
}
