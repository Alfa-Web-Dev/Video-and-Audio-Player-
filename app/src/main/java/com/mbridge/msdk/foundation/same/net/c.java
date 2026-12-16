package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.tools.q0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c<T> implements b<T> {
    public int adType;
    private String isRKE;
    private String key;
    private com.mbridge.msdk.foundation.same.report.campaignreport.b mRequestTime;
    public String placementId;
    private long startTime;
    public String unitId;

    public c() {
        this.adType = 0;
        this.placementId = "";
        this.unitId = "";
        this.mRequestTime = null;
        this.key = "";
        this.isRKE = "0";
    }

    public void calcRequestTime(long r5) {
        com.mbridge.msdk.foundation.same.report.campaignreport.b r3 = new com.mbridge.msdk.foundation.same.report.campaignreport.b(new h());
        this.mRequestTime = r3;
        r3.b(this.unitId);
        this.mRequestTime.b(1);
        this.mRequestTime.a((r5 - this.startTime) + "");
    }

    public String getKey() {
        return this.key;
    }

    public String isRKE() {
        return this.isRKE;
    }

    public void onCancel() {
    }

    @Override // com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a r3) {
    }

    public void onFinish() {
    }

    public void onNetworking() {
    }

    public void onPreExecute() {
        this.startTime = System.currentTimeMillis();
    }

    public void onProgressChange(long r3, long r4) {
    }

    public void onRetry() {
    }

    @Override // com.mbridge.msdk.foundation.same.net.b
    public void onSuccess(e<T> r11) {
        String r4 = com.mbridge.msdk.foundation.controller.c.n().b() + "_" + this.placementId + "_" + this.unitId + "_" + this.adType;     // Catch: Exception -> L7
        com.mbridge.msdk.setting.h.b().a(this.unitId);     // Catch: Exception -> L7
        q0.b("Listener", r11.f53856c + " " + r4);     // Catch: Exception -> L7
        T r3 = r11.f53856c;     // Catch: Exception -> L7
        if ((r3 instanceof JSONObject) == false) goto L10;
        com.mbridge.msdk.foundation.same.net.utils.c.b().a(r4, ((JSONObject) r3).optInt("status"), ((JSONObject) r11.f53856c).toString(), System.currentTimeMillis());     // Catch: Exception -> L7
    L10:
        if ((r11.f53856c instanceof String) == false) goto L17;
        com.mbridge.msdk.foundation.same.net.utils.c.b().a(r4, new JSONObject((String) r11.f53856c).optInt("status"), (String) r11.f53856c, System.currentTimeMillis());     // Catch: Exception -> L7
        return;
    L17:
        return;
    L7:
        e = move-exception;
        q0.b("Listener", e.getMessage());
    }

    public void saveHbState(int r3) {
        com.mbridge.msdk.foundation.same.report.campaignreport.b r4 = this.mRequestTime;
        if (r4 == null) goto L6;
        r4.c(r3);
        return;
    }

    public void saveRequestTime(int r3) {
        com.mbridge.msdk.foundation.same.report.campaignreport.b r4 = this.mRequestTime;
        if (r4 == null) goto L6;
        r4.a(r3);
        this.mRequestTime.a();
        return;
    }

    public void setAdType(int r3) {
        this.adType = r3;
    }

    public void setKey(String r3) {
        this.key = r3;
    }

    public void setPlacementId(String r3) {
        this.placementId = r3;
    }

    public void setRKE(String r3) {
        this.isRKE = r3;
    }

    public void setUnitId(String r3) {
        this.unitId = r3;
    }
}
