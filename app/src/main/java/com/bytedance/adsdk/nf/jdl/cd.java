package com.bytedance.adsdk.nf.jdl;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class cd {
    static com.bytedance.adsdk.nf.lej.lej qam(JsonReader r7) throws IOException {
        r7.beginObject();
        String r3 = null;
        String r4 = null;
        float r5 = 0.0f;
        String r6 = null;
    L4:
        if (r7.hasNext() == false) goto L30;
        String r8 = r7.nextName();
        r8.getClass();
        byte r9 = -1;
        switch(r8.hashCode()) {
            case -1866931350: goto L21;
            case -1408684838: goto L17;
            case -1294566165: goto L13;
            case 96619537: goto L9;
            default: goto L24;
        };
    L24:
        switch(r9) {
            case 0: goto L29;
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L26;
            default: goto L25;
        };
    L26:
        r6 = r7.nextString();
        goto L4
    L27:
        r4 = r7.nextString();
        goto L4
    L28:
        r5 = (float) r7.nextDouble();
        goto L4
    L29:
        r3 = r7.nextString();
        goto L4
    L25:
        r7.skipValue();
        goto L4
    L9:
        if (r8.equals("fName") == false) goto L24;
        r9 = 3;
        goto L24
    L13:
        if (r8.equals("fStyle") == false) goto L24;
        r9 = 2;
        goto L24
    L17:
        if (r8.equals("ascent") == false) goto L24;
        r9 = 1;
        goto L24
    L21:
        if (r8.equals("fFamily") == false) goto L24;
        r9 = 0;
        goto L24
    L30:
        r7.endObject();
        return new com.bytedance.adsdk.nf.lej.lej(r3, r6, r4, r5);
    }
}
