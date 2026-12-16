package com.pgl.ssdk.ces.out;

import androidx.media3.extractor.ts.TsExtractor;
import com.pgl.ssdk.av;
import com.pgl.ssdk.ces.a;

/* JADX INFO: loaded from: classes5.dex */
public class PglSupport {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f58728a;

    static {
        av.b("nms");
    }

    public PglSupport() {
    }

    public static String getBootid() {
        String r3 = f58728a;
        if (r3 == null) goto L14;
        return r3;
    L14:
        if (av.a("nms") == false) goto L11;
        String r4 = (String) a.meta(TsExtractor.TS_STREAM_TYPE_AC4, null, null);     // Catch: Throwable -> L13
        if (r4 == null) goto L16;
        f58728a = r4;     // Catch: Throwable -> L13
        return r4;
    L16:
        return "";
    L11:
        return "";
    L17:
        return "";
    }
}
