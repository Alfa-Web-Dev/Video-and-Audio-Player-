package com.bytedance.adsdk.nf.jdl;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class gow {
    static com.bytedance.adsdk.nf.lej.nf.xi qam(JsonReader r7) throws IOException {
        String r3 = null;
        com.bytedance.adsdk.nf.lej.nf.xi.qam r4 = null;
        boolean r5 = false;
    L4:
        if (r7.hasNext() == false) goto L26;
        String r6 = r7.nextName();
        r6.getClass();
        byte r8 = -1;
        switch(r6.hashCode()) {
            case 3324: goto L17;
            case 3488: goto L13;
            case 3519: goto L9;
            default: goto L20;
        };
    L20:
        switch(r8) {
            case 0: goto L24;
            case 1: goto L23;
            case 2: goto L22;
            default: goto L21;
        };
    L22:
        r3 = r7.nextString();
        goto L4
    L23:
        r4 = com.bytedance.adsdk.nf.lej.nf.xi.qam.qam(r7.nextInt());
        goto L4
    L24:
        r5 = r7.nextBoolean();
        goto L4
    L21:
        r7.skipValue();
        goto L4
    L9:
        if (r6.equals("nm") == false) goto L20;
        r8 = 2;
        goto L20
    L13:
        if (r6.equals("mm") == false) goto L20;
        r8 = 1;
        goto L20
    L17:
        if (r6.equals("hd") == false) goto L20;
        r8 = 0;
        goto L20
    L26:
        return new com.bytedance.adsdk.nf.lej.nf.xi(r3, r4, r5);
    }
}
