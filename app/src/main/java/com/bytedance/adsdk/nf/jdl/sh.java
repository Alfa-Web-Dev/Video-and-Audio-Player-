package com.bytedance.adsdk.nf.jdl;

import android.util.JsonReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    static com.bytedance.adsdk.nf.lej.qam.qgq jdl(JsonReader r3, com.bytedance.adsdk.nf.no r4) throws IOException {
        return new com.bytedance.adsdk.nf.lej.qam.qgq(qam(r3, com.bytedance.adsdk.nf.wc.wc.qam(), r4, ouv.qam));
    }

    static com.bytedance.adsdk.nf.lej.qam.wc lej(JsonReader r4, com.bytedance.adsdk.nf.no r5) throws IOException {
        return new com.bytedance.adsdk.nf.lej.qam.wc(jgs.qam(r4, r5, com.bytedance.adsdk.nf.wc.wc.qam(), hvj.qam, true));
    }

    static com.bytedance.adsdk.nf.lej.qam.sh nf(JsonReader r3, com.bytedance.adsdk.nf.no r4) throws IOException {
        return new com.bytedance.adsdk.nf.lej.qam.sh(qam(r3, r4, qz.qam));
    }

    static com.bytedance.adsdk.nf.lej.qam.qam no(JsonReader r3, com.bytedance.adsdk.nf.no r4) throws IOException {
        return new com.bytedance.adsdk.nf.lej.qam.qam(qam(r3, r4, no.qam));
    }

    public static com.bytedance.adsdk.nf.lej.qam.nf qam(JsonReader r3, com.bytedance.adsdk.nf.no r4) throws IOException {
        return qam(r3, r4, true);
    }

    static com.bytedance.adsdk.nf.lej.qam.no sh(JsonReader r3, com.bytedance.adsdk.nf.no r4) throws IOException {
        return new com.bytedance.adsdk.nf.lej.qam.no(qam(r3, r4, fj.qam));
    }

    static com.bytedance.adsdk.nf.lej.qam.nih wc(JsonReader r3, com.bytedance.adsdk.nf.no r4) throws IOException {
        return new com.bytedance.adsdk.nf.lej.qam.nih(qam(r3, com.bytedance.adsdk.nf.wc.wc.qam(), r4, xi.qam));
    }

    public static com.bytedance.adsdk.nf.lej.qam.nf qam(JsonReader r3, com.bytedance.adsdk.nf.no r4, boolean r5) throws IOException {
        if (r5 == false) goto L5;
        float r6 = com.bytedance.adsdk.nf.wc.wc.qam();
    L7:
        return new com.bytedance.adsdk.nf.lej.qam.nf(qam(r3, r6, r4, oe.qam));
    L5:
        r6 = 1.0f;
        goto L7
    }

    static com.bytedance.adsdk.nf.lej.qam.lej qam(JsonReader r3, com.bytedance.adsdk.nf.no r4, int r5) throws IOException {
        return new com.bytedance.adsdk.nf.lej.qam.lej(qam(r3, r4, new qi(r5)));
    }

    private static <T> List<com.bytedance.adsdk.nf.no.qam<T>> qam(JsonReader r3, com.bytedance.adsdk.nf.no r4, yfq<T> r5) throws IOException {
        return jgs.qam(r3, r4, 1.0f, r5, false);
    }

    private static <T> List<com.bytedance.adsdk.nf.no.qam<T>> qam(JsonReader r3, float r4, com.bytedance.adsdk.nf.no r5, yfq<T> r6) throws IOException {
        return jgs.qam(r3, r5, r4, r6, false);
    }
}
