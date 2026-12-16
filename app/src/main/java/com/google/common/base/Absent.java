package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Absent<T> extends Optional<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Absent f35631a = null;
    private static final long serialVersionUID = 0;

    static {
        f35631a = new Absent();
    }

    private Absent() {
    }

    static Optional m() {
        return f35631a;
    }

    private Object readResolve() {
        return f35631a;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.common.base.Optional
    public Object g() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.Optional
    public boolean h() {
        return false;
    }

    public int hashCode() {
        return 2040732332;
    }

    @Override // com.google.common.base.Optional
    public Object j(Object r3) {
        return Preconditions.u(r3, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // com.google.common.base.Optional
    public Object k() {
        return null;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
