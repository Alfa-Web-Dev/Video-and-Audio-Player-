package org.hamcrest.core;

import org.hamcrest.Description;
import org.hamcrest.TypeSafeMatcher;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SubstringMatcher extends TypeSafeMatcher<String> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final String f98730c;

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b("a string ").b(j()).b(" ").c(this.f98730c);
    }

    @Override // org.hamcrest.TypeSafeMatcher
    public /* bridge */ /* synthetic */ void d(Object r3, Description r4) {
        g((String) r3, r4);
    }

    @Override // org.hamcrest.TypeSafeMatcher
    public /* bridge */ /* synthetic */ boolean f(Object r3) {
        return i((String) r3);
    }

    public void g(String r3, Description r4) {
        r4.b("was \"").b(r3).b("\"");
    }

    protected abstract boolean h(String r3);

    public boolean i(String r3) {
        return h(r3);
    }

    protected abstract String j();
}
