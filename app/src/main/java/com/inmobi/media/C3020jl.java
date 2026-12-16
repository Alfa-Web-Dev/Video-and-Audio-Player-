package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3020jl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Config f48538b;

    public C3020jl(int r3, Config r4) {
        Intrinsics.h(r4, "config");
        this.f48537a = r3;
        this.f48538b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C3020jl) == true) goto L8;
        return false;
    L8:
        C3020jl r6 = (C3020jl) r5;
        if (this.f48537a == r6.f48537a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f48538b, r6.f48538b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f48537a) * 31;
        return this.f48538b.hashCode() + r3;
    }

    public final String toString() {
        return "ValidatedConfigResponseModel(configResponseCode=" + this.f48537a + ", config=" + this.f48538b + ")";
    }
}
