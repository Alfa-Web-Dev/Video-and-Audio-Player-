package org.hamcrest;

import org.hamcrest.internal.ReflectiveTypeFinder;

/* JADX INFO: loaded from: classes7.dex */
public abstract class FeatureMatcher<T, U> extends TypeSafeDiagnosingMatcher<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ReflectiveTypeFinder f98705f = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matcher f98706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f98707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f98708e;

    static {
        f98705f = new ReflectiveTypeFinder("featureValueOf", 1, 0);
    }

    @Override // org.hamcrest.SelfDescribing
    public final void a(Description r3) {
        r3.b(this.f98707d).b(" ").d(this.f98706c);
    }

    @Override // org.hamcrest.TypeSafeDiagnosingMatcher
    protected boolean d(Object r3, Description r4) {
        Object r5 = f(r3);
        if (this.f98706c.c(r5) == true) goto L6;
        r4.b(this.f98708e).b(" ");
        this.f98706c.b(r5, r4);
        return false;
    L6:
        return true;
    }

    protected abstract Object f(Object r3);
}
