package org.junit;

import java.util.Arrays;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes6.dex */
public class Assume {
    public static void a(Object... r3) {
        b(r3, CoreMatchers.d());
        b(Arrays.asList(r3), CoreMatchers.b(CoreMatchers.d()));
    }

    public static void b(Object r3, Matcher r4) {
        if (r4.c(r3) == false) goto L6;
        return;
    L6:
        throw new AssumptionViolatedException(r3, r4);
    }

    public static void c(boolean r3) {
        b(Boolean.valueOf(r3), CoreMatchers.c(Boolean.TRUE));
    }
}
