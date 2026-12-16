package com.bytedance.sdk.openadsdk.rmk.nf;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class sh {

    public static class qam {
        public final JSONObject nf;
        public final String qam;

        public qam(String r4, JSONObject r5) {
            this.qam = r4;
            this.nf = r5;
            JSONObject r3 = r5.optJSONObject("device_info");
            if (r3 == null) goto L9;
            r3.put("gaid", com.bytedance.sdk.openadsdk.jgs.qam.nf.qam.qam().nf());     // Catch: JSONException -> L6
            r5.put("device_info", r3);     // Catch: JSONException -> L6
            return;
        L10:
            return;
        }
    }

    public static lej qam() {
        return jdl.qam();
    }
}
