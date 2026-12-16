package org.hamcrest.core;

import java.util.Iterator;
import org.hamcrest.Description;
import org.hamcrest.DiagnosingMatcher;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class AllOf<T> extends DiagnosingMatcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f98714a;

    public AllOf(Iterable r3) {
        this.f98714a = r3;
    }

    public static Matcher f(Iterable r3) {
        return new AllOf(r3);
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r5) {
        r5.a("(", " and ", ")", this.f98714a);
    }

    @Override // org.hamcrest.DiagnosingMatcher
    public boolean d(Object r4, Description r5) {
        Iterator<T> r3 = this.f98714a.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Matcher r6 = (Matcher) r3.next();
        if (r6.c(r4) == true) goto L4;
        r5.d(r6).b(" ");
        r6.b(r4, r5);
        return false;
    L9:
        return true;
    }
}
