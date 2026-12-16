package com.mbridge.msdk.foundation.same.report;

import com.mbridge.msdk.tracker.network.q;
import com.mbridge.msdk.tracker.network.v;
import com.mbridge.msdk.tracker.w;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
public class n extends w {
    public n() {
    }

    @Override // com.mbridge.msdk.tracker.w
    protected v<String> a(q r4) {
        String r3 = new String(r4.f57074b, com.mbridge.msdk.tracker.network.toolbox.f.a(r4.f57075c));     // Catch: UnsupportedEncodingException -> L4
    L6:
        return v.a(r3, com.mbridge.msdk.tracker.network.toolbox.f.a(r4));
    L4:
        r3 = new String(r4.f57074b);
        goto L6
    }
}
