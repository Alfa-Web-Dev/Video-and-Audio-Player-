package com.bytedance.adsdk.nf.jdl;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class no implements yfq<Integer> {
    public static final no qam = null;

    static {
        qam = new no();
    }

    private no() {
    }

    @Override // com.bytedance.adsdk.nf.jdl.yfq
    public /* synthetic */ Integer nf(JsonReader r3, float r4) throws IOException {
        return qam(r3, r4);
    }

    public Integer qam(JsonReader r11, float r12) throws IOException {
        if (r11.peek() != JsonToken.BEGIN_ARRAY) goto L5;
        boolean r13 = true;
    L6:
        if (r13 == false) goto L8;
        r11.beginArray();
    L8:
        double r3 = r11.nextDouble();
        double r4 = r11.nextDouble();
        double r5 = r11.nextDouble();
        if (r11.peek() != JsonToken.NUMBER) goto L11;
        double r6 = r11.nextDouble();
    L12:
        if (r13 == false) goto L15;
        r11.endArray();
    L15:
        if (r3 > 1.0d) goto L24;
        if (r4 > 1.0d) goto L24;
        if (r5 > 1.0d) goto L24;
        r3 = r3 * 255.0d;
        r4 = r4 * 255.0d;
        r5 = r5 * 255.0d;
        if (r6 > 1.0d) goto L24;
        r6 = r6 * 255.0d;
    L24:
        return Integer.valueOf(Color.argb((int) r6, (int) r3, (int) r4, (int) r5));
    L11:
        r6 = 1.0d;
        goto L12
    L5:
        r13 = false;
        goto L6
    }
}
