package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2786ag {
    public static final boolean a(Xf r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.f47709b;
        if (400 <= r4) goto L5;
    L7:
        if (r4 <= 0) goto L14;
        String r5 = r3.f47710c;
        if (r5 != null) goto L11;
        return true;
    L11:
        if (r5.length() != 0) goto L17;
        return true;
    L17:
        return false;
    L14:
        return false;
    L5:
        if (r4 >= 600) goto L7;
        return false;
    }
}
