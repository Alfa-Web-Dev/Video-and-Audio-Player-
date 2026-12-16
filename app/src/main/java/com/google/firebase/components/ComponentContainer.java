package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public interface ComponentContainer {
    default Object a(Class r3) {
        return h(Qualified.b(r3));
    }

    default Set b(Class r3) {
        return f(Qualified.b(r3));
    }

    default Provider c(Class r3) {
        return e(Qualified.b(r3));
    }

    Deferred d(Qualified r3);

    Provider e(Qualified r3);

    default Set f(Qualified r3) {
        return (Set) g(r3).get();
    }

    Provider g(Qualified r3);

    default Object h(Qualified r3) {
        Provider r4 = e(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.get();
    }

    default Deferred i(Class r3) {
        return d(Qualified.b(r3));
    }
}
