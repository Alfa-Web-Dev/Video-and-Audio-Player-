package com.bytedance.adsdk.nf.jdl;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class oe implements yfq<Float> {
    public static final oe qam = null;

    static {
        qam = new oe();
    }

    private oe() {
    }

    @Override // com.bytedance.adsdk.nf.jdl.yfq
    public /* synthetic */ Float nf(JsonReader r3, float r4) throws IOException {
        return qam(r3, r4);
    }

    public Float qam(JsonReader r3, float r4) throws IOException {
        return Float.valueOf(bb.nf(r3) * r4);
    }
}
