package org.hamcrest;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CustomMatcher<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f98702a;

    @Override // org.hamcrest.SelfDescribing
    public final void a(Description r3) {
        r3.b(this.f98702a);
    }
}
