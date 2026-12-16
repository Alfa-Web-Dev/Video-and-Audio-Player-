package com.google.common.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class TypeVisitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f37960a;

    TypeVisitor() {
        this.f37960a = Sets.i();
    }

    public final void a(Type... r5) {
        int r3 = r5.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L31;
        Type r6 = r5[r4];
        if (r6 == null) goto L30;
        if (this.f37960a.add(r6) == false) goto L30;
    L12:
        th = move-exception;
        this.f37960a.remove(r6);
        throw th;
    L10:
        if ((r6 instanceof TypeVariable) == false) goto L15;
        e((TypeVariable) r6);     // Catch: Throwable -> L12
        goto L30
    L15:
        if ((r6 instanceof WildcardType) == false) goto L18;
        f((WildcardType) r6);     // Catch: Throwable -> L12
        goto L30
    L18:
        if ((r6 instanceof ParameterizedType) == false) goto L21;
        d((ParameterizedType) r6);     // Catch: Throwable -> L12
        goto L30
    L21:
        if ((r6 instanceof Class) == false) goto L24;
        b((Class) r6);     // Catch: Throwable -> L12
        goto L30
    L24:
        if ((r6 instanceof GenericArrayType) == false) goto L27;
        c((GenericArrayType) r6);     // Catch: Throwable -> L12
        goto L30
    L27:
        throw new AssertionError("Unknown type: " + r6);     // Catch: Throwable -> L12
    L30:
        r4 = r4 + 1;
        goto L3
    }

    void b(Class r3) {
    }

    void c(GenericArrayType r3) {
    }

    void d(ParameterizedType r3) {
    }

    void e(TypeVariable r3) {
    }

    void f(WildcardType r3) {
    }
}
