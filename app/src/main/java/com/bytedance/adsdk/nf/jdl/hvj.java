package com.bytedance.adsdk.nf.jdl;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class hvj implements yfq<PointF> {
    public static final hvj qam = null;

    static {
        qam = new hvj();
    }

    private hvj() {
    }

    @Override // com.bytedance.adsdk.nf.jdl.yfq
    public /* synthetic */ PointF nf(JsonReader r3, float r4) throws IOException {
        return qam(r3, r4);
    }

    public PointF qam(JsonReader r5, float r6) throws IOException {
        JsonToken r3 = r5.peek();
        if (r3 != JsonToken.BEGIN_ARRAY) goto L7;
        return bb.nf(r5, r6);
    L7:
        if (r3 != JsonToken.BEGIN_OBJECT) goto L11;
        return bb.nf(r5, r6);
    L11:
        if (r3 != JsonToken.NUMBER) goto L18;
        PointF r4 = new PointF(((float) r5.nextDouble()) * r6, ((float) r5.nextDouble()) * r6);
    L14:
        if (r5.hasNext() == false) goto L16;
        r5.skipValue();
        goto L14
    L16:
        return r4;
    L18:
        throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(String.valueOf(r3)));
    }
}
