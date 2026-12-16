package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class HostAndPort implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37715b;

    public boolean d() {
        if (this.f37715b < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HostAndPort) == false) goto L12;
        HostAndPort r6 = (HostAndPort) r5;
        if (Objects.a(this.f37714a, r6.f37714a) == false) goto L12;
        if (this.f37715b != r6.f37715b) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return Objects.b(new Object[]{this.f37714a, Integer.valueOf(this.f37715b)});
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder(this.f37714a.length() + 8);
        if (this.f37714a.indexOf(58) < 0) goto L5;
        r3.append('[');
        r3.append(this.f37714a);
        r3.append(']');
    L7:
        if (d() == false) goto L10;
        r3.append(':');
        r3.append(this.f37715b);
    L10:
        return r3.toString();
    L5:
        r3.append(this.f37714a);
        goto L7
    }
}
