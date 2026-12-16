package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.xk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3368xk {
    public static int a(String r4) {
        if (StringsKt.a0(r4, "track_", false, 2, null) == false) goto L9;
        r4 = r4.substring(6);
        Intrinsics.g(r4, "substring(...)");
    L9:
        return Integer.parseInt(r4);
    L7:
        return -1;
    }
}
