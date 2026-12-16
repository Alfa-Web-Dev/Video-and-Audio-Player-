package org.junit.internal.matchers;

import org.hamcrest.BaseMatcher;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class TypeSafeMatcher<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f99342a;

    @Override // org.hamcrest.Matcher
    public final boolean c(Object r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (this.f99342a.isInstance(r3) == true) goto L6;
        return false;
    L6:
        if (d(r3) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public abstract boolean d(Object r3);
}
