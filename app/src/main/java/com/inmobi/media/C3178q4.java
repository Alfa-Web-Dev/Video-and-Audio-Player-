package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.q4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3178q4 extends AbstractC3153p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Config f49046b;

    public C3178q4(int r3, Config r4) {
        Intrinsics.h(r4, "config");
        this.f49045a = r3;
        this.f49046b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C3178q4) == true) goto L8;
        return false;
    L8:
        C3178q4 r6 = (C3178q4) r5;
        if (this.f49045a == r6.f49045a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f49046b, r6.f49046b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f49045a) * 31;
        return this.f49046b.hashCode() + r3;
    }

    public final String toString() {
        return "ConfigSuccess(statusCode=" + this.f49045a + ", config=" + this.f49046b + ")";
    }
}
