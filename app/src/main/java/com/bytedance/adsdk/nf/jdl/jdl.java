package com.bytedance.adsdk.nf.jdl;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class jdl {
    private static com.bytedance.adsdk.nf.lej.nf.qam nf(JsonReader r5, com.bytedance.adsdk.nf.no r6) throws IOException {
        r5.beginObject();
        com.bytedance.adsdk.nf.lej.nf.qam r3 = null;
    L3:
        boolean r4 = false;
    L5:
        if (r5.hasNext() == false) goto L17;
        String r7 = r5.nextName();
        r7.getClass();
        if (r7.equals("v") == false) goto L9;
        if (r4 == true) goto L15;
        r5.skipValue();
        goto L5
    L15:
        r3 = new com.bytedance.adsdk.nf.lej.nf.qam(sh.qam(r5, r6));
        goto L5
    L9:
        if (r7.equals("ty") == false) goto L10;
        if (r5.nextInt() != 0) goto L3;
        r4 = true;
        goto L5
    L10:
        r5.skipValue();
        goto L5
    L17:
        r5.endObject();
        return r3;
    }

    static com.bytedance.adsdk.nf.lej.nf.qam qam(JsonReader r3, com.bytedance.adsdk.nf.no r4) throws IOException {
        com.bytedance.adsdk.nf.lej.nf.qam r5 = null;
    L4:
        if (r3.hasNext() == false) goto L15;
        String r6 = r3.nextName();
        r6.getClass();
        if (r6.equals("ef") == false) goto L7;
        r3.beginArray();
    L10:
        if (r3.hasNext() == false) goto L14;
        com.bytedance.adsdk.nf.lej.nf.qam r7 = nf(r3, r4);
        if (r7 == null) goto L10;
        r5 = r7;
        goto L10
    L14:
        r3.endArray();
        goto L4
    L7:
        r3.skipValue();
        goto L4
    L15:
        return r5;
    }
}
