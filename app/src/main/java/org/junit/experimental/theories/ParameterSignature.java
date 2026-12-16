package org.junit.experimental.theories;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ParameterSignature {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f99283c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f99284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Annotation[] f99285b;

    static {
        f99283c = a();
    }

    private ParameterSignature(Class r3, Annotation[] r4) {
        this.f99284a = r3;
        this.f99285b = r4;
    }

    private static Map a() {
        HashMap r3 = new HashMap();
        k(r3, Boolean.TYPE, Boolean.class);
        k(r3, Byte.TYPE, Byte.class);
        k(r3, Short.TYPE, Short.class);
        k(r3, Character.TYPE, Character.class);
        k(r3, Integer.TYPE, Integer.class);
        k(r3, Long.TYPE, Long.class);
        k(r3, Float.TYPE, Float.class);
        k(r3, Double.TYPE, Double.class);
        return Collections.unmodifiableMap(r3);
    }

    private Annotation f(Annotation[] r6, Class r7, int r8) {
        if (r8 != 0) goto L5;
        return null;
    L5:
        int r3 = r6.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L16;
        Annotation r5 = r6[r4];
        if (r7.isInstance(r5) == true) goto L10;
        Annotation r9 = f(r5.annotationType().getAnnotations(), r7, r8 - 1);
        if (r9 != null) goto L14;
        r4 = r4 + 1;
        goto L6
    L14:
        return (Annotation) r7.cast(r9);
    L10:
        return (Annotation) r7.cast(r5);
    L16:
        return null;
    }

    private boolean j(Class r3, Class r4) {
        Map r5 = f99283c;
        if (r5.containsKey(r4) == true) goto L5;
        return false;
    L5:
        return r3.isAssignableFrom((Class) r5.get(r4));
    }

    private static void k(Map r3, Object r4, Object r5) {
        r3.put(r4, r5);
        r3.put(r5, r4);
    }

    public static ArrayList l(Method r3) {
        return m(r3.getParameterTypes(), r3.getParameterAnnotations());
    }

    private static ArrayList m(Class[] r5, Annotation[][] r6) {
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L4:
        if (r4 >= r5.length) goto L6;
        r3.add(new ParameterSignature(r5[r4], r6[r4]));
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    public static List n(Constructor r3) {
        return m(r3.getParameterTypes(), r3.getParameterAnnotations());
    }

    public boolean b(Class r3) {
        if (this.f99284a.isAssignableFrom(r3) == false) goto L5;
        return true;
    L5:
        if (j(this.f99284a, r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean c(Object r3) {
        if (r3 != null) goto L10;
        if (this.f99284a.isPrimitive() == true) goto L7;
        return true;
    L7:
        return false;
    L10:
        return b(r3.getClass());
    }

    public boolean d(Class r3) {
        if (r3.isAssignableFrom(this.f99284a) == false) goto L5;
        return true;
    L5:
        if (j(r3, this.f99284a) == false) goto L7;
        return true;
    L7:
        if (b(r3) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public Annotation e(Class r3) {
        return f(this.f99285b, r3, 3);
    }

    public Annotation g(Class r4) {
        Iterator r3 = h().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Annotation r5 = (Annotation) r3.next();
        if (r4.isInstance(r5) == false) goto L4;
        return (Annotation) r4.cast(r5);
    L9:
        return null;
    }

    public List h() {
        return Arrays.asList(this.f99285b);
    }

    public Class i() {
        return this.f99284a;
    }
}
