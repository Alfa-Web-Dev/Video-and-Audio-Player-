package com.bytedance.adsdk.qam.nf.nf.qam;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends xp {
    public qam() {
        super(com.bytedance.adsdk.qam.nf.sh.lej.cd);
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r4) {
        Object r3 = this.qam.qam(r4);
        if (r3 != null) goto L5;
        return null;
    L5:
        Object r5 = this.nf.qam(r4);
        if (r5 != null) goto L9;
        return null;
    L9:
        return com.bytedance.adsdk.qam.nf.jdl.qam.qam.qam((Number) r3, (Number) r5);
    }
}
