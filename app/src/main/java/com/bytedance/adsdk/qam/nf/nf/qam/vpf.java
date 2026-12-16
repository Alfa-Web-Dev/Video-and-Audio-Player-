package com.bytedance.adsdk.qam.nf.nf.qam;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vpf implements com.bytedance.adsdk.qam.nf.nf.qam {
    private final String qam;

    public vpf(String r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public String nf() {
        return "'" + this.qam + "'";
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
        return com.bytedance.adsdk.qam.nf.sh.wc.wc;
    }
}
