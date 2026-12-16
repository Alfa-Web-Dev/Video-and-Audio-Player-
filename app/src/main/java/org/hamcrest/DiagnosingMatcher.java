package org.hamcrest;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DiagnosingMatcher<T> extends BaseMatcher<T> {
    public DiagnosingMatcher() {
    }

    @Override // org.hamcrest.BaseMatcher, org.hamcrest.Matcher
    public final void b(Object r3, Description r4) {
        d(r3, r4);
    }

    @Override // org.hamcrest.Matcher
    public final boolean c(Object r3) {
        return d(r3, Description.f98704a);
    }

    protected abstract boolean d(Object r3, Description r4);
}
