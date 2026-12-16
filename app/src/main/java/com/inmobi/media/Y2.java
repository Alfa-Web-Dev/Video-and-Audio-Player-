package com.inmobi.media;

import android.content.ContentValues;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Y2 {
    public static final ContentValues a(S2 r3) {
        Intrinsics.h(r3, "<this>");
        ContentValues r4 = new ContentValues();
        r4.put("id", Integer.valueOf(r3.f47387a));
        r4.put("url", r3.f47388b);
        r4.put("pending_attempts", Integer.valueOf(r3.f47392f));
        r4.put("ts", Long.valueOf(r3.f47393g));
        r4.put("created_ts", Long.valueOf(r3.f47394h));
        r4.put("follow_redirect", Boolean.valueOf(r3.f47390d));
        r4.put("ping_in_webview", Boolean.valueOf(r3.f47391e));
        Map r5 = r3.f47389c;
        if (r5 != null) goto L5;
    L11:
        return r4;
    L5:
        if (r5.isEmpty() == true) goto L11;
        Map r6 = r3.f47389c;     // Catch: Exception -> L9
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");     // Catch: Exception -> L9
        String r7 = new JSONObject(r6).toString();     // Catch: Exception -> L9
    L10:
        Intrinsics.e(r7);
        r4.put("track_extras", r7);
    L9:
        r7 = "";
        goto L10
    }
}
