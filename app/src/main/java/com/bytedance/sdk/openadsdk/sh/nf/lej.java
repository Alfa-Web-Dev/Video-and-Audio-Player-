package com.bytedance.sdk.openadsdk.sh.nf;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class lej implements nf {
    nf qam;

    public lej() {
    }

    @Override // com.bytedance.sdk.openadsdk.sh.nf.nf
    public void qam(JSONObject r3, long r4) throws JSONException {
        nf r5 = this.qam;
        if (r5 == null) goto L6;
        r5.qam(r3, r4);
    L6:
        if (r4 > 0) goto L8;
        r4 = System.currentTimeMillis();
    L8:
        r3.put("event_ts", r4);
    }
}
