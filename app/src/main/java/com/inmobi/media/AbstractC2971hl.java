package com.inmobi.media;

import android.os.Build;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2971hl {
    public static final C3403z5 a(List r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.size() == 2) goto L7;
        return new C3403z5(0, 0);
    L7:
        return new C3403z5(((Number) r3.get(0)).intValue(), ((Number) r3.get(1)).intValue());
    }

    public static final String a(String r3) {
        Intrinsics.h(r3, "url");
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return i0.e8.a(r3, Charset.defaultCharset());
    L7:
        return URLEncoder.encode(r3);
    }
}
