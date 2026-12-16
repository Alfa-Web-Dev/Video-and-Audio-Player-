package org.junit.runners.model;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class NoGenericTypeParametersValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f99538a;

    NoGenericTypeParametersValidator(Method r3) {
        this.f99538a = r3;
    }

    private void b(GenericArrayType r3, List r4) {
        d(r3.getGenericComponentType(), r4);
    }

    private void c(ParameterizedType r4, List r5) {
        Type[] r6 = r4.getActualTypeArguments();
        int r3 = r6.length;
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L5;
        d(r6[r7], r5);
        r7 = r7 + 1;
        goto L3
    }

    private void d(Type r4, List r5) {
        if ((r4 instanceof TypeVariable) == false) goto L7;
        r5.add(new Exception("Method " + this.f99538a.getName() + "() contains unresolved type variable " + r4));
        return;
    L7:
        if ((r4 instanceof ParameterizedType) == false) goto L11;
        c((ParameterizedType) r4, r5);
        return;
    L11:
        if ((r4 instanceof WildcardType) == false) goto L15;
        e((WildcardType) r4, r5);
        return;
    L15:
        if ((r4 instanceof GenericArrayType) == false) goto L18;
        b((GenericArrayType) r4, r5);
        return;
    }

    private void e(WildcardType r6, List r7) {
        Type[] r3 = r6.getUpperBounds();
        int r4 = r3.length;
        int r5 = 0;
        int r8 = 0;
    L3:
        if (r8 >= r4) goto L5;
        d(r3[r8], r7);
        r8 = r8 + 1;
        goto L3
    L5:
        Type[] r9 = r6.getLowerBounds();
        int r10 = r9.length;
    L6:
        if (r5 >= r10) goto L8;
        d(r9[r5], r7);
        r5 = r5 + 1;
        goto L6
    }

    void a(List r5) {
        Type[] r3 = this.f99538a.getGenericParameterTypes();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        d(r3[r6], r5);
        r6 = r6 + 1;
        goto L3
    }
}
