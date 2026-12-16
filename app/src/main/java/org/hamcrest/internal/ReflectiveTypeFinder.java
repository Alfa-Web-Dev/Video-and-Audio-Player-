package org.hamcrest.internal;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
public class ReflectiveTypeFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f98733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f98734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f98735c;

    public ReflectiveTypeFinder(String r3, int r4, int r5) {
        this.f98733a = r3;
        this.f98734b = r4;
        this.f98735c = r5;
    }

    protected boolean a(Method r3) {
        if (r3.getName().equals(this.f98733a) == true) goto L5;
        return false;
    L5:
        if (r3.getParameterTypes().length == this.f98734b) goto L7;
        return false;
    L7:
        if (r3.isSynthetic() == true) goto L13;
        return true;
    L13:
        return false;
    }

    protected Class b(Method r3) {
        return r3.getParameterTypes()[this.f98735c];
    }

    public Class c(Class r6) {
    L3:
        if (r6 == Object.class) goto L13;
        Method[] r3 = r6.getDeclaredMethods();
        int r4 = r3.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L11;
        Method r7 = r3[r5];
        if (a(r7) == true) goto L9;
        r5 = r5 + 1;
        goto L5
    L9:
        return b(r7);
    L11:
        r6 = r6.getSuperclass();
        goto L3
    L13:
        throw new Error("Cannot determine correct type for " + this.f98733a + "() method.");
    }
}
