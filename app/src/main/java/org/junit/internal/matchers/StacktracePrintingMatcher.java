package org.junit.internal.matchers;

import java.lang.Throwable;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.junit.internal.Throwables;

/* JADX INFO: loaded from: classes7.dex */
public class StacktracePrintingMatcher<T extends Throwable> extends org.hamcrest.TypeSafeMatcher<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matcher f99339c;

    public StacktracePrintingMatcher(Matcher r3) {
        this.f99339c = r3;
    }

    public static Matcher h(Matcher r3) {
        return new StacktracePrintingMatcher(r3);
    }

    private String j(Throwable r3) {
        return Throwables.g(r3);
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        this.f99339c.a(r3);
    }

    @Override // org.hamcrest.TypeSafeMatcher
    protected /* bridge */ /* synthetic */ void d(Object r3, Description r4) {
        g((Throwable) r3, r4);
    }

    @Override // org.hamcrest.TypeSafeMatcher
    protected /* bridge */ /* synthetic */ boolean f(Object r3) {
        return i((Throwable) r3);
    }

    protected void g(Throwable r3, Description r4) {
        this.f99339c.b(r3, r4);
        r4.b("\nStacktrace was: ");
        r4.b(j(r3));
    }

    protected boolean i(Throwable r3) {
        return this.f99339c.c(r3);
    }
}
