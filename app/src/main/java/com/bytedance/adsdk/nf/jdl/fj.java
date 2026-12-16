package com.bytedance.adsdk.nf.jdl;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class fj implements yfq<com.bytedance.adsdk.nf.no.lej> {
    public static final fj qam = null;

    static {
        qam = new fj();
    }

    private fj() {
    }

    @Override // com.bytedance.adsdk.nf.jdl.yfq
    public /* synthetic */ com.bytedance.adsdk.nf.no.lej nf(JsonReader r3, float r4) throws IOException {
        return qam(r3, r4);
    }

    public com.bytedance.adsdk.nf.no.lej qam(JsonReader r5, float r6) throws IOException {
        if (r5.peek() != JsonToken.BEGIN_ARRAY) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        r5.beginArray();
    L8:
        float r4 = (float) r5.nextDouble();
        float r7 = (float) r5.nextDouble();
    L10:
        if (r5.hasNext() == false) goto L12;
        r5.skipValue();
        goto L10
    L12:
        if (r3 == false) goto L15;
        r5.endArray();
    L15:
        return new com.bytedance.adsdk.nf.no.lej((r4 / 100.0f) * r6, (r7 / 100.0f) * r6);
    L5:
        r3 = false;
        goto L6
    }
}
