package com.facebook.ads.redexgen.X;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AbstractC05650q extends C1q {
    public static final int A05(int r3) {
        if (r3 >= 0) goto L5;
        return r3;
    L5:
        if (r3 >= 3) goto L8;
        return r3 + 1;
    L8:
        if (r3 < 1073741824) goto L12;
        return Integer.MAX_VALUE;
    L12:
        return (int) ((r3 / 0.75f) + 1.0f);
    }
}
