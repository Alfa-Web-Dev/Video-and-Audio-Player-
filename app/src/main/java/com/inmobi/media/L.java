package com.inmobi.media;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f46940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f46941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f46942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f46943d;

    public L(RectF r3, RectF r4, RectF r5, RectF r6) {
        this.f46940a = r3;
        this.f46941b = r4;
        this.f46942c = r5;
        this.f46943d = r6;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof L) == true) goto L8;
        return false;
    L8:
        L r6 = (L) r5;
        if (Intrinsics.c(this.f46940a, r6.f46940a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f46941b, r6.f46941b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f46942c, r6.f46942c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f46943d, r6.f46943d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        RectF r3 = this.f46940a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        RectF r7 = this.f46941b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        RectF r10 = this.f46942c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        RectF r13 = this.f46943d;
        if (r13 == null) goto L19;
        r4 = r13.hashCode();
    L19:
        return r12 + r4;
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "CurvedEdges(topLeft=" + this.f46940a + ", topRight=" + this.f46941b + ", bottomLeft=" + this.f46942c + ", bottomRight=" + this.f46943d + ")";
    }
}
