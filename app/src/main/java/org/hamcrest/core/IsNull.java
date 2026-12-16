package org.hamcrest.core;

import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class IsNull<T> extends BaseMatcher<T> {
    public IsNull() {
    }

    public static Matcher d() {
        return IsNot.d(g());
    }

    public static Matcher g() {
        return new IsNull();
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b("null");
    }

    @Override // org.hamcrest.Matcher
    public boolean c(Object r3) {
        if (r3 != null) goto L5;
        return true;
    L5:
        return false;
    }
}
