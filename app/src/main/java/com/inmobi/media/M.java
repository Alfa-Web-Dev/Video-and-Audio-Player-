package com.inmobi.media;

import android.graphics.RectF;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f47027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f47028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f47030d;

    public M(RectF r3, ArrayList r4, int r5, int r6) {
        Intrinsics.h(r3, "visibleRect");
        Intrinsics.h(r4, "obstructions");
        this.f47027a = r3;
        this.f47028b = r4;
        this.f47029c = r5;
        this.f47030d = r6;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof M) == true) goto L8;
        return false;
    L8:
        M r6 = (M) r5;
        if (Intrinsics.c(this.f47027a, r6.f47027a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f47028b, r6.f47028b) == true) goto L15;
        return false;
    L15:
        if (this.f47029c == r6.f47029c) goto L18;
        return false;
    L18:
        if (this.f47030d == r6.f47030d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f47027a.hashCode() * 31;
        int r4 = (this.f47028b.hashCode() + r3) * 31;
        int r5 = AbstractC2917fi.a(this.f47029c, r4, 31);
        return Integer.hashCode(this.f47030d) + r5;
    }

    public final String toString() {
        return "ExposureInputData(visibleRect=" + this.f47027a + ", obstructions=" + this.f47028b + ", screenWidth=" + this.f47029c + ", screenHeight=" + this.f47030d + ")";
    }
}
