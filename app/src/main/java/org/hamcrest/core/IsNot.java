package org.hamcrest.core;

import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class IsNot<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f98727a;

    public IsNot(Matcher r3) {
        this.f98727a = r3;
    }

    public static Matcher d(Matcher r3) {
        return new IsNot(r3);
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b("not ").d(this.f98727a);
    }

    @Override // org.hamcrest.Matcher
    public boolean c(Object r3) {
        return !this.f98727a.c(r3);
    }
}
