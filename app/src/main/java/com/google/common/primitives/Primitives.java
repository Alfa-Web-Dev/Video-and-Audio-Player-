package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Primitives {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f37872a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f37873b = null;

    static {
        LinkedHashMap r3 = new LinkedHashMap(16);
        LinkedHashMap r4 = new LinkedHashMap(16);
        a(r3, r4, Boolean.TYPE, Boolean.class);
        a(r3, r4, Byte.TYPE, Byte.class);
        a(r3, r4, Character.TYPE, Character.class);
        a(r3, r4, Double.TYPE, Double.class);
        a(r3, r4, Float.TYPE, Float.class);
        a(r3, r4, Integer.TYPE, Integer.class);
        a(r3, r4, Long.TYPE, Long.class);
        a(r3, r4, Short.TYPE, Short.class);
        a(r3, r4, Void.TYPE, Void.class);
        f37872a = Collections.unmodifiableMap(r3);
        f37873b = Collections.unmodifiableMap(r4);
    }

    private static void a(Map r3, Map r4, Class r5, Class r6) {
        r3.put(r5, r6);
        r4.put(r6, r5);
    }

    public static Class b(Class r3) {
        Preconditions.t(r3);
        Class r4 = (Class) f37872a.get(r3);
        if (r4 != null) goto L5;
        return r3;
    L5:
        return r4;
    }
}
