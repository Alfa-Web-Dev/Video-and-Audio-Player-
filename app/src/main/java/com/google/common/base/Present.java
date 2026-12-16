package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Present<T> extends Optional<T> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35765a;

    Present(Object r3) {
        this.f35765a = r3;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Present) == true) goto L5;
        return false;
    L5:
        return this.f35765a.equals(((Present) r3).f35765a);
    }

    @Override // com.google.common.base.Optional
    public Object g() {
        return this.f35765a;
    }

    @Override // com.google.common.base.Optional
    public boolean h() {
        return true;
    }

    public int hashCode() {
        return this.f35765a.hashCode() + 1502476572;
    }

    @Override // com.google.common.base.Optional
    public Object j(Object r3) {
        Preconditions.u(r3, "use Optional.orNull() instead of Optional.or(null)");
        return this.f35765a;
    }

    @Override // com.google.common.base.Optional
    public Object k() {
        return this.f35765a;
    }

    public String toString() {
        return "Optional.of(" + this.f35765a + ")";
    }
}
