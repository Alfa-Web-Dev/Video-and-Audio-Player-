package org.junit.internal;

/* JADX INFO: loaded from: classes7.dex */
public class Classes {
    public static Class a(String r3) {
        return b(r3, Classes.class);
    }

    public static Class b(String r3, Class r4) {
        ClassLoader r5 = Thread.currentThread().getContextClassLoader();
        if (r5 != null) goto L6;
        r5 = r4.getClassLoader();
    L6:
        return Class.forName(r3, true, r5);
    }
}
