package org.junit.internal;

import java.io.Serializable;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.StringDescription;

/* JADX INFO: loaded from: classes7.dex */
class SerializableMatcherDescription<T> extends BaseMatcher<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f99317a;

    private SerializableMatcherDescription(Matcher r3) {
        this.f99317a = StringDescription.l(r3);
    }

    static Matcher d(Matcher r3) {
        if (r3 != null) goto L4;
    L8:
        return r3;
    L4:
        if ((r3 instanceof Serializable) == true) goto L8;
        return new SerializableMatcherDescription(r3);
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r3) {
        r3.b(this.f99317a);
    }

    @Override // org.hamcrest.Matcher
    public boolean c(Object r3) {
        throw new UnsupportedOperationException("This Matcher implementation only captures the description");
    }
}
