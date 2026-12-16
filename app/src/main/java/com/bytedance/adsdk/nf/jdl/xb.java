package com.bytedance.adsdk.nf.jdl;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class xb implements yfq<PointF> {
    public static final xb qam = null;

    static {
        qam = new xb();
    }

    private xb() {
    }

    @Override // com.bytedance.adsdk.nf.jdl.yfq
    public /* synthetic */ PointF nf(JsonReader r3, float r4) throws IOException {
        return qam(r3, r4);
    }

    public PointF qam(JsonReader r3, float r4) throws IOException {
        return bb.nf(r3, r4);
    }
}
