package org.hamcrest.core;

import java.lang.reflect.Array;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class IsEqual<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f98724a;

    public IsEqual(Object r3) {
        this.f98724a = r3;
    }

    private static boolean d(Object r4, Object r5) {
        int r3 = 0;
    L4:
        if (r3 >= Array.getLength(r4)) goto L9;
        if (h(Array.get(r4, r3), Array.get(r5, r3)) == false) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    private static boolean f(Object r3, Object r4) {
        if (Array.getLength(r3) != Array.getLength(r4)) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean g(Object r3, Object r4) {
        if (f(r3, r4) == true) goto L5;
        return false;
    L5:
        if (d(r3, r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean h(Object r3, Object r4) {
        if (r3 != null) goto L7;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L7:
        if (r4 == null) goto L17;
        if (j(r3) == false) goto L17;
        if (j(r4) == true) goto L13;
    L15:
        return false;
    L13:
        if (g(r3, r4) == false) goto L15;
        return true;
    L17:
        return r3.equals(r4);
    }

    public static Matcher i(Object r3) {
        return new IsEqual(r3);
    }

    private static boolean j(Object r3) {
        return r3.getClass().isArray();
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.c(this.f98724a);
    }

    @Override // org.hamcrest.Matcher
    public boolean c(Object r3) {
        return h(r3, this.f98724a);
    }
}
