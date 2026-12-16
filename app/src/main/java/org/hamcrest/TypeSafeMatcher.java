package org.hamcrest;

import org.hamcrest.internal.ReflectiveTypeFinder;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TypeSafeMatcher<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ReflectiveTypeFinder f98712b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f98713a;

    static {
        f98712b = new ReflectiveTypeFinder("matchesSafely", 1, 0);
    }

    protected TypeSafeMatcher() {
        this(f98712b);
    }

    @Override // org.hamcrest.BaseMatcher, org.hamcrest.Matcher
    public final void b(Object r3, Description r4) {
        if (r3 != null) goto L6;
        super.b(r3, r4);
        return;
    L6:
        if (this.f98713a.isInstance(r3) == true) goto L9;
        r4.b("was a ").b(r3.getClass().getName()).b(" (").c(r3).b(")");
        return;
    L9:
        d(r3, r4);
    }

    @Override // org.hamcrest.Matcher
    public final boolean c(Object r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (this.f98713a.isInstance(r3) == true) goto L6;
        return false;
    L6:
        if (f(r3) == false) goto L12;
        return true;
    L12:
        return false;
    }

    protected void d(Object r3, Description r4) {
        super.b(r3, r4);
    }

    protected abstract boolean f(Object r3);

    protected TypeSafeMatcher(ReflectiveTypeFinder r3) {
        this.f98713a = r3.c(getClass());
    }
}
