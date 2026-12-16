package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3044kk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Yj f48601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f48602b;

    public C3044kk(Yj r3, double r4) {
        Intrinsics.h(r3, "telemetryConfigMetaData");
        this.f48601a = r3;
        this.f48602b = r4;
    }

    public final int a(String r5) {
        Intrinsics.h(r5, "eventType");
        if (this.f48602b >= this.f48601a.f47773g) goto L6;
        Wj r6 = Wj.f47662a;
        return 2;
    L6:
        return 0;
    }
}
