package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f54832a = "com.mbridge.msdk.mbnative.controller.e";

    static {
    }

    public static void a(Context r3, String r4) {
        if (r3 == null) goto L16;
        n r5 = n.a(g.a(r3));     // Catch: Exception -> L11
        if (TextUtils.isEmpty(r4) == true) goto L17;
        if (r5 != null) goto L8;
        return;
    L8:
        if (r5.d() <= 0) goto L19;
        List<com.mbridge.msdk.foundation.entity.n> r6 = r5.a("m_download_end");     // Catch: Exception -> L11
        List<com.mbridge.msdk.foundation.entity.n> r7 = r5.a("2000021");     // Catch: Exception -> L11
        List<com.mbridge.msdk.foundation.entity.n> r8 = r5.a("m_download_end");     // Catch: Exception -> L11
        o.e(r7);     // Catch: Exception -> L11
        o.a(r6);     // Catch: Exception -> L11
        o.b(r8);     // Catch: Exception -> L11
        return;
    L19:
        return;
    L17:
        return;
    L11:
        e = move-exception;
        q0.b(f54832a, e.getMessage());
        return;
    }
}
