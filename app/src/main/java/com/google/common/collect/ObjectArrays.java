package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ObjectArrays {
    static Object a(Object r3, int r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException("at index " + r4);
    }

    static Object[] b(Object... r3) {
        c(r3, r3.length);
        return r3;
    }

    static Object[] c(Object[] r3, int r4) {
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        a(r3[r5], r5);
        r5 = r5 + 1;
        goto L3
    L5:
        return r3;
    }

    public static Object[] d(Object[] r3, Object[] r4, Class r5) {
        Object[] r6 = f(r5, r3.length + r4.length);
        System.arraycopy(r3, 0, r6, 0, r3.length);
        System.arraycopy(r4, 0, r6, r3.length, r4.length);
        return r6;
    }

    private static Object[] e(Iterable r3, Object[] r4) {
        Iterator r5 = r3.iterator();
        int r6 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r4[r6] = r5.next();
        r6 = r6 + 1;
        goto L4
    L6:
        return r4;
    }

    public static Object[] f(Class r3, int r4) {
        return (Object[]) Array.newInstance(r3, r4);
    }

    public static Object[] g(Object[] r3, int r4) {
        return Platform.b(r3, r4);
    }

    static Object[] h(Collection r3) {
        return e(r3, new Object[r3.size()]);
    }

    static Object[] i(Collection r3, Object[] r4) {
        int r5 = r3.size();
        if (r4.length >= r5) goto L5;
        r4 = g(r4, r5);
    L5:
        e(r3, r4);
        if (r4.length <= r5) goto L8;
        r4[r5] = null;
    L8:
        return r4;
    }

    static Object[] j(Object[] r3, int r4, int r5, Object[] r6) {
        Preconditions.y(r4, r4 + r5, r3.length);
        if (r6.length >= r5) goto L6;
        r6 = g(r6, r5);
    L8:
        System.arraycopy(r3, r4, r6, 0, r5);
        return r6;
    L6:
        if (r6.length <= r5) goto L8;
        r6[r5] = null;
        goto L8
    }
}
