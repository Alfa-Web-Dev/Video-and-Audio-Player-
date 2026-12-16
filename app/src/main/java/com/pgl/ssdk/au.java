package com.pgl.ssdk;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f58668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f58669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f58670c;

    static {
        f58668a = Class.class.getDeclaredMethod("forName", new Class[]{String.class});     // Catch: Throwable -> L9
        f58669b = Class.class.getDeclaredMethod("getDeclaredMethod", new Class[]{String.class, Class[].class});     // Catch: Throwable -> L9 Throwable -> L9
        f58670c = Class.class.getDeclaredMethod("getDeclaredField", new Class[]{String.class});     // Catch: Throwable -> L9 Throwable -> L9
        return;
    }

    public static Object a(Object r3, Class r4, String r5, Object r6) {
        Field r7 = a(r4, r5);     // Catch: Throwable -> L8
        if (r7 == null) goto L7;
        r7.setAccessible(true);     // Catch: Throwable -> L8
        return r7.get(r3);
    L7:
        return r6;
    }

    public static Object a(Object r3, Class r4, String r5, Class[] r6, Object... r7) {
        Method r8 = a(r4, r5, r6);     // Catch: Throwable -> L8
        if (r8 == null) goto L6;
        return r8.invoke(r3, r7);
    L6:
        return null;
    L11:
        return null;
    }

    public static Field a(Class r3, String r4) {
        if (a() == false) goto L15;
        Field r5 = (Field) f58670c.invoke(r3, new Object[]{r4});     // Catch: Throwable -> L10
        r5.setAccessible(true);     // Catch: Throwable -> L8
        return r5;
    L9:
        return r5;
    L16:
        return null;
    L15:
        return null;
    }

    public static Method a(Class r3, String r4, Class[] r5) {
        if (a() == false) goto L15;
        Method r6 = (Method) f58669b.invoke(r3, new Object[]{r4, r5});     // Catch: Throwable -> L10
        r6.setAccessible(true);     // Catch: Throwable -> L8
        return r6;
    L9:
        return r6;
    L16:
        return null;
    L15:
        return null;
    }

    private static boolean a() {
        if (f58668a != null) goto L5;
        return false;
    L5:
        if (f58669b != null) goto L7;
        return false;
    L7:
        if (f58670c == null) goto L14;
        return true;
    L14:
        return false;
    }
}
