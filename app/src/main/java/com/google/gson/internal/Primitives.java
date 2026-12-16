package com.google.gson.internal;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public final class Primitives {
    private Primitives() {
    }

    public static boolean isPrimitive(Type r3) {
        if ((r3 instanceof Class) == true) goto L5;
        return false;
    L5:
        if (((Class) r3).isPrimitive() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean isWrapperType(Type r3) {
        if (r3 != Integer.class) goto L5;
        return true;
    L5:
        if (r3 != Float.class) goto L7;
        return true;
    L7:
        if (r3 != Byte.class) goto L9;
        return true;
    L9:
        if (r3 != Double.class) goto L11;
        return true;
    L11:
        if (r3 != Long.class) goto L13;
        return true;
    L13:
        if (r3 != Character.class) goto L15;
        return true;
    L15:
        if (r3 != Boolean.class) goto L17;
        return true;
    L17:
        if (r3 != Short.class) goto L19;
        return true;
    L19:
        if (r3 == Void.class) goto L32;
        return false;
    L32:
        return true;
    }

    public static <T> Class<T> unwrap(Class<T> r3) {
        if (r3 != Integer.class) goto L7;
        return Integer.TYPE;
    L7:
        if (r3 != Float.class) goto L11;
        return Float.TYPE;
    L11:
        if (r3 != Byte.class) goto L15;
        return Byte.TYPE;
    L15:
        if (r3 != Double.class) goto L19;
        return Double.TYPE;
    L19:
        if (r3 != Long.class) goto L23;
        return Long.TYPE;
    L23:
        if (r3 != Character.class) goto L27;
        return Character.TYPE;
    L27:
        if (r3 != Boolean.class) goto L31;
        return Boolean.TYPE;
    L31:
        if (r3 != Short.class) goto L35;
        return Short.TYPE;
    L35:
        if (r3 == Void.class) goto L37;
        return r3;
    L37:
        return Void.TYPE;
    }

    public static <T> Class<T> wrap(Class<T> r3) {
        if (r3 != Integer.TYPE) goto L7;
        return Integer.class;
    L7:
        if (r3 != Float.TYPE) goto L11;
        return Float.class;
    L11:
        if (r3 != Byte.TYPE) goto L15;
        return Byte.class;
    L15:
        if (r3 != Double.TYPE) goto L19;
        return Double.class;
    L19:
        if (r3 != Long.TYPE) goto L23;
        return Long.class;
    L23:
        if (r3 != Character.TYPE) goto L27;
        return Character.class;
    L27:
        if (r3 != Boolean.TYPE) goto L31;
        return Boolean.class;
    L31:
        if (r3 != Short.TYPE) goto L35;
        return Short.class;
    L35:
        if (r3 != Void.TYPE) goto L38;
        return Void.class;
    L38:
        return r3;
    }
}
