package com.bytedance.sdk.openadsdk.core.model;

import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class wc {
    private double jdl;
    private String lej;
    private String nf;
    private int no;
    private String qam;
    private String sh;
    private int wc;

    public wc() {
        this.qam = "";
        this.nf = "";
        this.lej = "";
        this.sh = "";
        this.jdl = -1.0d;
        this.wc = -1;
    }

    public int jdl() {
        return this.wc;
    }

    public String lej() {
        return this.lej;
    }

    public String nf() {
        return this.nf;
    }

    public String no() {
        return this.sh;
    }

    public String qam() {
        return this.qam;
    }

    public JSONObject qgq() {
        JSONObject r3 = new JSONObject();
        r3.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, nf());     // Catch: Exception -> L5
        r3.put(CampaignEx.JSON_KEY_APP_SIZE, wc());     // Catch: Exception -> L5
        r3.put("comment_num", jdl());     // Catch: Exception -> L5
        r3.put(DownloadModel.DOWNLOAD_URL, qam());     // Catch: Exception -> L5
        r3.put("package_name", lej());     // Catch: Exception -> L5
        r3.put("score", sh());     // Catch: Exception -> L5
        r3.put("app_category", no());     // Catch: Exception -> L5
        return r3;
    L5:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "ev49vA26Zg==", "T+EHpiySRsWKT9RJ", 101);
        com.bytedance.sdk.component.utils.vpf.lej(e.toString(), new Object[0]);
        return r3;
    }

    public double sh() {
        return this.jdl;
    }

    public int wc() {
        return this.no;
    }

    public void lej(String r3) {
        this.lej = r3;
    }

    public void nf(String r3) {
        this.nf = r3;
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public void sh(String r3) {
        this.sh = r3;
    }

    public void nf(int r3) {
        this.no = r3;
    }

    public void qam(double r3) {
        if (r3 >= 1.0d) goto L5;
    L9:
        this.jdl = -1.0d;
        return;
    L5:
        if (r3 > 5.0d) goto L9;
        this.jdl = r3;
    }

    public void qam(int r3) {
        if (r3 > 0) goto L5;
        this.wc = -1;
        return;
    L5:
        this.wc = r3;
    }
}
