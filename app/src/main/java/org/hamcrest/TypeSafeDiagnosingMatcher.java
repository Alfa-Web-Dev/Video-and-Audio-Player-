package org.hamcrest;

import org.hamcrest.internal.ReflectiveTypeFinder;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TypeSafeDiagnosingMatcher<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ReflectiveTypeFinder f98710b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f98711a;

    static {
        f98710b = new ReflectiveTypeFinder("matchesSafely", 2, 0);
    }

    protected TypeSafeDiagnosingMatcher(ReflectiveTypeFinder r3) {
        this.f98711a = r3.c(getClass());
    }

    @Override // org.hamcrest.BaseMatcher, org.hamcrest.Matcher
    public final void b(Object r3, Description r4) {
        if (r3 != null) goto L4;
    L8:
        super.b(r3, r4);
        return;
    L4:
        if (this.f98711a.isInstance(r3) == false) goto L8;
        d(r3, r4);
    }

    @Override // org.hamcrest.Matcher
    public final boolean c(Object r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (this.f98711a.isInstance(r3) == true) goto L6;
        return false;
    L6:
        if (d(r3, new Description.NullDescription()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    protected abstract boolean d(Object r3, Description r4);

    protected TypeSafeDiagnosingMatcher() {
        this(f98710b);
    }
}
