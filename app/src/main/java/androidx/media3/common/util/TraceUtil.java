package androidx.media3.common.util;

import android.os.Trace;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TraceUtil {
    private TraceUtil() {
    }

    public static void beginSection(String r3) {
        Trace.beginSection(r3);
    }

    public static void endSection() {
        Trace.endSection();
    }
}
