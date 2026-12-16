package com.google.common.reflect;

import com.google.common.base.Preconditions;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class TypeCapture<T> {
    TypeCapture() {
    }

    final Type d() {
        Type r3 = getClass().getGenericSuperclass();
        Preconditions.l(r3 instanceof ParameterizedType, "%s isn't parameterized", r3);
        return ((ParameterizedType) r3).getActualTypeArguments()[0];
    }
}
