package org.junit.internal.matchers;

import java.lang.Throwable;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class ThrowableMessageMatcher<T extends Throwable> extends org.hamcrest.TypeSafeMatcher<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matcher f99341c;

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b("exception with message ");
        r3.d(this.f99341c);
    }

    @Override // org.hamcrest.TypeSafeMatcher
    protected /* bridge */ /* synthetic */ void d(Object r3, Description r4) {
        g((Throwable) r3, r4);
    }

    @Override // org.hamcrest.TypeSafeMatcher
    protected /* bridge */ /* synthetic */ boolean f(Object r3) {
        return h((Throwable) r3);
    }

    protected void g(Throwable r3, Description r4) {
        r4.b("message ");
        this.f99341c.b(r3.getMessage(), r4);
    }

    protected boolean h(Throwable r3) {
        return this.f99341c.c(r3.getMessage());
    }
}
