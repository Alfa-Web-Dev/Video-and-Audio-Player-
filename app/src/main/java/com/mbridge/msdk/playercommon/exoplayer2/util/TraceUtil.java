package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.annotation.TargetApi;
import android.os.Trace;

/* JADX INFO: loaded from: classes5.dex */
public final class TraceUtil {
    private TraceUtil() {
    }

    public static void beginSection(String r3) {
        if (Util.SDK_INT < 18) goto L6;
        beginSectionV18(r3);
        return;
    }

    @TargetApi(18)
    private static void beginSectionV18(String r3) {
        Trace.beginSection(r3);
    }

    public static void endSection() {
        if (Util.SDK_INT < 18) goto L6;
        endSectionV18();
        return;
    }

    @TargetApi(18)
    private static void endSectionV18() {
        Trace.endSection();
    }
}
