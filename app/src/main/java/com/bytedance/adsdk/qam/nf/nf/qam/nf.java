package com.bytedance.adsdk.qam.nf.nf.qam;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends xp {
    public nf() {
        super(com.bytedance.adsdk.qam.nf.sh.lej.lej);
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r3) {
        if (com.bytedance.adsdk.qam.nf.jdl.nf.qam(this.qam.qam(r3)) == true) goto L5;
    L7:
        boolean r4 = false;
    L9:
        return Boolean.valueOf(r4);
    L5:
        if (com.bytedance.adsdk.qam.nf.jdl.nf.qam(this.nf.qam(r3)) == false) goto L7;
        r4 = true;
        goto L9
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam.xp
    public String toString() {
        return nf();
    }
}
