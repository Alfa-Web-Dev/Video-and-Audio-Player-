package com.unity3d.ads.core.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"countBlackPixelRatio", "", "pixels", "", "threshold", "", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebViewScreenCaptureKt {
    public static final double countBlackPixelRatio(@NotNull int[] r6, int r7) {
        Intrinsics.h(r6, "pixels");
        if (r6.length != 0) goto L6;
        return 0.0d;
    L6:
        int r3 = r6.length;
        int r4 = 0;
        int r5 = 0;
    L7:
        if (r4 >= r3) goto L15;
        int r8 = r6[r4];
        int r9 = (r8 >> 16) & 255;
        int r10 = (r8 >> 8) & 255;
        int r11 = r8 & 255;
        if (r9 >= r7) goto L13;
        if (r10 >= r7) goto L13;
        if (r11 >= r7) goto L13;
        r5 = r5 + 1;
    L13:
        r4 = r4 + 1;
        goto L7
    L15:
        return ((double) r5) / ((double) r6.length);
    }
}
