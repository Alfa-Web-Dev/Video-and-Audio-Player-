package com.inmobi.media;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class E6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f46479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F6 f46480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f46481c;

    public E6(float r3, F6 r4, ArrayList r5) {
        this.f46479a = r3;
        this.f46480b = r4;
        this.f46481c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof E6) == true) goto L8;
        return false;
    L8:
        E6 r6 = (E6) r5;
        if (Float.compare(this.f46479a, r6.f46479a) == 0) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f46480b, r6.f46480b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f46481c, r6.f46481c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = Float.hashCode(this.f46479a) * 31;
        F6 r4 = this.f46480b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        ArrayList r8 = this.f46481c;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "ExposureMetrics(exposedPercentage=" + this.f46479a + ", visibleRectangle=" + this.f46480b + ", occlusionRectangles=" + this.f46481c + ")";
    }
}
