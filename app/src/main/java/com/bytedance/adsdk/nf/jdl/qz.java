package com.bytedance.adsdk.nf.jdl;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class qz implements yfq<Integer> {
    public static final qz qam = null;

    static {
        qam = new qz();
    }

    private qz() {
    }

    @Override // com.bytedance.adsdk.nf.jdl.yfq
    public /* synthetic */ Integer nf(JsonReader r3, float r4) throws IOException {
        return qam(r3, r4);
    }

    public Integer qam(JsonReader r3, float r4) throws IOException {
        return Integer.valueOf(Math.round(bb.nf(r3) * r4));
    }
}
