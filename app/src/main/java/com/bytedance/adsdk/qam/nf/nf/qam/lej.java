package com.bytedance.adsdk.qam.nf.nf.qam;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class lej extends xp {
    public lej() {
        super(com.bytedance.adsdk.qam.nf.sh.lej.sh);
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r3) {
        if (com.bytedance.adsdk.qam.nf.jdl.nf.qam(this.qam.qam(r3)) == false) goto L5;
    L8:
        boolean r4 = true;
    L10:
        return Boolean.valueOf(r4);
    L5:
        if (com.bytedance.adsdk.qam.nf.jdl.nf.qam(this.nf.qam(r3)) == true) goto L8;
        r4 = false;
        goto L10
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam.xp
    public String toString() {
        return nf();
    }
}
