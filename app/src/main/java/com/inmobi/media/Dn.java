package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
public final class Dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f46458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46459b;

    public Dn(CoroutineScope r3, int r4) {
        Intrinsics.h(r3, "coroutineScope");
        this.f46458a = r3;
        this.f46459b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Dn) == true) goto L8;
        return false;
    L8:
        Dn r6 = (Dn) r5;
        if (Intrinsics.c(this.f46458a, r6.f46458a) == true) goto L12;
        return false;
    L12:
        if (this.f46459b == r6.f46459b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f46458a.hashCode() * 31;
        return Integer.hashCode(this.f46459b) + r3;
    }

    public final String toString() {
        return "ViewabilityTrackerConfig(coroutineScope=" + this.f46458a + ", impressionMinDuration=" + this.f46459b + ")";
    }
}
