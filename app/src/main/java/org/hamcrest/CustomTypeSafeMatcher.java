package org.hamcrest;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CustomTypeSafeMatcher<T> extends TypeSafeMatcher<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f98703c;

    @Override // org.hamcrest.SelfDescribing
    public final void a(Description r3) {
        r3.b(this.f98703c);
    }
}
