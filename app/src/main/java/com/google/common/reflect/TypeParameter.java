package com.google.common.reflect;

import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public abstract class TypeParameter<T> extends TypeCapture<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TypeVariable f37926a;

    public final boolean equals(Object r3) {
        if ((r3 instanceof TypeParameter) == true) goto L5;
        return false;
    L5:
        return this.f37926a.equals(((TypeParameter) r3).f37926a);
    }

    public final int hashCode() {
        return this.f37926a.hashCode();
    }

    public String toString() {
        return this.f37926a.toString();
    }
}
