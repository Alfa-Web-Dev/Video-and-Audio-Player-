package org.junit.internal;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import org.junit.FixMethodOrder;

/* JADX INFO: loaded from: classes7.dex */
public class MethodSorter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f99315a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f99316b = null;

    static {
        f99315a = new AnonymousClass1();
        f99316b = new AnonymousClass2();
    }

    public static Method[] a(Class r3) {
        Comparator r4 = b((FixMethodOrder) r3.getAnnotation(FixMethodOrder.class));
        Method[] r5 = r3.getDeclaredMethods();
        if (r4 == null) goto L5;
        Arrays.sort(r5, r4);
    L5:
        return r5;
    }

    private static Comparator b(FixMethodOrder r3) {
        if (r3 != null) goto L6;
        return f99315a;
    L6:
        return r3.value().d();
    }
}
