package com.inmobi.media;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Ra extends Sa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f47354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47357d;

    public Ra(Activity r3, String r4, String r5, boolean r6) {
        Intrinsics.h(r3, "activity");
        Intrinsics.h(r4, "finalUrl");
        Intrinsics.h(r5, "callerId");
        this.f47354a = r3;
        this.f47355b = r4;
        this.f47356c = r5;
        this.f47357d = r6;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Ra) == true) goto L8;
        return false;
    L8:
        Ra r6 = (Ra) r5;
        if (Intrinsics.c(this.f47354a, r6.f47354a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f47355b, r6.f47355b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f47356c, r6.f47356c) == true) goto L18;
        return false;
    L18:
        if (this.f47357d == r6.f47357d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f47354a.hashCode() * 31;
        int r4 = (this.f47355b.hashCode() + r3) * 31;
        int r5 = (this.f47356c.hashCode() + r4) * 31;
        return Boolean.hashCode(this.f47357d) + r5;
    }

    public final String toString() {
        return "Valid(activity=" + this.f47354a + ", finalUrl=" + this.f47355b + ", callerId=" + this.f47356c + ", overlay=" + this.f47357d + ")";
    }
}
