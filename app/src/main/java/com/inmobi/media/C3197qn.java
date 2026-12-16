package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3197qn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f49111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f49112b;

    public C3197qn(G r4) {
        Intrinsics.h(r4, "adContext");
        this.f49111a = r4;
        boolean[] r3 = new boolean[5];
        int r5 = 0;
    L3:
        if (r5 >= 5) goto L5;
        r3[r5] = false;
        r5 = r5 + 1;
        goto L3
    L5:
        this.f49112b = r3;
    }
}
