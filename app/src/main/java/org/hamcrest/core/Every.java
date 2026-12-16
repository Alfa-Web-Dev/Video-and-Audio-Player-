package org.hamcrest.core;

import java.util.Iterator;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeDiagnosingMatcher;

/* JADX INFO: loaded from: classes7.dex */
public class Every<T> extends TypeSafeDiagnosingMatcher<Iterable<T>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matcher f98720c;

    public Every(Matcher r3) {
        this.f98720c = r3;
    }

    public static Matcher f(Matcher r3) {
        return new Every(r3);
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b("every item is ").d(this.f98720c);
    }

    @Override // org.hamcrest.TypeSafeDiagnosingMatcher
    public /* bridge */ /* synthetic */ boolean d(Object r3, Description r4) {
        return g((Iterable) r3, r4);
    }

    public boolean g(Iterable r3, Description r4) {
        Iterator<T> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        T r6 = r5.next();
        if (this.f98720c.c(r6) == true) goto L4;
        r4.b("an item ");
        this.f98720c.b(r6, r4);
        return false;
    L9:
        return true;
    }
}
