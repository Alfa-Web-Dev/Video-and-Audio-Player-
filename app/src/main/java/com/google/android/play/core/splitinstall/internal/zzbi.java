package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbi extends zzbj {
    zzbi(Object r3, Field r4, Class r5) {
        super(r3, r4, Array.newInstance(r5, 0).getClass());
    }

    private final Class f() {
        return b().getType().getComponentType();
    }

    public final void d(Collection r6) {
        Object[] r3 = (Object[]) a();
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        Object[] r5 = (Object[]) Array.newInstance(f(), r6.size() + r4);
        if (r3 == null) goto L9;
        System.arraycopy(r3, 0, r5, 0, r3.length);
    L9:
        Iterator r7 = r6.iterator();
    L11:
        if (r7.hasNext() == false) goto L13;
        r5[r4] = r7.next();
        r4 = r4 + 1;
        goto L11
    L13:
        c(r5);
        return;
    L5:
        r4 = r3.length;
        goto L6
    }

    public final void e(Collection r6) {
        Object[] r3 = (Object[]) a();
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        Object[] r7 = (Object[]) Array.newInstance(f(), r5 + r6.size());
        if (r3 == null) goto L9;
        System.arraycopy(r3, 0, r7, r6.size(), r3.length);
    L9:
        Iterator r8 = r6.iterator();
    L11:
        if (r8.hasNext() == false) goto L13;
        r7[r4] = r8.next();
        r4 = r4 + 1;
        goto L11
    L13:
        c(r7);
        return;
    L5:
        r5 = r3.length;
        goto L6
    }
}
