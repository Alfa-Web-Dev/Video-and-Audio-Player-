package org.hamcrest.core;

import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;

/* JADX INFO: loaded from: classes7.dex */
public class IsAnything<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f98722a;

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b(this.f98722a);
    }

    @Override // org.hamcrest.Matcher
    public boolean c(Object r3) {
        return true;
    }
}
