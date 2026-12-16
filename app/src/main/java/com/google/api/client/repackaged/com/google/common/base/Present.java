package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
final class Present<T> extends Optional<T> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35412a;

    @Override // com.google.api.client.repackaged.com.google.common.base.Optional
    public Object d() {
        return this.f35412a;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Present) == true) goto L5;
        return false;
    L5:
        return this.f35412a.equals(((Present) r3).f35412a);
    }

    @Override // com.google.api.client.repackaged.com.google.common.base.Optional
    public boolean g() {
        return true;
    }

    public int hashCode() {
        return this.f35412a.hashCode() + 1502476572;
    }

    public String toString() {
        return "Optional.of(" + this.f35412a + ")";
    }
}
