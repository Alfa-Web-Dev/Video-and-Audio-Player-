package com.mbridge.msdk.foundation.same.net.wrapper;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;

/* JADX INFO: loaded from: classes5.dex */
public class a extends c {
    public a(Context r3) {
        super(r3);
    }

    @Override // com.mbridge.msdk.foundation.same.net.wrapper.c
    public void addExtraParams(String r4, e r5) {
        int r3 = v0.a();     // Catch: Throwable -> L8 Exception -> L10
        String r6 = v0.c();     // Catch: Throwable -> L8 Exception -> L10
        if (r5 == null) goto L12;
        r5.a("misk_spt", String.valueOf(r3));     // Catch: Throwable -> L8 Exception -> L10
        if (TextUtils.isEmpty(r6) == true) goto L12;
        r5.a("misk_spt_det", r6);     // Catch: Throwable -> L8 Exception -> L10
    L12:
        super.addExtraParams(r4, r5);
        return;
    L10:
        e = move-exception;
        q0.a("CampaignRequest", e.getMessage());     // Catch: Throwable -> L8
        super.addExtraParams(r4, r5);
        return;
    L8:
        th = move-exception;
        super.addExtraParams(r4, r5);
        throw th;
    }
}
