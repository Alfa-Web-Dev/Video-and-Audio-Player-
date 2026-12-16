package com.bytedance.adsdk.qam.nf.nf.qam;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qi implements com.bytedance.adsdk.qam.nf.nf.qam {
    private Number qam;

    public qi(String r3) {
        if (r3.indexOf(46) < 0) goto L12;
        Float r4 = Float.valueOf(r3);
        this.qam = r4;
        if (Float.isInfinite(r4.floatValue()) == false) goto L14;
        this.qam = Double.valueOf(r3);
        return;
    L14:
        return;
    L12:
        this.qam = Integer.valueOf(r3);     // Catch: NumberFormatException -> L10
        return;
    L10:
        this.qam = Long.valueOf(r3);
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public String nf() {
        return this.qam.toString();
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r3) {
        return this.qam;
    }

    public String toString() {
        return nf();
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public com.bytedance.adsdk.qam.nf.sh.jdl qam() {
        return com.bytedance.adsdk.qam.nf.sh.wc.no;
    }
}
