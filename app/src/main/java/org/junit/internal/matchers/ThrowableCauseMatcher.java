package org.junit.internal.matchers;

import java.lang.Throwable;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class ThrowableCauseMatcher<T extends Throwable> extends org.hamcrest.TypeSafeMatcher<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matcher f99340c;

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b("exception with cause ");
        r3.d(this.f99340c);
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
        r4.b("cause ");
        this.f99340c.b(r3.getCause(), r4);
    }

    protected boolean h(Throwable r3) {
        return this.f99340c.c(r3.getCause());
    }
}
