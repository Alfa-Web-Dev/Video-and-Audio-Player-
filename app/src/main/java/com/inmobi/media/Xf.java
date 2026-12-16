package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Xf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rf f47708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f47711d;

    public Xf(Rf r4, int r5, String r6) {
        long r3 = System.currentTimeMillis();
        Intrinsics.h(r4, "ping");
        this.f47708a = r4;
        this.f47709b = r5;
        this.f47710c = r6;
        this.f47711d = r3;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Xf) == true) goto L8;
        return false;
    L8:
        Xf r9 = (Xf) r8;
        if (Intrinsics.c(this.f47708a, r9.f47708a) == true) goto L12;
        return false;
    L12:
        if (this.f47709b == r9.f47709b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f47710c, r9.f47710c) == true) goto L18;
        return false;
    L18:
        if (this.f47711d == r9.f47711d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f47708a.hashCode() * 31;
        int r4 = AbstractC2917fi.a(this.f47709b, r3, 31);
        String r5 = this.f47710c;
        if (r5 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = Long.hashCode(this.f47711d);
        return r7 + ((r4 + r6) * 31);
    L5:
        r6 = r5.hashCode();
        goto L6
    }

    public final String toString() {
        return "PingResult(ping=" + this.f47708a + ", statusCode=" + this.f47709b + ", error=" + this.f47710c + ", timestamp=" + this.f47711d + ")";
    }
}
