package com.bytedance.adsdk.nf.jdl;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class szh {
    static com.bytedance.adsdk.nf.qam.nf.xi qam(JsonReader r7, com.bytedance.adsdk.nf.no r8) throws IOException {
        if (r7.peek() != JsonToken.BEGIN_OBJECT) goto L6;
        boolean r3 = true;
    L5:
        boolean r5 = r3;
        return new com.bytedance.adsdk.nf.qam.nf.xi(r8, vpf.qam(r7, r8, com.bytedance.adsdk.nf.wc.wc.qam(), xb.qam, r5, false));
    L6:
        r3 = false;
        goto L5
    }
}
