package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class szh {
    private int lej;
    private int nf;
    private int qam;
    private String sh;

    public szh() {
        this.sh = "Next Ad";
    }

    public String lej() {
        return this.sh;
    }

    public int nf() {
        return this.nf;
    }

    public int qam() {
        return this.lej;
    }

    public int sh() {
        return this.qam;
    }

    public void lej(int r3) {
        this.qam = r3;
    }

    public void nf(int r3) {
        this.nf = r3;
    }

    public void qam(int r3) {
        this.lej = r3;
    }

    public void qam(String r3) {
        this.sh = r3;
    }

    public static szh qam(JSONObject r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        szh r3 = new szh();
        int r4 = Math.max(r6.optInt("endcard_show_time", 0), 0);     // Catch: Throwable -> L8
        int r5 = r6.optInt("is_allow_pause", 0);     // Catch: Throwable -> L8
        int r7 = r6.optInt(CampaignEx.JSON_KEY_LANDING_TYPE, 0);     // Catch: Throwable -> L8
        String r8 = r6.optString("endcard_next_ad_text", "Next Ad");     // Catch: Throwable -> L8
        r3.lej(r4);     // Catch: Throwable -> L8
        r3.nf(r5);     // Catch: Throwable -> L8
        r3.qam(r8);     // Catch: Throwable -> L8
        r3.qam(r7);     // Catch: Throwable -> L8
        return r3;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "dvshgQqdbfSDT9lY", "WPwolBe5RNKMXt58iCKjLVXr", 75);
        return r3;
    }
}
