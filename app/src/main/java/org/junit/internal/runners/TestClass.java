package org.junit.internal.runners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.internal.MethodSorter;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class TestClass {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f99365a;

    private List g(Class r3) {
        ArrayList r4 = new ArrayList();
    L3:
        if (r3 == null) goto L5;
        r4.add(r3);
        r3 = r3.getSuperclass();
        goto L3
    L5:
        return r4;
    }

    private boolean h(Method r5, Method r6) {
        if (r6.getName().equals(r5.getName()) == true) goto L6;
        return false;
    L6:
        if (r6.getParameterTypes().length == r5.getParameterTypes().length) goto L8;
        return false;
    L8:
        int r3 = 0;
    L10:
        if (r3 >= r6.getParameterTypes().length) goto L15;
        if (r6.getParameterTypes()[r3].equals(r5.getParameterTypes()[r3]) == false) goto L13;
        r3 = r3 + 1;
        goto L10
    L13:
        return false;
    L15:
        return true;
    }

    private boolean i(Method r3, List r4) {
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        if (h(r3, (Method) r5.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    private boolean j(Class r3) {
        if (r3.equals(Before.class) == false) goto L5;
        return true;
    L5:
        if (r3.equals(BeforeClass.class) == true) goto L11;
        return false;
    L11:
        return true;
    }

    List a() {
        return b(AfterClass.class);
    }

    public List b(Class r8) {
        ArrayList r3 = new ArrayList();
        Iterator r4 = g(this.f99365a).iterator();
    L4:
        if (r4.hasNext() == false) goto L14;
        Method[] r5 = MethodSorter.a((Class) r4.next());
        int r6 = r5.length;
        int r7 = 0;
    L6:
        if (r7 >= r6) goto L4;
        Method r9 = r5[r7];
        if (r9.getAnnotation(r8) != null) goto L10;
    L12:
        r7 = r7 + 1;
        goto L6
    L10:
        if (i(r9, r3) == true) goto L12;
        r3.add(r9);
        goto L12
    L14:
        if (j(r8) == false) goto L16;
        Collections.reverse(r3);
    L16:
        return r3;
    }

    List c() {
        return b(BeforeClass.class);
    }

    public Constructor d() {
        return this.f99365a.getConstructor(null);
    }

    public Class e() {
        return this.f99365a;
    }

    public String f() {
        return this.f99365a.getName();
    }
}
