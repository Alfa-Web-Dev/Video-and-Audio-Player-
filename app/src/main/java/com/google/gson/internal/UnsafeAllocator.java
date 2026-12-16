package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public abstract class UnsafeAllocator {
    public static final UnsafeAllocator INSTANCE = null;

    static {
        INSTANCE = create();
    }

    public UnsafeAllocator() {
    }

    static /* synthetic */ void access$000(Class r3) {
        assertInstantiable(r3);
    }

    private static void assertInstantiable(Class<?> r3) {
        String r4 = ConstructorConstructor.checkInstantiable(r3);
        if (r4 != null) goto L6;
        return;
    L6:
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + r4);
    }

    private static UnsafeAllocator create() {
        Class<?> r5 = Class.forName("sun.misc.Unsafe");     // Catch: Exception -> L5
        Field r6 = r5.getDeclaredField("theUnsafe");     // Catch: Exception -> L5
        r6.setAccessible(true);     // Catch: Exception -> L5
        final Object r7 = r6.get(null);     // Catch: Exception -> L5
        final Method r8 = r5.getMethod("allocateInstance", new Class[]{Class.class});     // Catch: Exception -> L5
        return new AnonymousClass1(r8, r7);
    L5:
        Method r9 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", new Class[]{Class.class});     // Catch: Exception -> L7
        r9.setAccessible(true);     // Catch: Exception -> L7
        final int r3 = ((Integer) r9.invoke(null, new Object[]{Object.class})).intValue();     // Catch: Exception -> L7
        final Method r4 = ObjectStreamClass.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Integer.TYPE});     // Catch: Exception -> L7
        r4.setAccessible(true);     // Catch: Exception -> L7
        return new AnonymousClass2(r4, r3);
    L7:
        final Method r10 = ObjectInputStream.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Class.class});     // Catch: Exception -> L9
        r10.setAccessible(true);     // Catch: Exception -> L9
        return new AnonymousClass3(r10);
    L10:
        return new AnonymousClass4();
    }

    public abstract <T> T newInstance(Class<T> r3) throws Exception;
}
