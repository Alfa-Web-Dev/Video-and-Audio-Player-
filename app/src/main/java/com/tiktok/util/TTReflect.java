package com.tiktok.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public final class TTReflect {
    private Class<?> mClass;
    private Field mField;
    private Method mMethod;

    private TTReflect() {
    }

    public static Object callMethod(Method r3, Object r4, Object... r5) {
        return r3.invoke(r4, r5);
    L4:
        return null;
    }

    public static Method getMethod(Class<?> r3, String r4, Class<?>... r5) {
        return r3.getMethod(r4, r5);
    L4:
        return null;
    }

    public static TTReflect on(String r3) {
        TTReflect r4 = new TTReflect();
        r4.mClass = Class.forName(r3);     // Catch: Throwable -> L5
    L4:
        return r4;
    }

    public Object call(Object r3, Object... r4) {
        this.mMethod.setAccessible(true);     // Catch: Throwable -> L4
        return this.mMethod.invoke(r3, r4);
    L4:
        return null;
    }

    public TTReflect findField(String r3) {
        this.mField = this.mClass.getDeclaredField(r3);     // Catch: Throwable -> L4
    L3:
        return this;
    }

    public TTReflect findMethod(String r3, Class<?>... r4) {
        this.mMethod = this.mClass.getDeclaredMethod(r3, r4);     // Catch: Throwable -> L4
    L3:
        return this;
    }

    public Object getValue(Object r3) {
        this.mField.setAccessible(true);     // Catch: Throwable -> L4
        return this.mField.get(r3);
    L4:
        return null;
    }

    public static Method getMethod(String r3, String r4, Class<?>... r5) {
        return getMethod(Class.forName(r3), r4, r5);
    L4:
        return null;
    }

    public static TTReflect on(Class<?> r3) {
        TTReflect r4 = new TTReflect();
        r4.mClass = r3;
        return r4;
    }
}
