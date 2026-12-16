package com.bytedance.adsdk.qam.nf.nf.qam;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cd extends xp {
    public cd() {
        super(com.bytedance.adsdk.qam.nf.sh.lej.nih);
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r3) {
        Object r4 = this.qam.qam(r3);
        Object r5 = this.nf.qam(r3);
        if (r4 != null) goto L7;
        if (r5 != null) goto L7;
        return Boolean.FALSE;
    L7:
        if (r4 != null) goto L11;
        if (r5 == null) goto L11;
        return Boolean.TRUE;
    L11:
        if (r4 == null) goto L16;
        if (r5 != null) goto L16;
        return Boolean.TRUE;
    L16:
        if ((r4 instanceof Number) == false) goto L22;
        if ((r5 instanceof Number) == false) goto L22;
        return Boolean.valueOf(!com.bytedance.adsdk.qam.nf.jdl.qam.nf.qam((Number) r4, (Number) r5));
    L22:
        return Boolean.valueOf(!r4.equals(r5));
    }
}
