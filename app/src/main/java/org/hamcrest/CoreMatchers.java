package org.hamcrest;

import org.hamcrest.core.AllOf;
import org.hamcrest.core.Every;
import org.hamcrest.core.Is;
import org.hamcrest.core.IsNull;

/* JADX INFO: loaded from: classes7.dex */
public class CoreMatchers {
    public static Matcher a(Iterable r3) {
        return AllOf.f(r3);
    }

    public static Matcher b(Matcher r3) {
        return Every.f(r3);
    }

    public static Matcher c(Object r3) {
        return Is.d(r3);
    }

    public static Matcher d() {
        return IsNull.d();
    }
}
