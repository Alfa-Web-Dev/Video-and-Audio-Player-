package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2888ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48219b;

    public C2888ef(String r3, String r4) {
        Intrinsics.h(r3, "hyperId");
        Intrinsics.h("i6i", "sspId");
        Intrinsics.h(r4, "spHost");
        Intrinsics.h("inmobi", "pubId");
        this.f48218a = r3;
        this.f48219b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C2888ef) == true) goto L8;
        return false;
    L8:
        C2888ef r6 = (C2888ef) r5;
        if (Intrinsics.c(this.f48218a, r6.f48218a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c("i6i", "i6i") == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f48219b, r6.f48219b) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c("inmobi", "inmobi") == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        return ((this.f48219b.hashCode() + (((this.f48218a.hashCode() * 31) + 102684) * 31)) * 31) - 1183962098;
    }

    public final String toString() {
        return "NovatiqData(hyperId=" + this.f48218a + ", sspId=i6i, spHost=" + this.f48219b + ", pubId=inmobi)";
    }
}
