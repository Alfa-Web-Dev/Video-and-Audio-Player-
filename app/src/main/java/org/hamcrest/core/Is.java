package org.hamcrest.core;

import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class Is<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f98721a;

    public Is(Matcher r3) {
        this.f98721a = r3;
    }

    public static Matcher d(Object r3) {
        return f(IsEqual.i(r3));
    }

    public static Matcher f(Matcher r3) {
        return new Is(r3);
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b("is ").d(this.f98721a);
    }

    @Override // org.hamcrest.BaseMatcher, org.hamcrest.Matcher
    public void b(Object r3, Description r4) {
        this.f98721a.b(r3, r4);
    }

    @Override // org.hamcrest.Matcher
    public boolean c(Object r3) {
        return this.f98721a.c(r3);
    }
}
