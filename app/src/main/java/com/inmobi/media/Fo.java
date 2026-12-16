package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Fo extends C2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f46599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f46600b;

    public /* synthetic */ Fo(Map r3, ArrayList r4, int r5) {
        if ((r5 & 1) == 0) goto L5;
        r3 = MapsKt.j();
    L5:
        List r6 = r4;
        if ((r5 & 2) == 0) goto L8;
        r6 = CollectionsKt.n();
    L8:
        this(r3, r6);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Fo) == true) goto L8;
        return false;
    L8:
        Fo r6 = (Fo) r5;
        if (Intrinsics.c(this.f46599a, r6.f46599a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f46600b, r6.f46600b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f46599a.hashCode() * 31;
        return this.f46600b.hashCode() + r3;
    }

    public final String toString() {
        return "WithExtras(macros=" + this.f46599a + ", trackers=" + this.f46600b + ")";
    }

    public Fo(Map r3, List r4) {
        Intrinsics.h(r3, "macros");
        Intrinsics.h(r4, "trackers");
        this.f46599a = r3;
        this.f46600b = r4;
    }
}
