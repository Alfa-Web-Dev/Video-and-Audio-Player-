package org.hamcrest.core;

import org.hamcrest.Description;
import org.hamcrest.DiagnosingMatcher;

/* JADX INFO: loaded from: classes7.dex */
public class IsInstanceOf extends DiagnosingMatcher<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f98725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f98726b;

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b("an instance of ").b(this.f98725a.getName());
    }

    @Override // org.hamcrest.DiagnosingMatcher
    protected boolean d(Object r4, Description r5) {
        if (r4 != null) goto L7;
        r5.b("null");
        return false;
    L7:
        if (this.f98726b.isInstance(r4) == true) goto L10;
        r5.c(r4).b(" is a " + r4.getClass().getName());
        return false;
    L10:
        return true;
    }
}
