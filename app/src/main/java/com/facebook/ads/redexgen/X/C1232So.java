package com.facebook.ads.redexgen.X;

import android.media.MediaCodecInfo;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.So, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1232So {
    public static int A00(MediaCodecInfo.VideoCapabilities r3, int r4, int r5, double r6) {
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> r7 = r3.getSupportedPerformancePoints();
        if (r7 != null) goto L5;
        return 0;
    L5:
        if (r7.isEmpty() == false) goto L7;
        return 0;
    L7:
        if (C1234Sq.A08() == true) goto L23;
        MediaCodecInfo.VideoCapabilities.PerformancePoint r8 = new MediaCodecInfo.VideoCapabilities.PerformancePoint(r4, r5, (int) r6);
        int r9 = 0;
    L12:
        if (r9 >= r7.size()) goto L18;
        if (r7.get(r9).covers(r8) == true) goto L15;
        r9 = r9 + 1;
        goto L12
    L15:
        return 2;
    L18:
        return 1;
    L23:
        return 0;
    }
}
