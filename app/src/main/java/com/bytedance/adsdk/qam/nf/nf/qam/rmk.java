package com.bytedance.adsdk.qam.nf.nf.qam;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class rmk implements com.bytedance.adsdk.qam.nf.nf.qam {
    private final com.bytedance.adsdk.qam.nf.sh.lej qam;

    public rmk(com.bytedance.adsdk.qam.nf.sh.lej r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public String nf() {
        return this.qam.qam();
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r3) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return nf();
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public com.bytedance.adsdk.qam.nf.sh.jdl qam() {
        return this.qam;
    }
}
