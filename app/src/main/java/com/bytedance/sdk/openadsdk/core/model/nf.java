package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    private String jdl;
    private String lej;
    private String nf;
    private boolean no;
    private String qam;
    private String sh;
    private String wc;

    public nf() {
    }

    public String jdl() {
        return this.wc;
    }

    public String lej() {
        return this.lej;
    }

    public String nf() {
        return this.nf;
    }

    public boolean no() {
        return this.no;
    }

    public void qam(JSONObject r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.qam = r3.optString("icon");
        this.nf = r3.optString("text");
        this.lej = r3.optString(CampaignEx.JSON_KEY_PRIVACY_URL);
        this.sh = r3.optString("iab_privacy_url");
        this.jdl = r3.optString("privacy_title");
        this.wc = r3.optString("iab_privacy_bar_text");
    }

    public JSONObject qgq() {
        JSONObject r3 = new JSONObject();
        r3.put(CampaignEx.JSON_KEY_PRIVACY_URL, this.lej);     // Catch: JSONException -> L5
        r3.put("iab_privacy_url", this.sh);     // Catch: JSONException -> L5
        r3.put("privacy_title", this.jdl);     // Catch: JSONException -> L5
        r3.put("text", this.nf);     // Catch: JSONException -> L5
        r3.put("icon", this.qam);     // Catch: JSONException -> L5
        return r3;
    L5:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "euoBlAG5ZQ==", "T+EHhgyyRsWK", 82);
        return r3;
    }

    public String sh() {
        if (TextUtils.isEmpty(this.sh) == false) goto L7;
        return this.lej;
    L7:
        return this.sh;
    }

    public String wc() {
        return this.jdl;
    }

    public String qam() {
        return this.qam;
    }

    public void qam(boolean r3) {
        this.no = r3;
    }
}
