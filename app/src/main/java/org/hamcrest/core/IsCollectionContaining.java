package org.hamcrest.core;

import java.util.Iterator;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeDiagnosingMatcher;

/* JADX INFO: loaded from: classes7.dex */
public class IsCollectionContaining<T> extends TypeSafeDiagnosingMatcher<Iterable<? super T>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matcher f98723c;

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b("a collection containing ").d(this.f98723c);
    }

    @Override // org.hamcrest.TypeSafeDiagnosingMatcher
    protected /* bridge */ /* synthetic */ boolean d(Object r3, Description r4) {
        return f((Iterable) r3, r4);
    }

    protected boolean f(Iterable r6, Description r7) {
        Iterator<T> r8 = r6.iterator();
        boolean r3 = false;
    L4:
        if (r8.hasNext() == false) goto L11;
        T r4 = r8.next();
        if (this.f98723c.c(r4) == true) goto L7;
        if (r3 == false) goto L10;
        r7.b(", ");
    L10:
        this.f98723c.b(r4, r7);
        r3 = true;
        goto L4
    L7:
        return true;
    L11:
        return false;
    }
}
