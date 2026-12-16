package org.hamcrest.core;

import java.util.Iterator;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes7.dex */
abstract class ShortcutCombination<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f98729a;

    public void d(Description r4, String r5) {
        r4.a("(", " " + r5 + " ", ")", this.f98729a);
    }

    protected boolean f(Object r3, boolean r4) {
        Iterator<T> r5 = this.f98729a.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        if (((Matcher) r5.next()).c(r3) != r4) goto L4;
        return r4;
    L9:
        return !r4;
    }
}
