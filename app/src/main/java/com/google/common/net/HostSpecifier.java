package com.google.common.net;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class HostSpecifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37716a;

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof HostSpecifier) == true) goto L8;
        return false;
    L8:
        return this.f37716a.equals(((HostSpecifier) r3).f37716a);
    }

    public int hashCode() {
        return this.f37716a.hashCode();
    }

    public String toString() {
        return this.f37716a;
    }
}
