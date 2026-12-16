package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.gl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2946gl {
    public static final boolean a(Ne r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.c();
        if (200 <= r4) goto L5;
        return false;
    L5:
        if (r4 < 400) goto L7;
        return false;
    L7:
        if (r3.e() != null) goto L13;
        return true;
    L13:
        return false;
    }
}
