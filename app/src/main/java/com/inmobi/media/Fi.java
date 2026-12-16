package com.inmobi.media;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Fi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Yj f46569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f46570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f46571c;

    public Fi(Yj r3, double r4, List r5) {
        Intrinsics.h(r3, "telemetryConfigMetaData");
        Intrinsics.h(r5, "samplingEvents");
        this.f46569a = r3;
        this.f46570b = r4;
        this.f46571c = r5;
        Intrinsics.g(Fi.class.getSimpleName(), "getSimpleName(...)");
    }

    public final boolean a(String r4, Map r5) {
        Intrinsics.h(r5, "keyValueMap");
        Intrinsics.h(r4, "eventType");
        Yj r3 = this.f46569a;
        if (r3.f47771e == false) goto L8;
        if (r3.f47772f.contains(r4) == true) goto L8;
        return false;
    L8:
        if (r5.isEmpty() == false) goto L10;
        return true;
    L10:
        if (Intrinsics.c(r4, "AssetDownloaded") == true) goto L12;
        return true;
    L12:
        if (r5.containsKey("assetType") == true) goto L14;
        return true;
    L14:
        if (Intrinsics.c("image", r5.get("assetType")) == false) goto L20;
        if (this.f46569a.f47768b == true) goto L20;
        Wj r6 = Wj.f47662a;
        return false;
    L20:
        if (Intrinsics.c("gif", r5.get("assetType")) == false) goto L26;
        if (this.f46569a.f47769c == true) goto L26;
        Wj r7 = Wj.f47662a;
        return false;
    L26:
        if (Intrinsics.c("video", r5.get("assetType")) == true) goto L28;
        return true;
    L28:
        if (this.f46569a.f47770d == true) goto L36;
        Wj r8 = Wj.f47662a;
        return false;
    L36:
        return true;
    }

    public final int a(String r5) {
        Intrinsics.h(r5, "eventType");
        if (this.f46571c.contains(r5) == true) goto L5;
        return 1;
    L5:
        if (this.f46570b >= this.f46569a.f47773g) goto L8;
        Wj r6 = Wj.f47662a;
        return 2;
    L8:
        Wj r7 = Wj.f47662a;
        return 0;
    }
}
