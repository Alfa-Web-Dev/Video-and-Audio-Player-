package com.google.api.client.util;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class Types {
    private static Type a(Type r3, Class r4, int r5) {
        ParameterizedType r6 = h(r3, r4);
        if (r6 != null) goto L6;
        return null;
    L6:
        Type r7 = r6.getActualTypeArguments()[r5];
        if ((r7 instanceof TypeVariable) == false) goto L11;
        Type r8 = n(Arrays.asList(new Type[]{r3}), (TypeVariable) r7);
        if (r8 == null) goto L11;
        return r8;
    L11:
        return r7;
    }

    public static Type b(Type r3) {
        if ((r3 instanceof GenericArrayType) == false) goto L7;
        return ((GenericArrayType) r3).getGenericComponentType();
    L7:
        return ((Class) r3).getComponentType();
    }

    public static Type c(WildcardType r3) {
        Type[] r4 = r3.getLowerBounds();
        if (r4.length == 0) goto L7;
        return r4[0];
    L7:
        return r3.getUpperBounds()[0];
    }

    public static Type d(Type r3) {
        return a(r3, Iterable.class, 0);
    }

    public static Type e(Type r3) {
        return a(r3, Map.class, 1);
    }

    public static Class f(List r3, Type r4) {
        if ((r4 instanceof TypeVariable) == false) goto L5;
        r4 = n(r3, (TypeVariable) r4);
    L5:
        boolean r5 = false;
        if ((r4 instanceof GenericArrayType) == false) goto L10;
        return Array.newInstance(f(r3, b(r4)), 0).getClass();
    L10:
        if ((r4 instanceof Class) == false) goto L14;
        return (Class) r4;
    L14:
        if ((r4 instanceof ParameterizedType) == true) goto L16;
        if (r4 != null) goto L19;
        r5 = true;
    L19:
        Preconditions.c(r5, "wildcard type is not supported: %s", new Object[]{r4});
        return Object.class;
    L16:
        return g((ParameterizedType) r4);
    }

    public static Class g(ParameterizedType r3) {
        return (Class) r3.getRawType();
    }

    public static ParameterizedType h(Type r5, Class r6) {
        if ((r5 instanceof Class) == true) goto L6;
        if ((r5 instanceof ParameterizedType) == true) goto L6;
        return null;
    L6:
        if (r5 == null) goto L42;
        if (r5 == Object.class) goto L43;
        if ((r5 instanceof Class) == true) goto L11;
        ParameterizedType r7 = (ParameterizedType) r5;
        Class r3 = g(r7);
        if (r3 == r6) goto L14;
        if (r6.isInterface() == false) goto L27;
        Type[] r8 = r3.getGenericInterfaces();
        int r4 = r8.length;
        int r9 = 0;
    L18:
        if (r9 >= r4) goto L27;
        Type r10 = r8[r9];
        if ((r10 instanceof Class) == false) goto L22;
        Class<?> r11 = (Class) r10;
    L24:
        if (r6.isAssignableFrom(r11) == true) goto L25;
        r9 = r9 + 1;
        goto L18
    L25:
        r5 = r10;
        goto L6
    L22:
        r11 = g((ParameterizedType) r10);
    L27:
        Class r12 = r3;
    L28:
        r5 = r12.getGenericSuperclass();
        goto L6
    L14:
        return r7;
    L11:
        r12 = (Class) r5;
        goto L28
    L43:
        return null;
    L42:
        return null;
    }

    private static IllegalArgumentException i(Exception r4, Class r5) {
        StringBuilder r3 = new StringBuilder("unable to create new instance of class ");
        r3.append(r5.getName());
        ArrayList r6 = new ArrayList();
        if (r5.isArray() == false) goto L6;
        r6.add("because it is an array");
    L29:
        Iterator r7 = r6.iterator();
        boolean r8 = false;
    L31:
        if (r7.hasNext() == false) goto L38;
        String r9 = (String) r7.next();
        if (r8 == false) goto L35;
        r3.append(" and");
    L36:
        r3.append(" ");
        r3.append(r9);
        goto L31
    L35:
        r8 = true;
        goto L36
    L38:
        return new IllegalArgumentException(r3.toString(), r4);
    L6:
        if (r5.isPrimitive() == false) goto L9;
        r6.add("because it is primitive");
        goto L29
    L9:
        if (r5 != Void.class) goto L12;
        r6.add("because it is void");
        goto L29
    L12:
        if (Modifier.isInterface(r5.getModifiers()) == false) goto L15;
        r6.add("because it is an interface");
    L18:
        if (r5.getEnclosingClass() == null) goto L23;
        if (Modifier.isStatic(r5.getModifiers()) == true) goto L23;
        r6.add("because it is not static");
    L23:
        if (Modifier.isPublic(r5.getModifiers()) == true) goto L39;
        r6.add("possibly because it is not public");
        goto L29
    L39:
        r5.getConstructor(null);     // Catch: NoSuchMethodException -> L28
    L28:
        r6.add("because it has no accessible default constructor");
        goto L29
    L15:
        if (Modifier.isAbstract(r5.getModifiers()) == false) goto L18;
        r6.add("because it is abstract");
        goto L18
    }

    public static boolean j(Type r3) {
        if ((r3 instanceof GenericArrayType) == false) goto L5;
        return true;
    L5:
        if ((r3 instanceof Class) == true) goto L7;
        return false;
    L7:
        if (((Class) r3).isArray() == true) goto L14;
        return false;
    L14:
        return true;
    }

    public static boolean k(Class r3, Class r4) {
        if (r3.isAssignableFrom(r4) == false) goto L5;
        return true;
    L5:
        if (r4.isAssignableFrom(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static Iterable l(final Object r4) {
        if ((r4 instanceof Iterable) == true) goto L5;
        Class<?> r3 = r4.getClass();
        Preconditions.c(r3.isArray(), "not an array or Iterable: %s", new Object[]{r3});
        if (r3.getComponentType().isPrimitive() == true) goto L11;
        return Arrays.asList((Object[]) r4);
    L11:
        return new AnonymousClass1(r4);
    L5:
        return (Iterable) r4;
    }

    public static Object m(Class r3) {
        return r3.newInstance();
    L7:
        e = move-exception;
        throw i(e, r3);
    L4:
        e = move-exception;
        throw i(e, r3);
    }

    public static Type n(List r5, TypeVariable r6) {
        GenericDeclaration r3 = r6.getGenericDeclaration();
        if ((r3 instanceof Class) == false) goto L23;
        Class r4 = (Class) r3;
        int r7 = r5.size();
        ParameterizedType r8 = null;
    L5:
        if (r8 != null) goto L9;
        r7 = r7 - 1;
        if (r7 < 0) goto L9;
        r8 = h((Type) r5.get(r7), r4);
    L9:
        if (r8 == null) goto L23;
        TypeVariable<?>[] r9 = r3.getTypeParameters();
        int r10 = 0;
    L12:
        if (r10 >= r9.length) goto L17;
        if (r9[r10].equals(r6) == true) goto L17;
        r10 = r10 + 1;
    L17:
        Type r11 = r8.getActualTypeArguments()[r10];
        if ((r11 instanceof TypeVariable) == false) goto L22;
        Type r12 = n(r5, (TypeVariable) r11);
        if (r12 == null) goto L22;
        return r12;
    L22:
        return r11;
    L23:
        return null;
    }

    public static Object o(Collection r3, Class r4) {
        if (r4.isPrimitive() == false) goto L10;
        Object r5 = Array.newInstance(r4, r3.size());
        Iterator r6 = r3.iterator();
        int r7 = 0;
    L6:
        if (r6.hasNext() == false) goto L8;
        Array.set(r5, r7, r6.next());
        r7 = r7 + 1;
        goto L6
    L8:
        return r5;
    L10:
        return r3.toArray((Object[]) Array.newInstance(r4, r3.size()));
    }
}
