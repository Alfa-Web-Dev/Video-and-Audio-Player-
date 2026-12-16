package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbk {
    public static zzbi a(Object r3, String r4, Class r5) {
        return new zzbi(r3, h(r3, r4), r5);
    }

    public static zzbj b(Object r3, String r4, Class r5) {
        return new zzbj(r3, h(r3, r4), r5);
    }

    public static Object c(Class r3) {
        Constructor r4 = r3.getDeclaredConstructor(null);     // Catch: Exception -> L6
        if (r4.isAccessible() == true) goto L8;
        r4.setAccessible(true);     // Catch: Exception -> L6
    L8:
        return r4.newInstance(null);
    L6:
        e = move-exception;
        throw new zzbl(String.format("Failed to invoke default constructor on class %s", new Object[]{r3.getName()}), e);
    }

    public static Object d(Object r3, String r4, Class r5, Class r6, Object r7) {
        Class<?> r8 = r3.getClass();
        return r5.cast(i(r8, r4, new Class[]{r6}).invoke(r3, new Object[]{r7}));
    L5:
        e = move-exception;
        throw new zzbl(String.format("Failed to invoke method %s on an object of type %s", new Object[]{r4, r3.getClass()}), e);
    }

    public static Object e(Object r3, String r4, Class r5, Class r6, Object r7, Class r8, Object r9, Class r10, Object r11) {
        Class[] r12 = {r6, r8, r10};
        return r5.cast(i(r3.getClass(), r4, r12).invoke(r3, new Object[]{r7, r9, r11}));
    L5:
        e = move-exception;
        throw new zzbl(String.format("Failed to invoke method %s on an object of type %s", new Object[]{r4, r3.getClass()}), e);
    }

    public static Object f(Class r3, String r4, Class r5, Class r6, Object r7) {
        return r5.cast(i(r3, "isDexOptNeeded", new Class[]{r6}).invoke(null, new Object[]{r7}));
    L5:
        e = move-exception;
        throw new zzbl(String.format("Failed to invoke static method %s on type %s", new Object[]{"isDexOptNeeded", r3}), e);
    }

    public static Object g(Class r3, String r4, Class r5, Class r6, Object r7, Class r8, Object r9) {
        return r5.cast(i(r3, "optimizedPathFor", new Class[]{r6, r8}).invoke(null, new Object[]{r7, r9}));
    L5:
        e = move-exception;
        throw new zzbl(String.format("Failed to invoke static method %s on type %s", new Object[]{"optimizedPathFor", r3}), e);
    }

    private static Field h(Object r3, String r4) {
        Class<?> r5 = r3.getClass();
    L3:
        if (r5 == null) goto L10;
        Field r6 = r5.getDeclaredField(r4);     // Catch: NoSuchFieldException -> L8
        if (r6.isAccessible() == true) goto L7;
        r6.setAccessible(true);     // Catch: NoSuchFieldException -> L8
    L7:
        return r6;
    L8:
        r5 = r5.getSuperclass();
        goto L3
    L10:
        throw new zzbl(String.format("Failed to find a field named %s on an object of instance %s", new Object[]{r4, r3.getClass().getName()}));
    }

    private static Method i(Class r3, String r4, Class... r5) {
        Class r6 = r3;
    L3:
        if (r6 == null) goto L10;
        Method r7 = r6.getDeclaredMethod(r4, r5);     // Catch: NoSuchMethodException -> L8
        if (r7.isAccessible() == true) goto L7;
        r7.setAccessible(true);     // Catch: NoSuchMethodException -> L8
    L7:
        return r7;
    L8:
        r6 = r6.getSuperclass();
        goto L3
    L10:
        throw new zzbl(String.format("Could not find a method named %s with parameters %s in type %s", new Object[]{r4, Arrays.asList(r5), r3}));
    }
}
