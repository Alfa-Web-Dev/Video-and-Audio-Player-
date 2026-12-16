package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
final class Absent<T> extends Optional<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Absent f35340a = null;
    private static final long serialVersionUID = 0;

    static {
        f35340a = new Absent();
    }

    private Absent() {
    }

    private Object readResolve() {
        return f35340a;
    }

    @Override // com.google.api.client.repackaged.com.google.common.base.Optional
    public Object d() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.api.client.repackaged.com.google.common.base.Optional
    public boolean g() {
        return false;
    }

    public int hashCode() {
        return 1502476572;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
