package org.hamcrest;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseMatcher<T> implements Matcher<T> {
    public BaseMatcher() {
    }

    @Override // org.hamcrest.Matcher
    public void b(Object r3, Description r4) {
        r4.b("was ").c(r3);
    }

    public String toString() {
        return StringDescription.m(this);
    }
}
