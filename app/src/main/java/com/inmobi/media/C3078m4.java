package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.m4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3078m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Config f48709b;

    public C3078m4(String r3, Config r4) {
        Intrinsics.h(r3, "url");
        Intrinsics.h(r4, "availableConfig");
        this.f48708a = r3;
        this.f48709b = r4;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof C3078m4) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f48709b.getType(), ((C3078m4) r4).f48709b.getType()) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f48709b.getType().hashCode();
    }
}
