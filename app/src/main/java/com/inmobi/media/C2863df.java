package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2863df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f48147a;

    public C2863df(Map r3) {
        Intrinsics.h(r3, "requestParams");
        this.f48147a = r3;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof C2863df) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f48147a, ((C2863df) r4).f48147a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f48147a.hashCode();
    }

    public final String toString() {
        return "NovatiqAdData(requestParams=" + this.f48147a + ")";
    }
}
