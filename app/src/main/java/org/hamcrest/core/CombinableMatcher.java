package org.hamcrest.core;

import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeDiagnosingMatcher;

/* JADX INFO: loaded from: classes7.dex */
public class CombinableMatcher<T> extends TypeSafeDiagnosingMatcher<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matcher f98715c;

    public static final class CombinableBothMatcher<X> {
    }

    public static final class CombinableEitherMatcher<X> {
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.d(this.f98715c);
    }

    @Override // org.hamcrest.TypeSafeDiagnosingMatcher
    protected boolean d(Object r3, Description r4) {
        if (this.f98715c.c(r3) == true) goto L6;
        this.f98715c.b(r3, r4);
        return false;
    L6:
        return true;
    }
}
