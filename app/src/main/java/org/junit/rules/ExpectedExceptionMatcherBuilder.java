package org.junit.rules;

import java.util.ArrayList;
import java.util.List;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;
import org.junit.matchers.JUnitMatchers;

/* JADX INFO: loaded from: classes7.dex */
class ExpectedExceptionMatcherBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f99410a;

    private Matcher a() {
        if (this.f99410a.size() != 1) goto L7;
        return c((Matcher) this.f99410a.get(0));
    L7:
        return CoreMatchers.a(d());
    }

    private Matcher c(Matcher r3) {
        return r3;
    }

    private List d() {
        return new ArrayList(this.f99410a);
    }

    Matcher b() {
        return JUnitMatchers.a(a());
    }

    boolean e() {
        return !this.f99410a.isEmpty();
    }
}
