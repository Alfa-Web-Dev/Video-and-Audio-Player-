package org.hamcrest.core;

import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;

/* JADX INFO: loaded from: classes7.dex */
public class IsSame<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f98728a;

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b("sameInstance(").c(this.f98728a).b(")");
    }

    @Override // org.hamcrest.Matcher
    public boolean c(Object r3) {
        if (r3 != this.f98728a) goto L6;
        return true;
    L6:
        return false;
    }
}
